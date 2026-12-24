
package com.healthinsurance.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.healthinsurance.entity.InsurancePlan;
import com.healthinsurance.service.InsurancePlanService;

@RestController
@RequestMapping("/api/plans")
public class InsurancePlanController {

    private final InsurancePlanService planService;

    public InsurancePlanController(InsurancePlanService planService) {
        this.planService = planService;
    }

    // Add Insurance Plan
    @PostMapping
    public ResponseEntity<InsurancePlan> addPlan(
            @RequestBody InsurancePlan plan) {

        return ResponseEntity.ok(planService.addPlan(plan));
    }

    // Get All Plans
    @GetMapping
    public ResponseEntity<List<InsurancePlan>> getAllPlans() {

        return ResponseEntity.ok(planService.getAllPlans());
    }

    // Get Plan By ID
    @GetMapping("/{id}")
    public ResponseEntity<InsurancePlan> getPlanById(
            @PathVariable Long id) {

        return ResponseEntity.ok(planService.getPlanById(id));
    }

    // Update Plan
    @PutMapping("/{id}")
    public ResponseEntity<InsurancePlan> updatePlan(
            @PathVariable Long id,
            @RequestBody InsurancePlan plan) {

        return ResponseEntity.ok(
                planService.updatePlan(id, plan));
    }

    // Delete Plan
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlan(
            @PathVariable Long id) {

        planService.deletePlan(id);

        return ResponseEntity.ok("Insurance Plan deleted successfully");
    }
}
