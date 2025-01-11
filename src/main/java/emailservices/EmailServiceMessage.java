package emailservices;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class EmailServiceMessage {

    private final String from;
    private final String password;

    public EmailServiceMessage() throws IOException {
        from = YmlHandler.getValue("sender", "fromEmail");
        password = YmlHandler.getValue("sender", "password");
    }

    private Properties defineProperties() {
        Properties prop = new Properties();
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", "true");
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "587");
        return prop;
    }

    private Session createSession() {
        return Session.getInstance(defineProperties(), new javax.mail.Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });
    }

    private String setBody(String message) throws IOException {
        // Load the HTML template
        String body = Files.readString(Paths.get("src/main/resources/message-body.html"));
        // Replace the placeholder with the instructor's message
        return body.replace("{{dynamic_text_placeholder}}", message);
    }

    public void sendInstructorMessage(String to, String instructorMessage) throws MessagingException, IOException {
        String formattedBody = setBody(instructorMessage);

        // Create the email message
        Message email = new MimeMessage(createSession());
        email.setFrom(new InternetAddress(from));
        email.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        email.setSubject("Message from Your Elite Gym Instructor");

        // Set the email body
        MimeBodyPart mimeBodyPart = new MimeBodyPart();
        mimeBodyPart.setContent(formattedBody, "text/html");

        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(mimeBodyPart);

        email.setContent(multipart);

        // Send the email
        Transport.send(email);
    }
}
