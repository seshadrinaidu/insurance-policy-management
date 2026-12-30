package com.msn.insurance_policy_management.repository;

import com.msn.insurance_policy_management.entity.InsurancePolicyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsuranceRepo extends JpaRepository<InsurancePolicyEntity,Long> {
}
