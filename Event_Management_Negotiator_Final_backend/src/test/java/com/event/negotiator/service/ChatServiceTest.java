package com.event.negotiator.service;

import com.event.negotiator.exception.SupplierNotFoundException;
import com.event.negotiator.model.ChatSession;
import com.event.negotiator.model.Supplier;
import com.event.negotiator.repository.ChatSessionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ChatServiceTest {

    @Mock
    private ChatSessionRepository chatSessionRepository;

    @Mock
    private SupplierService supplierService;

    @InjectMocks
    private ChatService chatService;

    private Supplier mockSupplier;

    @BeforeEach
    void setUp() {
        mockSupplier = new Supplier();
        mockSupplier.setId("sup-101");
        mockSupplier.setName("Grand Palace Venue");
        mockSupplier.setCategory("Venue");
        mockSupplier.setPrice(100000.0);
    }

    @Test
    void testGetOrCreateSession_SupplierNotFound_ThrowsSupplierNotFoundException() {
        when(chatSessionRepository.findById("non-existent-id")).thenReturn(Optional.empty());
        when(supplierService.getSupplierById("non-existent-id")).thenReturn(Optional.empty());

        SupplierNotFoundException exception = assertThrows(
                SupplierNotFoundException.class,
                () -> chatService.getOrCreateSession("non-existent-id")
        );

        assertTrue(exception.getMessage().contains("Supplier with id non-existent-id not found"));
    }

    @Test
    void testGetOrCreateSession_Success() {
        when(chatSessionRepository.findById("sup-101")).thenReturn(Optional.empty());
        when(supplierService.getSupplierById("sup-101")).thenReturn(Optional.of(mockSupplier));
        when(chatSessionRepository.save(any(ChatSession.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ChatSession session = chatService.getOrCreateSession("sup-101");

        assertNotNull(session);
        assertEquals("sup-101", session.getSupplierId());
        assertEquals("Grand Palace Venue", session.getSupplierName());
        assertFalse(session.getMessages().isEmpty());
    }
}
