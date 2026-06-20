# Selenium + Java Job Monitor 🎯

Automatically monitor job listings for Selenium + Java positions with 10+ years of experience and receive email alerts every 5 minutes.

## Features ✨

- 🔍 **Automated Job Search** - Checks every 5 minutes for new Selenium + Java jobs
- 📧 **Email Alerts** - Receive formatted HTML emails with job details
- 🛡️ **Smart Filtering** - Filters for 10+ years experience requirement
- 📝 **Duplicate Detection** - Avoids sending duplicate job notifications
- 🚀 **Always Running** - Set up as a background service (24/7)
- 💻 **Java-Based** - Professional, object-oriented design

## Quick Start

### Prerequisites
- Java 11+
- Maven 3.6+
- Gmail account with 2FA enabled
- RapidAPI account (free)

### Setup (5 minutes)

1. **Clone the repository:**
```bash
git clone https://github.com/shukladilip9/selenium-job-monitor.git
cd selenium-job-monitor
```

2. **Get API Keys:**
   - RapidAPI: https://rapidapi.com/ → Search "JSearch" → Subscribe
   - Gmail: https://myaccount.google.com/ → Security → App passwords

3. **Configure credentials:**
Edit `src/main/java/com/jobmonitor/SeleniumJobMonitor.java`:
```java
String senderEmail = "your_email@gmail.com";        // Change this
String senderPassword = "xxxx xxxx xxxx xxxx";       // Change this
String recipientEmail = "your_email@gmail.com";     // Change this
String rapidApiKey = "your_rapidapi_key_here";      // Change this
```

4. **Build and run:**
```bash
mvn clean package
java -jar target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar
```

## Configuration

### Change Check Interval
Edit `SeleniumJobMonitor.java`:
```java
private static final long INTERVAL_MILLIS = 300_000; // 5 minutes
```

### Change Job Keywords
Edit `JobFilter.java`:
```java
String[] keywords = {"selenium", "java", "10 years", "10+", "senior"};
```

## Running 24/7

### Windows
Create `run.bat`:
```batch
@echo off
java -jar target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar
pause
```
Add to Task Scheduler to run at startup

### Linux/Mac
```bash
nohup java -jar target/selenium-job-monitor-1.0.0-jar-with-dependencies.jar > job-monitor.log 2>&1 &
```

## Project Structure

```
src/main/java/com/jobmonitor/
├── SeleniumJobMonitor.java       # Main class
├── config/EmailConfig.java       # Email configuration
├── model/Job.java                # Job data model
└── service/
    ├── JobApiService.java        # JSearch API integration
    ├── JobFilter.java            # Job filtering logic
    ├── EmailService.java         # Email sending
    └── JobStorage.java           # Persistent job storage
```

## Output Example

```
🚀 Selenium Job Monitor Started
⏰ Checking every 5 minutes for Selenium + Java jobs (10+ years experience)
================================================================
🔍 Checking jobs at 14:30:25
✓ Fetched 25 jobs from API
✓ Filtered 3 matching jobs
✓ Email sent with 3 job(s)
```

## Troubleshooting

| Issue | Solution |
|-------|----------|
| "Authentication failed" | Ensure 2FA enabled on Gmail, use 16-char app password |
| "No jobs found" | Check RapidAPI key validity and credits |
| Build fails | Run `mvn clean install` |
| "Class not found" | Rebuild: `mvn clean package` |

## Support

- **RapidAPI JSearch:** https://rapidapi.com/laimoon/api/jsearch
- **Gmail App Passwords:** https://support.google.com/accounts/answer/185833
- **Maven:** https://maven.apache.org/

## License

MIT License - Feel free to use and modify

## Author

@shukladilip9

---

**Happy Job Hunting! 🚀**
