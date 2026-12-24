
package com.healthinsurance.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.healthinsurance.entity.Policy;
import com.healthinsurance.repository.PolicyRepository;

@Service
public class PolicyService {

    private final PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
    }

    public List<Policy> getPoliciesByMemberId(Long memberId) {
        return policyRepository.findByMemberId(memberId);
    }

    public Policy getPolicyByApplicationId(Long applicationId) {
        return policyRepository.findByApplicationId(applicationId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
    }

    public Policy savePolicy(Policy policy) {
        return policyRepository.save(policy);
    }

    public void deletePolicy(Long id) {
        Policy policy = getPolicyById(id);
        policyRepository.delete(policy);
    }
}
