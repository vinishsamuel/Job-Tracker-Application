package com.example.jobtracker.dto;

import com.example.jobtracker.entity.JobType;

public class JobTypeCountResponse {

    private JobType jobType;
    private long count;

    public JobTypeCountResponse() {
    }

    public JobTypeCountResponse(JobType jobType, long count) {
        this.jobType = jobType;
        this.count = count;
    }

    public JobType getJobType() {
        return jobType;
    }

    public void setJobType(JobType jobType) {
        this.jobType = jobType;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }
}
