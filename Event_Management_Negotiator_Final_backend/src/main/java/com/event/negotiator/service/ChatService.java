package com.event.negotiator.service;

import com.event.negotiator.exception.GeminiApiException;
import com.event.negotiator.exception.SupplierNotFoundException;
import com.event.negotiator.model.ChatMessage;
import com.event.negotiator.model.ChatSession;
import com.event.negotiator.model.Supplier;
import com.event.negotiator.repository.ChatSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class ChatService {

    @Autowired
    private ChatSessionRepository chatSessionRepository;

    @Autowired
    private SupplierService supplierService;

    @Value("${gemini.api.key:}")
    private String geminiApiKey;

    @Autowired
    private ObjectMapper objectMapper;

    public ChatSession getOrCreateSession(String supplierId) {
        Optional<ChatSession> sessionOpt = chatSessionRepository.findById(supplierId);
        if (sessionOpt.isPresent()) {
            return sessionOpt.get();
        }

        Optional<Supplier> supplierOpt = supplierService.getSupplierById(supplierId);
        if (!supplierOpt.isPresent()) {
            throw new SupplierNotFoundException("Supplier with id " + supplierId + " not found");
        }
        Supplier supplier = supplierOpt.get();

        ChatSession initialSession = new ChatSession();
        initialSession.setSupplierId(supplier.getId());
        initialSession.setSupplierName(supplier.getName());
        initialSession.setSupplierCategory(supplier.getCategory());
        initialSession.setOriginalPrice(supplier.getPrice());
        initialSession.setCurrentNegotiatedPrice(supplier.getPrice());
        initialSession.setIsCompleted(false);

        ChatMessage initialMessage = new ChatMessage();
        initialMessage.setId("init-" + UUID.randomUUID().toString());
        initialMessage.setSessionSupplierId(supplier.getId());
        initialMessage.setSender("ai");
        initialMessage.setText(String.format("Hello! I am the automated booking agent for %s. I see you are interested in booking us for your event. Our standard price for your requirements is ₹%,d. How can I assist you today?",
                supplier.getName(), (int) supplier.getPrice()));
        initialMessage.setTimestamp(new Date());

        initialSession.getMessages().add(initialMessage);

        return chatSessionRepository.save(initialSession);
    }

    public ChatSession sendMessage(String supplierId, String text) {
        ChatSession session = getOrCreateSession(supplierId);

        // Add user message
        ChatMessage userMsg = new ChatMessage();
        userMsg.setId("msg-" + System.currentTimeMillis());
        userMsg.setSessionSupplierId(supplierId);
        userMsg.setSender("user");
        userMsg.setText(text);
        userMsg.setTimestamp(new Date());
        session.getMessages().add(userMsg);

        // Generate AI response
        String aiResponseText = generateAIResponse(session, text);

        ChatMessage aiMsg = new ChatMessage();
        aiMsg.setId("msg-" + (System.currentTimeMillis() + 1));
        aiMsg.setSessionSupplierId(supplierId);
        aiMsg.setSender("ai");
        aiMsg.setText(aiResponseText);
        aiMsg.setTimestamp(new Date());
        session.getMessages().add(aiMsg);

        return chatSessionRepository.save(session);
    }

    private String generateAIResponse(ChatSession session, String text) {
        if (geminiApiKey != null && !geminiApiKey.trim().isEmpty()) {
            try {
                return callGeminiAPI(session, text);
            } catch (Exception e) {
                System.err.println("Gemini API call failed, falling back to local simulation: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return generateLocalResponse(session, text);
    }

    private String callGeminiAPI(ChatSession session, String text) throws Exception {
        double originalPrice = session.getOriginalPrice();
        double minPrice = Math.round(originalPrice * 0.85); // 15% maximum discount

        String systemPrompt = String.format(
            "You are the automated booking representative for the vendor: '%s' (%s).\n" +
            "Your Standard/Original Price is ₹%,d.\n" +
            "Your Absolute Minimum acceptable price (representing a maximum 15%% discount) is ₹%,d.\n" +
            "The Current Negotiated Price is ₹%,d.\n\n" +
            "Instructions:\n" +
            "1. Negotiate politely with the client. Your goal is to keep the price as high as possible, but you are authorized to drop the price incrementally (e.g. 5%%, then 10%%, up to the maximum 15%% off) to close the deal.\n" +
            "2. Never go below the minimum price of ₹%,d. If the user insists on a lower budget, offer ₹%,d as your absolute best/final rate.\n" +
            "3. If the user agrees to a price, says 'deal', 'accept', 'generate quote', or if you reach agreement, set 'isCompleted' to true and tell them: 'Please click the \"View Final Quote\" button in the upper right header to finalize and lock the deal.'\n" +
            "4. Maintain a warm, business-friendly, and helpful tone representing the supplier.\n\n" +
            "You MUST output your response as a valid JSON object matching the schema:\n" +
            "{\n" +
            "  \"message\": \"Your conversational response back to the client.\",\n" +
            "  \"price\": <number representing the current offer price you are agreeing to or offering>,\n" +
            "  \"isCompleted\": <boolean indicating if the negotiation is completed and the deal is locked>\n" +
            "}",
            session.getSupplierName(), session.getSupplierCategory(),
            (int) originalPrice, (int) minPrice, (int) session.getCurrentNegotiatedPrice(),
            (int) minPrice, (int) minPrice
        );

        StringBuilder historyBuilder = new StringBuilder();
        for (ChatMessage msg : session.getMessages()) {
            String sender = msg.getSender().equalsIgnoreCase("user") ? "User" : "Agent";
            historyBuilder.append(sender).append(": ").append(msg.getText()).append("\n");
        }

        ObjectNode requestBody = objectMapper.createObjectNode();
        
        // contents array
        ObjectNode content = objectMapper.createObjectNode();
        ObjectNode part = objectMapper.createObjectNode();
        part.put("text", systemPrompt + "\n\nCONVERSATION HISTORY:\n" + historyBuilder.toString() + "\nAgent:");
        content.set("parts", objectMapper.createArrayNode().add(part));
        requestBody.set("contents", objectMapper.createArrayNode().add(content));
        
        // generationConfig object
        ObjectNode generationConfig = objectMapper.createObjectNode();
        generationConfig.put("responseMimeType", "application/json");
        
        ObjectNode responseSchema = objectMapper.createObjectNode();
        responseSchema.put("type", "OBJECT");
        
        ObjectNode properties = objectMapper.createObjectNode();
        
        ObjectNode msgProp = objectMapper.createObjectNode();
        msgProp.put("type", "STRING");
        properties.set("message", msgProp);
        
        ObjectNode priceProp = objectMapper.createObjectNode();
        priceProp.put("type", "NUMBER");
        properties.set("price", priceProp);
        
        ObjectNode isCompletedProp = objectMapper.createObjectNode();
        isCompletedProp.put("type", "BOOLEAN");
        properties.set("isCompleted", isCompletedProp);
        
        responseSchema.set("properties", properties);
        responseSchema.set("required", objectMapper.createArrayNode().add("message").add("price").add("isCompleted"));
        
        generationConfig.set("responseSchema", responseSchema);
        requestBody.set("generationConfig", generationConfig);
        
        String jsonRequest = objectMapper.writeValueAsString(requestBody);

        HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
            
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + geminiApiKey))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonRequest))
            .timeout(Duration.ofSeconds(15))
            .build();
            
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new GeminiApiException("Gemini API call failed with status: " + response.statusCode() + ", body: " + response.body());
        }
        
        JsonNode root = objectMapper.readTree(response.body());
        JsonNode candidates = root.path("candidates");
        if (candidates.isArray() && candidates.size() > 0) {
            String textResponse = candidates.get(0).path("content").path("parts").get(0).path("text").asText();
            
            JsonNode responseJson = objectMapper.readTree(textResponse);
            String message = responseJson.path("message").asText();
            double price = responseJson.path("price").asDouble();
            boolean isCompleted = responseJson.path("isCompleted").asBoolean();
            
            // Safety clamping
            if (price < minPrice) {
                price = minPrice;
            }
            if (price > originalPrice) {
                price = originalPrice;
            }
            
            session.setCurrentNegotiatedPrice(price);
            session.setIsCompleted(isCompleted);
            
            return message;
        } else {
            throw new GeminiApiException("No candidates returned from Gemini API");
        }
    }

    private String generateLocalResponse(ChatSession session, String text) {
        String lowerText = text.toLowerCase();
        double currentPrice = session.getCurrentNegotiatedPrice();
        double originalPrice = session.getOriginalPrice();
        double discountRate = (originalPrice - currentPrice) / originalPrice;

        // Trigger Final Quote Generation
        if (lowerText.contains("generate") || lowerText.contains("final quote") || lowerText.contains("accept") || lowerText.contains("deal")) {
            session.setIsCompleted(true);
            return String.format("Perfect! I have locked in our negotiated price of ₹%,d. Please click the \"View Final Quote\" button in the upper right header to see the invoice breakdown and lock in the booking.", (int) currentPrice);
        }

        // Bargaining Logic
        if (lowerText.contains("discount") || lowerText.contains("negotiate") || lowerText.contains("reduce") ||
                lowerText.contains("cheaper") || lowerText.contains("expensive") || lowerText.contains("budget") ||
                lowerText.contains("lower") || lowerText.contains("less")) {
            if (discountRate == 0) {
                // First discount: offer 5%
                double newPrice = Math.round(originalPrice * 0.95);
                session.setCurrentNegotiatedPrice(newPrice);
                return String.format("As a gesture of goodwill, I can offer an immediate 5%% discount, bringing the price down to ₹%,d. How does this sound for your budget?", (int) newPrice);
            } else if (discountRate < 0.10) {
                // Second discount: offer 10%
                double newPrice = Math.round(originalPrice * 0.90);
                session.setCurrentNegotiatedPrice(newPrice);
                return String.format("I understand you have budget constraints. Let me check with my booking coordinator... Okay! We can reduce it by 10%% in total, making it ₹%,d. This would exclude premium decor custom mockups, but keeps all other features. Can we proceed?", (int) newPrice);
            } else if (discountRate < 0.15) {
                // Third discount: final offer 15%
                double newPrice = Math.round(originalPrice * 0.85);
                session.setCurrentNegotiatedPrice(newPrice);
                return String.format("To help secure this event, I can apply our seasonal 15%% maximum discount, making the final rate ₹%,d. This is the lowest rate we can possibly offer. If this works, type \"Generate Final Quote\" or \"Lock Deal\" to confirm.", (int) newPrice);
            } else {
                return String.format("We have already reduced our price to the absolute minimum of ₹%,d (15%% off). We cannot go lower without compromising service quality. Please type \"Generate Final Quote\" to proceed with this deal.", (int) currentPrice);
            }
        }

        // Facilities bargaining
        if (lowerText.contains("remove") || lowerText.contains("facility") || lowerText.contains("facilities") || lowerText.contains("exclude")) {
            double newPrice = Math.round(currentPrice * 0.92); // 8% off for removing facilities
            session.setCurrentNegotiatedPrice(newPrice);
            return String.format("If we remove some customized decoration layouts or shorten the service time by 2 hours, we can offer an additional discount. That would bring the total to ₹%,d. Let me know if you would like this modification!", (int) newPrice);
        }

        // Default responses
        if (lowerText.contains("hello") || lowerText.contains("hi") || lowerText.contains("hey")) {
            return String.format("Hello! How can I help you negotiate or plan your booking for %s?", session.getSupplierName());
        }

        return String.format("I hear you. Regarding the bookings for %s, our team is highly sought after. We want to work with you. Would you like to ask for a discount, custom features, or should we go ahead and \"Generate the Final Quote\"?", session.getSupplierName());
    }
}
