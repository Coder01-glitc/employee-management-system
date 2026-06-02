package com.RojiRojgar.model;

import jakarta.persistence.*;

@Entity
public class WorkerApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long workerJobId;

    private String workerEmail;

    private String status;

    public WorkerApplication() {
    }

    public Long getId() {
        return id;
    }

    public Long getWorkerJobId() {
        return workerJobId;
    }

    public void setWorkerJobId(Long workerJobId) {
        this.workerJobId = workerJobId;
    }

    public String getWorkerEmail() {
        return workerEmail;
    }

    public void setWorkerEmail(String workerEmail) {
        this.workerEmail = workerEmail;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}