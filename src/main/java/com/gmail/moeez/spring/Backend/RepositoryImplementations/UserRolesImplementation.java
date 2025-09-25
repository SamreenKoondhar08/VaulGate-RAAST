package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Repositories.UserRolesRepository;
import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserRolesImplementation {
    @Autowired
    UserRolesRepository userRolesRepository;

    public UserRolesImplementation(UserRolesRepository userRolesRepository) {
        this.userRolesRepository = userRolesRepository;
    }

    public UserRolesImplementation() {
    }

    List<Role> findUserRoles(User user){
        return this.userRolesRepository.findUserRoles(user);
    };


}
