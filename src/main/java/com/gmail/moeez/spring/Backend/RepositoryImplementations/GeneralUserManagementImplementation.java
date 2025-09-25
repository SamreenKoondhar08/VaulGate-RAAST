package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Repositories.GeneralUserManagementRepository;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GeneralUserManagementImplementation {

    @Autowired
    GeneralUserManagementRepository generalUserManagementRepository;

    public GeneralUserManagementImplementation() {
    }

    public GeneralUserManagementImplementation(GeneralUserManagementRepository generalUserManagementRepository) {
        this.generalUserManagementRepository = generalUserManagementRepository;
    }

    @Transactional
    public Integer logoutAllUsers(){
         return this.generalUserManagementRepository.logoutAllUsers();
    }

    @Transactional
    public Integer logoutAllUsersOfThisApplication(@Param("applicationName") String applicationName){
        return this.generalUserManagementRepository.logoutAllUsersOfThisApplication(applicationName);
    }

    @Transactional
    public Integer logoutUser(@Param("currentUser") User currentUser){
        return this.generalUserManagementRepository.logoutUser(currentUser);
    };

    @Transactional
    public List<User> findAllLoggedInUsers(@Param("applicationName") String applicationName){
        return this.generalUserManagementRepository.findAllLoggedInUsersOfThisApplication(applicationName);
    }



}
