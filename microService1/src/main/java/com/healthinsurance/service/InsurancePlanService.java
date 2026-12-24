
package com.healthinsurance.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.healthinsurance.entity.InsurancePlan;
import com.healthinsurance.repository.InsurancePlanRepository;

@Service
public class InsurancePlanService {

    private final InsurancePlanRepository planRepository;

    public InsurancePlanService(InsurancePlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    // Add Insurance Plan
    public InsurancePlan addPlan(InsurancePlan plan) {
        plan.setActive(true);
        return planRepository.save(plan);
    }

    // Get All Plans
    public List<InsurancePlan> getAllPlans() {
        return planRepository.findAll();
    }

    // Get Plan By ID
    public InsurancePlan getPlanById(Long planId) {
        return planRepository.findById(planId)
                .orElseThrow(() ->
                    new RuntimeException("Insurance Plan not found"));
    }

    // Update Plan
    public InsurancePlan updatePlan(Long planId, InsurancePlan updatedPlan) {

        InsurancePlan existingPlan = getPlanById(planId);

        existingPlan.setPlanName(updatedPlan.getPlanName());
        existingPlan.setDescription(updatedPlan.getDescription());
        existingPlan.setPremiumAmount(updatedPlan.getPremiumAmount());
        existingPlan.setCoverageAmount(updatedPlan.getCoverageAmount());
        existingPlan.setDurationMonths(updatedPlan.getDurationMonths());

        return planRepository.save(existingPlan);
    }

    // Delete Plan
    public void deletePlan(Long planId) {
        InsurancePlan plan = getPlanById(planId);
        planRepository.delete(plan);
    }
}
