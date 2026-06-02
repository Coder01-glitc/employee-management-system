package com.RojiRojgar.repository;

import com.RojiRojgar.model.ContractorApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContractorApplicationRepository
        extends JpaRepository<ContractorApplication, Long> {

    List<ContractorApplication> findByStatus(String status);
}