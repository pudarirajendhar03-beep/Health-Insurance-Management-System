
package com.healthinsurance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthinsurance.entity.Policy;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {

    Optional<Policy> findByApplicationId(Long applicationId);

    List<Policy> findByMemberId(Long memberId);

    List<Policy> findByEmail(String email);

}
