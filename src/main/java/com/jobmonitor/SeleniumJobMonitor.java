package com.jobmonitor;

import com.jobmonitor.config.EmailConfig;
import com.jobmonitor.model.Job;
import com.jobmonitor.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SeleniumJobMonitor {
    private static final Logger logger = LoggerFactory.getLogger(SeleniumJobMonitor.class);
    private static final long INTERVAL_MILLIS = 300_000; // 5 minutes
    
    private final JobApiService apiService;
    private final JobFilter jobFilter;
    private final EmailService emailService;
    private final JobStorage jobStorage;

    public SeleniumJobMonitor(EmailConfig config) {
        this.apiService = new JobApiService(config.getRapidApiKey());
        this.jobStorage = new JobStorage();
        this.jobFilter = new JobFilter(jobStorage.getFoundJobIds());
        this.emailService = new EmailService(config);
    }

    public void start() {
        logger.info("🚀 Selenium Job Monitor Started");
        logger.info("⏰ Checking every 5 minutes for Selenium + Java jobs (10+ years experience)");
        logger.info("================================================================");

        while (true) {
            try {
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                logger.info("🔍 Checking jobs at {}", now.format(formatter));

                // Fetch jobs from API
                List<Job> allJobs = apiService.fetchJobs();
                
                // Filter relevant jobs
                List<Job> matchingJobs = jobFilter.filterJobs(allJobs);
                logger.info("✨ Found {} matching job(s)", matchingJobs.size());

                // Send email if new jobs found
                if (!matchingJobs.isEmpty()) {
                    emailService.sendJobAlert(matchingJobs);
                    
                    // Save found jobs
                    for (Job job : matchingJobs) {
                        jobStorage.saveJob(job.getJobId());
                    }
                }

                // Sleep for 5 minutes
                Thread.sleep(INTERVAL_MILLIS);

            } catch (InterruptedException e) {
                logger.warn("⚠ Monitor interrupted");
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                logger.error("✗ Error: {}", e.getMessage());
                try {
                    Thread.sleep(INTERVAL_MILLIS);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        // ⚠️  CONFIGURE THESE BEFORE RUNNING
        String senderEmail = "your_email@gmail.com";        // CHANGE THIS
        String senderPassword = "xxxx xxxx xxxx xxxx";       // CHANGE THIS (app password)
        String recipientEmail = "your_email@gmail.com";     // CHANGE THIS
        String rapidApiKey = "your_rapidapi_key_here";      // CHANGE THIS

        EmailConfig config = new EmailConfig(
            senderEmail,
            senderPassword,
            recipientEmail,
            rapidApiKey
        );

        SeleniumJobMonitor monitor = new SeleniumJobMonitor(config);
        monitor.start();
    }
}
