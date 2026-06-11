package com.RojiRojgar.controller;

import com.RojiRojgar.model.WorkerApplication;
import com.RojiRojgar.repository.WorkerApplicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/worker")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class WorkerApplicationController {

    @Autowired
    private WorkerApplicationRepository repository;

    @PostMapping("/apply")
    public WorkerApplication apply(
            @RequestBody WorkerApplication application) {

        application.setStatus("PENDING");

        return repository.save(application);
    }

    @GetMapping("/applications")
    public List<WorkerApplication> getApplications() {

        return repository.findAll();
    }
    @GetMapping("/applications/{email}")
    public List<WorkerApplication> getApplicationsByWorker(
            @PathVariable String email) {

        return repository.findAll()
                .stream()
                .filter(app ->
                        email.equals(app.getWorkerEmail()))
                .toList();
    }
    @GetMapping("/all")
    public List<WorkerApplication> getAllApplications() {

        return repository.findAll();
    }
    @PutMapping("/{id}/{status}")
    public WorkerApplication updateStatus(
            @PathVariable Long id,
            @PathVariable String status) {

        WorkerApplication application =
                repository.findById(id)
                        .orElseThrow();

        application.setStatus(status);

        return repository.save(application);
    }
}