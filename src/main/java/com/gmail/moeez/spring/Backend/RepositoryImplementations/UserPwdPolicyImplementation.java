package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Repositories.UserPwdPolicyRepository;
import com.gmail.moeez.spring.Backend.Models.User.UserPwdPolicy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserPwdPolicyImplementation {
    @Autowired
    UserPwdPolicyRepository userPwdPolicyRepository;

    public UserPwdPolicyImplementation() {
    }

    public UserPwdPolicyImplementation(UserPwdPolicyRepository userPwdPolicyRepository) {
        this.userPwdPolicyRepository = userPwdPolicyRepository;
    }

    public List<UserPwdPolicy> findByCriteria(String policyName, String policyType, Boolean isApplicable, String creationDateFrom , String creationDateTo ){
        return this.userPwdPolicyRepository.findByCriteria(policyName, policyType, isApplicable, creationDateFrom, creationDateTo);
    };


    public List<UserPwdPolicy> findByType(String policyType){
        return this.userPwdPolicyRepository.findByType(policyType);
    };

    public UserPwdPolicy findByCode(String policyCode){
        return this.userPwdPolicyRepository.findByCode(policyCode);
    };

    public Long countByCriteria(String policyName, String policyType, Boolean isApplicable, String creationDateFrom , String creationDateTo ){
        return this.userPwdPolicyRepository.countByCriteria(policyName, policyType, isApplicable, creationDateFrom, creationDateTo);
    };
}
