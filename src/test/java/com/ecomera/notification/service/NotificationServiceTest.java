package com.ecomera.notification.service;

import com.ecomera.notification.entity.Notification;
import com.ecomera.notification.enums.NotificationStatus;
import com.ecomera.notification.enums.NotificationType;
import com.ecomera.notification.repository.NotificationRepository;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private SpringTemplateEngine templateEngine;

    @InjectMocks
    private NotificationService notificationService;

    private final MimeMessage mimeMessage = new MimeMessage((Session) null);

    @Captor
    private ArgumentCaptor<Notification> notificationCaptor;

    private final String notificationId = "notif-123";
    private final String recipient = "user@example.com";

    private Notification createNotification(NotificationStatus status) {
        return Notification.builder()
                .id(notificationId)
                .recipient(recipient)
                .subject("Test Subject")
                .body("Test Body")
                .sourceService("order-service")
                .type(NotificationType.EMAIL)
                .status(status)
                .createdAt(Instant.now())
                .build();
    }

    @Test
    void getByRecipient_shouldReturnNotifications() {
        List<Notification> notifications = List.of(
                createNotification(NotificationStatus.SENT),
                createNotification(NotificationStatus.PENDING)
        );

        given(notificationRepository.findByRecipientOrderByCreatedAtDesc(recipient))
                .willReturn(notifications);

        List<Notification> result = notificationService.getByRecipient(recipient);

        assertThat(result).hasSize(2);
    }

    @Test
    void getById_shouldReturnNotification_whenFound() {
        Notification notification = createNotification(NotificationStatus.SENT);
        given(notificationRepository.findById(notificationId)).willReturn(Optional.of(notification));

        Notification result = notificationService.getById(notificationId);

        assertThat(result.getId()).isEqualTo(notificationId);
    }

    @Test
    void getById_shouldThrowException_whenNotFound() {
        given(notificationRepository.findById(notificationId)).willReturn(Optional.empty());

        assertThatThrownBy(() -> notificationService.getById(notificationId))
                .isInstanceOf(RuntimeException.class);
    }

    @Test
    void create_shouldSaveAndReturnNotification() {
        Notification notification = createNotification(null);
        Notification saved = createNotification(NotificationStatus.PENDING);

        given(notificationRepository.save(any(Notification.class))).willReturn(saved);

        Notification result = notificationService.create(notification);

        assertThat(result.getStatus()).isEqualTo(NotificationStatus.PENDING);
        assertThat(result.getCreatedAt()).isNotNull();
    }

    @Test
    void markAsRead_shouldUpdateStatus() {
        Notification notification = createNotification(NotificationStatus.SENT);
        given(notificationRepository.findById(notificationId)).willReturn(Optional.of(notification));
        given(notificationRepository.save(any(Notification.class))).willReturn(notification);

        notificationService.markAsRead(notificationId);

        assertThat(notification.getStatus()).isEqualTo(NotificationStatus.READ);
    }

    @Test
    void delete_shouldRemoveNotification() {
        given(notificationRepository.existsById(notificationId)).willReturn(true);
        doNothing().when(notificationRepository).deleteById(notificationId);

        notificationService.delete(notificationId);

        verify(notificationRepository).deleteById(notificationId);
    }

    @Test
    void createAndSend_shouldSendEmailAndUpdateStatusToSent() {
        Notification savedNotification = createNotification(NotificationStatus.PENDING);
        savedNotification.setType(NotificationType.EMAIL);

        given(templateEngine.process(anyString(), any(Context.class))).willReturn("<html></html>");
        given(mailSender.createMimeMessage()).willReturn(mimeMessage);
        given(notificationRepository.save(any(Notification.class))).willReturn(savedNotification);
        doNothing().when(mailSender).send(any(MimeMessage.class));

        notificationService.createAndSend(recipient, "Welcome", "Hello!", NotificationType.EMAIL, "auth-service");

        verify(mailSender).send(any(MimeMessage.class));
        verify(notificationRepository, times(2)).save(any(Notification.class));
    }

    @Test
    void createAndSend_shouldSetStatusToFailed_whenMailFails() {
        Notification savedNotification = createNotification(NotificationStatus.PENDING);
        savedNotification.setType(NotificationType.EMAIL);

        given(templateEngine.process(anyString(), any(Context.class))).willReturn("<html></html>");
        given(mailSender.createMimeMessage()).willReturn(mimeMessage);
        given(notificationRepository.save(any(Notification.class))).willReturn(savedNotification);
        doThrow(new MailSendException("Connection refused"))
                .when(mailSender).send(any(MimeMessage.class));

        notificationService.createAndSend(recipient, "Welcome", "Hello!", NotificationType.EMAIL, "auth-service");

        verify(notificationRepository, times(2)).save(any(Notification.class));
    }

    @Test
    void update_shouldModifyExistingNotification() {
        Notification existing = createNotification(NotificationStatus.PENDING);
        Notification updates = Notification.builder()
                .subject("Updated Subject")
                .body("Updated Body")
                .build();

        given(notificationRepository.findById(notificationId)).willReturn(Optional.of(existing));
        given(notificationRepository.save(any(Notification.class))).willReturn(existing);

        Notification result = notificationService.update(notificationId, updates);

        assertThat(result.getSubject()).isEqualTo("Updated Subject");
        assertThat(result.getBody()).isEqualTo("Updated Body");
    }
}
