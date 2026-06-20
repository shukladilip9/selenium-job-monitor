package com.jobmonitor.service;

import com.jobmonitor.config.EmailConfig;
import com.jobmonitor.model.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Properties;

public class EmailService {
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    private final EmailConfig config;

    public EmailService(EmailConfig config) {
        this.config = config;
    }

    public void sendJobAlert(List<Job> jobs) {
        if (jobs.isEmpty()) {
            return;
        }

        try {
            Properties props = new Properties();
            props.put("mail.smtp.host", config.getSmtpServer());
            props.put("mail.smtp.port", config.getSmtpPort());
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.socketFactory.port", config.getSmtpPort());
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");

            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(
                        config.getSenderEmail(),
                        config.getSenderPassword()
                    );
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(config.getSenderEmail()));
            message.setRecipients(Message.RecipientType.TO, 
                InternetAddress.parse(config.getRecipientEmail()));
            message.setSubject("🎯 " + jobs.size() + " New Selenium + Java Job(s) Found!");
            message.setContent(buildHtmlContent(jobs), "text/html; charset=utf-8");

            Transport.send(message);
            logger.info("✓ Email sent with {} job(s)", jobs.size());
        } catch (MessagingException e) {
            logger.error("✗ Email failed: {}", e.getMessage());
        }
    }

    private String buildHtmlContent(List<Job> jobs) {
        StringBuilder html = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        html.append("<html><body style='font-family: Arial, sans-serif;'>");
        html.append("<h2>🔍 New Selenium + Java Jobs (10+ Years Experience)</h2>");
        html.append("<p><strong>Found at:</strong> ").append(LocalDateTime.now().format(formatter)).append("</p>");
        html.append("<hr>");

        for (Job job : jobs) {
            html.append("<div style='border: 1px solid #ddd; padding: 15px; margin: 10px 0; border-radius: 5px;'>");
            html.append("<h3 style='margin-top: 0;'>").append(job.getJobTitle()).append("</h3>");
            html.append("<p><strong>Company:</strong> ").append(job.getEmployerName()).append("</p>");
            html.append("<p><strong>Location:</strong> ").append(job.getJobLocation()).append("</p>");
            html.append("<p><strong>Type:</strong> ").append(job.getEmploymentType()).append("</p>");
            html.append("<p><strong>Posted:</strong> ").append(job.getPostedAt()).append("</p>");
            html.append("<p><a href='").append(job.getApplyLink())
                  .append("' style='background-color: #007bff; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px;'>");
            html.append("Apply Now →</a></p>");
            
            String description = job.getJobDescription();
            if (description != null && description.length() > 500) {
                html.append("<details><summary>View Full Description</summary>");
                html.append("<p>").append(description.substring(0, 500)).append("...</p>");
                html.append("</details>");
            }
            
            html.append("</div>");
        }

        html.append("</body></html>");
        return html.toString();
    }
}
