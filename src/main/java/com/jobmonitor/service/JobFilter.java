package com.jobmonitor.service;

import com.jobmonitor.model.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class JobFilter {
    private static final Logger logger = LoggerFactory.getLogger(JobFilter.class);
    private final Set<String> foundJobIds;

    public JobFilter(Set<String> foundJobIds) {
        this.foundJobIds = foundJobIds;
    }

    public List<Job> filterJobs(List<Job> jobs) {
        List<Job> filtered = new ArrayList<>();
        String[] keywords = {"selenium", "java", "10 years", "10+", "senior"};

        for (Job job : jobs) {
            if (foundJobIds.contains(job.getJobId())) {
                continue; // Skip already found jobs
            }

            String description = (job.getJobDescription() + " " + job.getJobTitle())
                .toLowerCase();

            boolean hasSelenium = description.contains("selenium");
            boolean hasJava = description.contains("java");
            boolean hasExperience = false;

            for (String keyword : keywords) {
                if (description.contains(keyword)) {
                    hasExperience = true;
                    break;
                }
            }

            if (hasSelenium && hasJava && hasExperience) {
                filtered.add(job);
                foundJobIds.add(job.getJobId());
            }
        }

        logger.info("✓ Filtered {} matching jobs", filtered.size());
        return filtered;
    }
}
