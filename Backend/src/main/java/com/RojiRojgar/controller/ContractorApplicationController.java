package com.RojiRojgar.controller;

import com.RojiRojgar.model.ContractorApplication;
import com.RojiRojgar.repository.ContractorApplicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contractor")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class ContractorApplicationController {

    @Autowired
    private ContractorApplicationRepository contractorApplicationRepository;

    // Contractor Apply For Company Job
    @PostMapping("/apply")
    public ContractorApplication applyForJob(
            @RequestBody ContractorApplication application) {

        application.setStatus("PENDING");

        return contractorApplicationRepository.save(application);
    }

    // GET ALL APPLICATIONS
    @GetMapping("/applications")
    public List<ContractorApplication> getApplications() {
        return contractorApplicationRepository.findAll();
    }

    // APPROVE APPLICATION
    @PutMapping("/applications/{id}/approve")
    public ContractorApplication approveApplication(
            @PathVariable Long id) {

        ContractorApplication application =
                contractorApplicationRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Application Not Found"));

        application.setStatus("APPROVED");

        return contractorApplicationRepository.save(application);
    }

    // REJECT APPLICATION
    @PutMapping("/applications/{id}/reject")
    public ContractorApplication rejectApplication(
            @PathVariable Long id) {

        ContractorApplication application =
                contractorApplicationRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Application Not Found"));

        application.setStatus("REJECTED");

        return contractorApplicationRepository.save(application);
    }
}