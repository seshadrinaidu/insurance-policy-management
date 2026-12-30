package com.msn.insurance_policy_management.service;

import com.msn.insurance_policy_management.entity.InsurancePolicyEntity;

import java.util.List;

public interface InsurancePolicyService {
    InsurancePolicyEntity createPolicy(InsurancePolicyEntity policyEntity);
    List<InsurancePolicyEntity> getAllPolicies();
    InsurancePolicyEntity getPolicyById(Long policyId);
    InsurancePolicyEntity updatePolicyById(InsurancePolicyEntity policyEntity, Long policyId);
    void deletePolicyById(Long policyId);
}
