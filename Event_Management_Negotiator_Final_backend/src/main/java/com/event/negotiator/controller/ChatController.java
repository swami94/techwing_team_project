package com.event.negotiator.controller;

import com.event.negotiator.model.ChatSession;
import com.event.negotiator.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chats")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/{supplierId}")
    public ResponseEntity<ChatSession> getOrCreateSession(@PathVariable String supplierId) {
        try {
            ChatSession session = chatService.getOrCreateSession(supplierId);
            return ResponseEntity.ok(session);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{supplierId}/message")
    public ResponseEntity<ChatSession> sendMessage(
            @PathVariable String supplierId,
            @RequestBody Map<String, String> body
    ) {
        String text = body.get("text");
        if (text == null) {
            return ResponseEntity.badRequest().build();
        }
        ChatSession session = chatService.sendMessage(supplierId, text);
        return ResponseEntity.ok(session);
    }
}
