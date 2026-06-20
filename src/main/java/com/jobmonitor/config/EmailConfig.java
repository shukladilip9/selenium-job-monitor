package com.jobmonitor.config;

public class EmailConfig {
    private String senderEmail;
    private String senderPassword;
    private String recipientEmail;
    private String smtpServer;
    private int smtpPort;
    private String rapidApiKey;

    public EmailConfig(String senderEmail, String senderPassword, 
                       String recipientEmail, String rapidApiKey) {
        this.senderEmail = senderEmail;
        this.senderPassword = senderPassword;
        this.recipientEmail = recipientEmail;
        this.rapidApiKey = rapidApiKey;
        this.smtpServer = "smtp.gmail.com";
        this.smtpPort = 465;
    }

    // Getters
    public String getSenderEmail() { return senderEmail; }
    public String getSenderPassword() { return senderPassword; }
    public String getRecipientEmail() { return recipientEmail; }
    public String getSmtpServer() { return smtpServer; }
    public int getSmtpPort() { return smtpPort; }
    public String getRapidApiKey() { return rapidApiKey; }
}
