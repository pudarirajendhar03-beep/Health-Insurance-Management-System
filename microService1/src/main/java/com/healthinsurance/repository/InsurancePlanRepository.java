
package com.healthinsurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.healthinsurance.entity.InsurancePlan;

public interface InsurancePlanRepository
        extends JpaRepository<InsurancePlan, Long> {

}
