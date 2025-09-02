package Reports;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;
import java.io.File;

public class EmailUtil {

    // Sends email with an attachment
    public static void sendEmailWithReport(String toEmail, String subject, String body, String reportPath) {
        // Sender credentials (use Gmail App Password if 2FA enabled)
        final String fromEmail = "sagasharmi.avk@gmail.com";
        final String password = "quoe sugk sxhp jisd";

        // Check if report file exists
        File reportFile = new File(reportPath);
        if (!reportFile.exists()) {
            System.out.println("❌ Report file not found at: " + reportFile.getAbsolutePath());
            return;
        }

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com"); 
        props.put("mail.smtp.port", "587"); 
        props.put("mail.smtp.auth", "true"); 
        props.put("mail.smtp.starttls.enable", "true"); 

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            // Create email message
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(fromEmail));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            msg.setSubject(subject);

            // Create multipart message (text + attachment)
            Multipart multipart = new MimeMultipart();

            // Text part
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(body);
            multipart.addBodyPart(textPart);

            // Attachment part
            MimeBodyPart attachmentPart = new MimeBodyPart();
            attachmentPart.attachFile(reportFile);
            multipart.addBodyPart(attachmentPart);

            // Set content & send
            msg.setContent(multipart);
            Transport.send(msg);

            System.out.println("✅ Report emailed successfully to: " + toEmail);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Failed to send email: " + e.getMessage());
        }
    }
}