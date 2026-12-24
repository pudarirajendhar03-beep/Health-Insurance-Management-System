

package com.healthinsurance.controller;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.healthinsurance.dto.ApplicationRequest;
import com.healthinsurance.dto.ApplicationResponse;
import com.healthinsurance.entity.InsuranceApplication;
import com.healthinsurance.service.ApplicationService;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Create Application
    @PostMapping
    public ResponseEntity<ApplicationResponse> createApplication(
            @Valid @RequestBody ApplicationRequest request) {

        InsuranceApplication application = new InsuranceApplication();

        application.setApplicantName(request.getApplicantName());
        application.setEmail(request.getEmail());
        application.setPhone(request.getPhone());
        application.setAddress(request.getAddress());
        application.setPlanName(request.getPlanName());

        InsuranceApplication saved =
                applicationService.createApplication(application);

        return ResponseEntity.ok(
                applicationService.convertToResponse(saved));
    }

    // Get All Applications
    @GetMapping
    public ResponseEntity<List<ApplicationResponse>> getAllApplications() {

        List<ApplicationResponse> responses =
                applicationService.getAllApplications()
                .stream()
                .map(applicationService::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    // Get Application By ID
    @GetMapping("/{id}")
    public ResponseEntity<ApplicationResponse> getApplicationById(
            @PathVariable Long id) {

        InsuranceApplication application =
                applicationService.getApplicationById(id);

        return ResponseEntity.ok(
                applicationService.convertToResponse(application));
    }

    // Approve Application
    @PutMapping("/{id}/approve")
    public ResponseEntity<ApplicationResponse> approveApplication(
            @PathVariable Long id) {

        InsuranceApplication application =
                applicationService.approveApplication(id);

        return ResponseEntity.ok(
                applicationService.convertToResponse(application));
    }

    // Reject Application
    @PutMapping("/{id}/reject")
    public ResponseEntity<ApplicationResponse> rejectApplication(
            @PathVariable Long id,
            @RequestParam String reason) {

        InsuranceApplication application =
                applicationService.rejectApplication(id, reason);

        return ResponseEntity.ok(
                applicationService.convertToResponse(application));
    }
}
