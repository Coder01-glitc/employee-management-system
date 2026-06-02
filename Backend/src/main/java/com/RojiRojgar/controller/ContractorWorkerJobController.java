package com.RojiRojgar.controller;

import com.RojiRojgar.model.ContractorWorkerJob;
import com.RojiRojgar.repository.ContractorWorkerJobRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/worker-jobs")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class ContractorWorkerJobController {

    @Autowired
    private ContractorWorkerJobRepository contractorWorkerJobRepository;

    // POST WORKER JOB
    @PostMapping
    public ContractorWorkerJob postWorkerJob(
            @RequestBody ContractorWorkerJob job) {

        job.setStatus("OPEN");

        return contractorWorkerJobRepository.save(job);
    }

    // GET ALL WORKER JOBS
    @GetMapping
    public List<ContractorWorkerJob> getAllWorkerJobs() {

        return contractorWorkerJobRepository.findAll();
    }

    // DELETE WORKER JOB
    @DeleteMapping("/{id}")
    public String deleteWorkerJob(
            @PathVariable Long id) {

        contractorWorkerJobRepository.deleteById(id);

        return "Worker Job Deleted";
    }
}