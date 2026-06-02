package com.RojiRojgar.model;

import jakarta.persistence.*;

@Entity
public class ContractorWorkerJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contractorEmail;

    private String jobTitle;

    private String workerType;

    private String location;

    private Integer workersRequired;

    private Double salaryPerDay;

    private String status;

    public ContractorWorkerJob() {
    }

    public Long getId() {
        return id;
    }

    public String getContractorEmail() {
        return contractorEmail;
    }

    public void setContractorEmail(String contractorEmail) {
        this.contractorEmail = contractorEmail;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getWorkerType() {
        return workerType;
    }

    public void setWorkerType(String workerType) {
        this.workerType = workerType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getWorkersRequired() {
        return workersRequired;
    }

    public void setWorkersRequired(Integer workersRequired) {
        this.workersRequired = workersRequired;
    }

    public Double getSalaryPerDay() {
        return salaryPerDay;
    }

    public void setSalaryPerDay(Double salaryPerDay) {
        this.salaryPerDay = salaryPerDay;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}