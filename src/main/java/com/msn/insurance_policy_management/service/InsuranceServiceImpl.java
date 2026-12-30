package com.msn.insurance_policy_management.service;

import com.msn.insurance_policy_management.entity.InsurancePolicyEntity;
import com.msn.insurance_policy_management.repository.InsuranceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InsuranceServiceImpl implements InsurancePolicyService{
    @Autowired
    InsuranceRepo insuranceRepo;
    @Override
    public InsurancePolicyEntity createPolicy(InsurancePolicyEntity policyEntity) {
        return insuranceRepo.save(policyEntity);
    }

    @Override
    public List<InsurancePolicyEntity> getAllPolicies() {
        return insuranceRepo.findAll();
    }

    @Override
    public InsurancePolicyEntity getPolicyById(Long policyId) {
        return insuranceRepo.findById(policyId).get();
    }

    @Override
    public InsurancePolicyEntity updatePolicyById(InsurancePolicyEntity policyEntity, Long policyId) {
        InsurancePolicyEntity existingPolicy = getPolicyById(policyId);
        existingPolicy.setPolicyNumber(policyEntity.getPolicyNumber());
        existingPolicy.setCustomerName(policyEntity.getCustomerName());
        existingPolicy.setPolicyType(policyEntity.getPolicyType());
        existingPolicy.setPremiumAmount(policyEntity.getPremiumAmount());
        existingPolicy.setCoverageAmount(policyEntity.getCoverageAmount());
        existingPolicy.setStartDate(policyEntity.getStartDate());
        existingPolicy.setExpiryDate(policyEntity.getExpiryDate());
        existingPolicy.setPolicyStatus(policyEntity.getPolicyStatus());
        return insuranceRepo.save(existingPolicy);
    }


    @Override
    public void deletePolicyById(Long policyId) {
        insuranceRepo.deleteById(policyId);
    }
}
