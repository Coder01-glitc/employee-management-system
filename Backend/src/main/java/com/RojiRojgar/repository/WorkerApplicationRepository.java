package com.RojiRojgar.repository;

import com.RojiRojgar.model.WorkerApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerApplicationRepository
        extends JpaRepository<WorkerApplication, Long> {
}