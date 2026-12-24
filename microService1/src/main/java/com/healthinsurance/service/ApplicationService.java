

package com.healthinsurance.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.healthinsurance.dto.ApplicationResponse;
import com.healthinsurance.entity.InsuranceApplication;
import com.healthinsurance.repository.ApplicationRepository;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    // Create Application
    public InsuranceApplication createApplication(InsuranceApplication application) {
        application.setId(null);
        application.setStatus("PENDING");
        application.setCreatedAt(LocalDateTime.now());

        return applicationRepository.save(application);
    }

    // Get All Applications
    public List<InsuranceApplication> getAllApplications() {
        return applicationRepository.findAll();
    }

    // Get Application By ID
    public InsuranceApplication getApplicationById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found: " + id));
    }

    // Approve Application
    public InsuranceApplication approveApplication(Long id) {
        InsuranceApplication application = getApplicationById(id);

        application.setStatus("APPROVED");
        application.setRejectionReason(null);

        return applicationRepository.save(application);
    }

    // Reject Application
    public InsuranceApplication rejectApplication(Long id, String reason) {
        InsuranceApplication application = getApplicationById(id);

        application.setStatus("REJECTED");
        application.setRejectionReason(reason);

        return applicationRepository.save(application);
    }

    // Convert Entity to Response DTO
    public ApplicationResponse convertToResponse(InsuranceApplication application) {

        ApplicationResponse response = new ApplicationResponse();

        response.setId(application.getId());
        response.setApplicantName(application.getApplicantName());
        response.setEmail(application.getEmail());
        response.setPhone(application.getPhone());
        response.setAddress(application.getAddress());
        response.setPlanName(application.getPlanName());
        response.setStatus(application.getStatus());
        response.setRejectionReason(application.getRejectionReason());
        response.setCreatedAt(application.getCreatedAt());

        return response;
    }
}
