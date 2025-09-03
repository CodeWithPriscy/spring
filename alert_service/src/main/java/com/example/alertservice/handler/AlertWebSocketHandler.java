package com.example.alertservice.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.alertservice.dto.AlertNotificationDto;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class AlertWebSocketHandler extends TextWebSocketHandler {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();

    // This method is for future use when a frontend client connects
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        System.out.println("WebSocket connection established. Session ID: " + session.getId());
    }

    // This method is for future use when a frontend client disconnects
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        sessions.remove(session);
        System.out.println("WebSocket connection closed. Session ID: " + session.getId());
    }

    // This method is triggered when incident_management sends an alert
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws IOException {
        String payload = message.getPayload();
        // 1. Log to console for testing
        System.out.println("Received an alert from incident_management: " + payload);
        try {
            AlertNotificationDto alert = objectMapper.readValue(payload, AlertNotificationDto.class);
            // 2. Broadcast to all connected frontend clients
            broadcastAlert(alert); 
        } catch (IOException e) {
            System.err.println("Failed to parse WebSocket message: " + e.getMessage());
        }
    }

    private void broadcastAlert(AlertNotificationDto alert) {
        try {
            String jsonAlert = objectMapper.writeValueAsString(alert);
            TextMessage textMessage = new TextMessage(jsonAlert);
            for (WebSocketSession s : sessions) {
                if (s.isOpen()) {
                    s.sendMessage(textMessage);
                }
            }
            System.out.println("Alert broadcasted to all connected clients.");
        } catch (IOException e) {
            System.err.println("Failed to broadcast alert: " + e.getMessage());
        }
    }
}