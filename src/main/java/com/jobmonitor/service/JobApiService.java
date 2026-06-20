package com.jobmonitor.service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.jobmonitor.model.Job;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JobApiService {
    private static final Logger logger = LoggerFactory.getLogger(JobApiService.class);
    private final String rapidApiKey;
    private final Gson gson = new Gson();

    public JobApiService(String rapidApiKey) {
        this.rapidApiKey = rapidApiKey;
    }

    public List<Job> fetchJobs() {
        List<Job> jobs = new ArrayList<>();
        
        try (HttpClient client = HttpClients.createDefault()) {
            String url = "https://jsearch.p.rapidapi.com/search?query=Selenium%20Java%20developer&page=1&num_pages=1&date_posted=last_24h";
            
            HttpGet request = new HttpGet(url);
            request.setHeader("X-RapidAPI-Key", rapidApiKey);
            request.setHeader("X-RapidAPI-Host", "jsearch.p.rapidapi.com");

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);
            
            if (response.getCode() == 200) {
                JsonObject jsonResponse = gson.fromJson(
                    new InputStreamReader(response.getEntity().getContent()),
                    JsonObject.class
                );
                
                if (jsonResponse.has("data")) {
                    JsonArray data = jsonResponse.getAsJsonArray("data");
                    for (int i = 0; i < data.size(); i++) {
                        Job job = gson.fromJson(data.get(i), Job.class);
                        jobs.add(job);
                    }
                }
                logger.info("✓ Fetched {} jobs from API", jobs.size());
            } else {
                logger.error("✗ API error: HTTP {}", response.getCode());
            }
        } catch (Exception e) {
            logger.error("✗ Error fetching jobs: {}", e.getMessage());
        }
        
        return jobs;
    }
}
