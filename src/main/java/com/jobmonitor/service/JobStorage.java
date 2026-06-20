package com.jobmonitor.service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class JobStorage {
    private static final Logger logger = LoggerFactory.getLogger(JobStorage.class);
    private static final String STORAGE_FILE = "found_jobs.json";
    private final Gson gson = new Gson();
    private final Map<String, LocalDateTime> jobs = new HashMap<>();

    public JobStorage() {
        loadJobs();
    }

    private void loadJobs() {
        try {
            if (Files.exists(Paths.get(STORAGE_FILE))) {
                JsonObject json = gson.fromJson(new FileReader(STORAGE_FILE), JsonObject.class);
                json.keySet().forEach(key -> 
                    jobs.put(key, LocalDateTime.now())
                );
                logger.info("✓ Loaded {} previously found jobs", jobs.size());
            }
        } catch (IOException e) {
            logger.warn("⚠ Could not load job storage: {}", e.getMessage());
        }
    }

    public Set<String> getFoundJobIds() {
        return new HashSet<>(jobs.keySet());
    }

    public void saveJob(String jobId) {
        jobs.put(jobId, LocalDateTime.now());
        saveToFile();
    }

    private void saveToFile() {
        try (FileWriter writer = new FileWriter(STORAGE_FILE)) {
            JsonObject json = new JsonObject();
            jobs.forEach((id, timestamp) -> 
                json.addProperty(id, timestamp.toString())
            );
            gson.toJson(json, writer);
        } catch (IOException e) {
            logger.error("✗ Error saving jobs: {}", e.getMessage());
        }
    }
}
