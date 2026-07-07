package br.com.gestcondominio.notification.services;

public interface EmailService {
    void sendAttachmentEmail(String to, String subject, String body, byte[] attachment, String attachmentName);
}
