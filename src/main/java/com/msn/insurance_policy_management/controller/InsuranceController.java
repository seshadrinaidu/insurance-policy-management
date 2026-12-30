package com.msn.insurance_policy_management.controller;

import com.msn.insurance_policy_management.entity.InsurancePolicyEntity;
import com.msn.insurance_policy_management.service.InsurancePolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// Base : http://localhost:8431/insurance
@RequestMapping("/insurance")
public class InsuranceController {

    @Autowired
    InsurancePolicyService insurancePolicyService;

    // POST : http://localhost:8431/insurance
    @PostMapping
    InsurancePolicyEntity createPolicy(@RequestBody InsurancePolicyEntity insurancePolicyEntity) {
        return insurancePolicyService.createPolicy(insurancePolicyEntity);
    }

    // GET : http://localhost:8431/insurance
    @GetMapping
    List<InsurancePolicyEntity> getAllPolicies() {
        return insurancePolicyService.getAllPolicies();
    }

    // GET : http://localhost:8431/insurance/getPolicyById/{id}
    @GetMapping("/getPolicyById/{id}")
    InsurancePolicyEntity getPolicyById(@PathVariable("id") Long policyId) {
        return insurancePolicyService.getPolicyById(policyId);
    }

    // PUT : http://localhost:8431/insurance/updatePolicyById/{id}
    @PutMapping("/updatePolicyById/{id}")
    InsurancePolicyEntity updatePolicyById(@PathVariable("id") Long policyId, @RequestBody InsurancePolicyEntity insurancePolicyEntity) {
        return insurancePolicyService.updatePolicyById(insurancePolicyEntity, policyId);
    }

    // DELETE : http://localhost:8431/insurance/deletePolicyById/{id}
    @DeleteMapping("/deletePolicyById/{id}")
    String deletePolicyById(@PathVariable("id") Long policyId) {
        insurancePolicyService.deletePolicyById(policyId);
        return "Insurance Policy with Id " + policyId + " has removed";
    }
}
