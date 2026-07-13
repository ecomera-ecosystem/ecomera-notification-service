package com.ecomera.notification.controller;

import com.ecomera.notification.entity.Notification;
import com.ecomera.notification.enums.NotificationStatus;
import com.ecomera.notification.enums.NotificationType;
import com.ecomera.notification.service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NotificationController.class)
class NotificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private NotificationService notificationService;

    private final String notificationId = "notif-123";
    private final String recipient = "user@example.com";

    private Notification createNotification() {
        return Notification.builder()
                .id(notificationId)
                .recipient(recipient)
                .subject("Test Subject")
                .body("Test Body")
                .sourceService("order-service")
                .type(NotificationType.EMAIL)
                .status(NotificationStatus.SENT)
                .createdAt(Instant.now())
                .build();
    }

    @Test
    void create_shouldReturnCreated() throws Exception {
        Notification notification = createNotification();
        given(notificationService.create(any(Notification.class))).willReturn(notification);

        mockMvc.perform(post("/api/v1/notifications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(notification)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(notificationId));
    }

    @Test
    void getAll_shouldReturnNotifications() throws Exception {
        List<Notification> notifications = List.of(createNotification());
        given(notificationService.getByRecipient(recipient)).willReturn(notifications);

        mockMvc.perform(get("/api/v1/notifications")
                        .header("X-User-Email", recipient))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(notificationId));
    }

    @Test
    void getById_shouldReturnNotification() throws Exception {
        Notification notification = createNotification();
        given(notificationService.getById(notificationId)).willReturn(notification);

        mockMvc.perform(get("/api/v1/notifications/{id}", notificationId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(notificationId));
    }

    @Test
    void markAsRead_shouldReturnOk() throws Exception {
        Notification notification = createNotification();
        given(notificationService.markAsRead(notificationId)).willReturn(notification);

        mockMvc.perform(patch("/api/v1/notifications/{id}/read", notificationId))
                .andExpect(status().isOk());
    }

    @Test
    void delete_shouldReturnNoContent() throws Exception {
        doNothing().when(notificationService).delete(notificationId);

        mockMvc.perform(delete("/api/v1/notifications/{id}", notificationId))
                .andExpect(status().isNoContent());
    }

    @Test
    void update_shouldReturnOk() throws Exception {
        Notification existing = createNotification();
        Map<String, Object> updates = Map.of("subject", "Updated");

        given(notificationService.update(eq(notificationId), any(Notification.class)))
                .willReturn(existing);

        mockMvc.perform(put("/api/v1/notifications/{id}", notificationId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updates)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(notificationId));
    }
}
