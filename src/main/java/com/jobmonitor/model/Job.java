package com.jobmonitor.model;

import com.google.gson.annotations.SerializedName;

public class Job {
    @SerializedName("job_id")
    private String jobId;
    
    @SerializedName("job_title")
    private String jobTitle;
    
    @SerializedName("employer_name")
    private String employerName;
    
    @SerializedName("job_location")
    private String jobLocation;
    
    @SerializedName("job_description")
    private String jobDescription;
    
    @SerializedName("job_posted_at_datetime_utc")
    private String postedAt;
    
    @SerializedName("job_apply_link")
    private String applyLink;
    
    @SerializedName("job_employment_type")
    private String employmentType;

    // Getters
    public String getJobId() { return jobId; }
    public String getJobTitle() { return jobTitle; }
    public String getEmployerName() { return employerName; }
    public String getJobLocation() { return jobLocation; }
    public String getJobDescription() { return jobDescription; }
    public String getPostedAt() { return postedAt; }
    public String getApplyLink() { return applyLink; }
    public String getEmploymentType() { return employmentType; }
}
