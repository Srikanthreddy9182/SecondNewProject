package utils;

import javax.mail.*;
import javax.mail.internet.*;
import java.io.IOException;
import java.util.Properties;

public class EmailSender {

    public static void sendReport() {

        final String fromEmail = "srikanthreddy.udumula@optimworks.com";
        final String password = "ahqd kfpn ytjr mpqe";
        final String toEmail = "srikanthreddy.udumula@optimworks.com";

        Properties prop = new Properties();
        prop.put("mail.smtp.host","smtp.gmail.com");
        prop.put("mail.smtp.port", "587");
        prop.put("mail.smtp.auth","true");
        prop.put("mail.smtp.starttls.enable",true);

        Session session = Session.getInstance(prop,
                new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(fromEmail, password);
                    }
                });
        try {
            MimeMessage msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress());
            msg.setRecipients(Message.RecipientType.TO,InternetAddress.parse(toEmail));
            msg.setSubject("Default test report (HTML) ");

            MimeBodyPart msgBody = new MimeBodyPart();
            msgBody.setText("Please find the attached default test report (HTML) ");

            MimeBodyPart attachment = new MimeBodyPart();
            attachment.attachFile("D:\\AUTOMATION\\NewProject\\target\\cucumber-report.html");

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(msgBody);
            multipart.addBodyPart(attachment);

            msg.setContent(multipart);

            Transport.send(msg);

            System.out.println("Email sent successfully");
        } catch (IOException | MessagingException e) {
            e.printStackTrace();
        }
    }
}
