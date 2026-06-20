# Selenium + Java Job Monitor - Setup Guide

## Prerequisites
- Java 11+ installed
- Maven installed
- Gmail account
- RapidAPI account (free)

## Step 1: Get RapidAPI Key
1. Go to https://rapidapi.com/
2. Sign up (free account)
3. Search for "JSearch" API
4. Subscribe to the free plan
5. Copy your API key

## Step 2: Set Up Gmail App Password
1. Go to https://myaccount.google.com/
2. Click "Security" in left sidebar
3. Enable "2-Step Verification" (if not enabled)
4. Search for "App passwords"
5. Select "Mail" and "Windows Computer" (or your device)
6. Copy the 16-character password

## Step 3: Configure the Application
Edit `src/main/java/com/jobmonitor/SeleniumJobMonitor.java`

Replace these values:
```java
String senderEmail = "your_email@gmail.com";        // Your Gmail address
String senderPassword = "xxxx xxxx xxxx xxxx";       // 16-char app password
String recipientEmail = "your_email@gmail.com";     // Where to receive alerts
String rapidApiKey = "your_rapidapi_key_here";      // From RapidAPI
```

## Step 4: Build the Project
```bash
mvn clean package
```

This creates: `target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar`

## Step 5: Run the Monitor
```bash
java -jar target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar
```

Expected output:
```
🚀 Selenium Job Monitor Started
⏰ Checking every 5 minutes for Selenium + Java jobs (10+ years experience)
================================================================
🔍 Checking jobs at 14:30:25
✓ Fetched 25 jobs from API
✓ Filtered 3 matching jobs
✓ Email sent with 3 job(s)
```

## Keep Running 24/7

### Windows (Task Scheduler)
1. Create a `.bat` file:
```batch
@echo off
cd C:\path\to\selenium-job-monitor
java -jar target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar
pause
```
2. Open Task Scheduler
3. Create task → Run at Startup → Select your .bat file

### Mac/Linux (systemd service)
Create `/etc/systemd/system/job-monitor.service`:
```ini
[Unit]
Description=Selenium Job Monitor
After=network.target

[Service]
Type=simple
User=youruser
WorkingDirectory=/path/to/selenium-job-monitor
ExecStart=/usr/bin/java -jar target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target
```

Then run:
```bash
sudo systemctl enable job-monitor
sudo systemctl start job-monitor
sudo systemctl status job-monitor
```

### Mac/Linux (nohup)
```bash
nohup java -jar target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar > job-monitor.log 2>&1 &
```

## Customization

### Change Check Interval
In `SeleniumJobMonitor.java`:
```java
private static final long INTERVAL_MILLIS = 300_000; // 5 minutes
// Options:
// 600000 = 10 mins
// 1800000 = 30 mins
// 3600000 = 1 hour
```

### Change Search Keywords
In `JobFilter.java`:
```java
String[] keywords = {"selenium", "java", "10 years", "10+", "senior"};
```

### Use Different Email Provider

**Outlook:**
```java
props.put("mail.smtp.host", "smtp.office365.com");
props.put("mail.smtp.port", 587);
props.put("mail.smtp.starttls.enable", "true");
```

**Yahoo:**
```java
props.put("mail.smtp.host", "smtp.mail.yahoo.com");
props.put("mail.smtp.port", 465);
```

## Troubleshooting

**"Build fails"**
```bash
mvn clean install
```

**"Authentication failed"**
- Ensure 2FA is enabled on Gmail
- Use the 16-character app password (no spaces)
- Not your regular Gmail password

**"No jobs found"**
- Check RapidAPI key is valid
- Verify you have free API credits
- Check internet connection

**"Class not found"**
```bash
mvn clean package
java -jar target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar
```

## Project Structure
```
selenium-job-monitor/
├── pom.xml
├── src/main/java/com/jobmonitor/
│   ├── SeleniumJobMonitor.java
│   ├── config/EmailConfig.java
│   ├── model/Job.java
│   └── service/
│       ├── JobApiService.java
│       ├── JobFilter.java
│       ├── EmailService.java
│       └── JobStorage.java
└── found_jobs.json (auto-generated)
```

## Support
- RapidAPI JSearch: https://rapidapi.com/laimoon/api/jsearch
- Gmail App Passwords: https://support.google.com/accounts/answer/185833
- Maven: https://maven.apache.org/
