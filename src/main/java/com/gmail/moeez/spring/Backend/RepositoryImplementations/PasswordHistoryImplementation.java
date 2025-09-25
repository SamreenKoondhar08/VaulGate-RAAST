package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Repositories.PasswordHistoryRepository;
import com.gmail.moeez.spring.Backend.Models.User.PasswordHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasswordHistoryImplementation {
    @Autowired
    PasswordHistoryRepository passwordHistoryRepository;

    public PasswordHistoryImplementation() {
    }

    public PasswordHistoryImplementation(PasswordHistoryRepository passwordHistoryRepository) {
        this.passwordHistoryRepository = passwordHistoryRepository;
    }

    public List<PasswordHistory> findByUserId(String userId){
        return this.passwordHistoryRepository.findByUserId(userId);
    };

    public List<PasswordHistory> findByCriteria( String userId, String modifiedByUser, String pwdChangeDateFrom, String pwdChangeDateTo){
        return this.passwordHistoryRepository.findByCriteria(userId, modifiedByUser, pwdChangeDateFrom, pwdChangeDateTo);
    }

    public Long countByCriteria( String userId, String modifiedByUser, String pwdChangeDateFrom, String pwdChangeDateTo){
        return this.passwordHistoryRepository.countByCriteria(userId, modifiedByUser, pwdChangeDateFrom, pwdChangeDateTo);
    }

    public Long countAll(){
        return this.passwordHistoryRepository.count();
    }

}
