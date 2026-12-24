
package com.healthinsurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.healthinsurance.entity.InsuranceApplication;

public interface ApplicationRepository
        extends JpaRepository<InsuranceApplication, Long> {

}
