
package com.healthinsurance.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.healthinsurance.entity.Policy;
import com.healthinsurance.service.PolicyService;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @GetMapping
    public ResponseEntity<List<Policy>> getAllPolicies() {
        return ResponseEntity.ok(policyService.getAllPolicies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Policy> getPolicyById(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.getPolicyById(id));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<Policy>> getPoliciesByMemberId(
            @PathVariable Long memberId) {
        return ResponseEntity.ok(
                policyService.getPoliciesByMemberId(memberId));
    }

    @GetMapping("/application/{applicationId}")
    public ResponseEntity<Policy> getPolicyByApplicationId(
            @PathVariable Long applicationId) {
        return ResponseEntity.ok(
                policyService.getPolicyByApplicationId(applicationId));
    }

    @PostMapping
    public ResponseEntity<Policy> createPolicy(@RequestBody Policy policy) {
        return ResponseEntity.ok(policyService.savePolicy(policy));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePolicy(@PathVariable Long id) {
        policyService.deletePolicy(id);
        return ResponseEntity.ok("Policy deleted successfully");
    }
}
