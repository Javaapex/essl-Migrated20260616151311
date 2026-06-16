package com.example.project.service;

.example.project.service;

import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    public void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.getMessageHelper(any(Boolean.class))).thenReturn(helper);
    }

    @Test
    public void sendHtmlEmail_ToArray_SendsEmail() throws MessagingException {
        // Arrange
        String[] to = {"recipient1@example.com", "recipient2@example.com"};
        String[] cc = null;
        String[] bcc = null;
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        assertThat(helper.getTo()).isEqualTo(to);
        assertThat(helper.getCc()).isNull();
        assertThat(helper.getBcc()).isNull();
        assertThat(helper.getSubject()).isEqualTo(subject);
        assertThat(helper.getText()).isEqualTo(htmlContent);
        assertThat(mailSender.send(message)).isNotNull();
    }

    @Test
    public void sendHtmlEmail_ToArrayNull_ThrowsMessagingException() {
        // Arrange
        String[] to = null;
        String[] cc = null;
        String[] bcc = null;
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void sendHtmlEmail_CcArray_SetsCC() throws MessagingException {
        // Arrange
        String[] to = null;
        String[] cc = {"recipient1@example.com", "recipient2@example.com"};
        String[] bcc = null;
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        assertThat(helper.getTo()).isNull();
        assertThat(helper.getCc()).isEqualTo(cc);
        assertThat(helper.getBcc()).isNull();
        assertThat(helper.getSubject()).isEqualTo(subject);
        assertThat(helper.getText()).isEqualTo(htmlContent);
        assertThat(mailSender.send(message)).isNotNull();
    }

    @Test
    public void sendHtmlEmail_BccArray_SetsBcc() throws MessagingException {
        // Arrange
        String[] to = null;
        String[] cc = null;
        String[] bcc = {"recipient1@example.com", "recipient2@example.com"};
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        assertThat(helper.getTo()).isNull();
        assertThat(helper.getCc()).isNull();
        assertThat(helper.getBcc()).isEqualTo(bcc);
        assertThat(helper.getSubject()).isEqualTo(subject);
        assertThat(helper.getText()).isEqualTo(htmlContent);
        assertThat(mailSender.send(message)).isNotNull();
    }

    @Test
    public void sendHtmlEmail_FromAddress_SetFrom() throws MessagingException {
        // Arrange
        String[] to = null;
        String[] cc = null;
        String[] bcc = null;
        String subject = "Test Email";
        String htmlContent = "<html><body>Hello World!</body></html>";
        String mailFrom = "example@example.com";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        assertThat(helper.getTo()).isNull();
        assertThat(helper.getCc()).isNull();
        assertThat(helper.getBcc()).isNull();
        assertThat(helper.getFrom()).isEqualTo(mailFrom);
        assertThat(helper.getSubject()).isEqualTo(subject);
        assertThat(helper.getText()).isEqualTo(htmlContent);
        assertThat(mailSender.send(message)).isNotNull();
    }
}