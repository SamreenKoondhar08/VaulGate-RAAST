package com.gmail.moeez.spring.Backend.Repositories;


import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GeneralUserManagementRepository extends JpaRepository<User, Long> {
//    List<Employee> findByLastNameStartsWithIgnoreCase(String lastName);

    @Modifying(flushAutomatically = true)
    @Query("update User user set user.logged = '0', user.loggedInOnApplication = '' where user.logged = true and user.loggedInOnApplication = :applicationName")
    Integer logoutAllUsersOfThisApplication(@Param("applicationName") String applicationName);

//    @Modifying(clearAutomatically = true)
    @Modifying(flushAutomatically = true)
    @Query("update User user set user.logged = '0' where user.logged = true")
    Integer logoutAllUsers();

    @Modifying(flushAutomatically = true)
    @Query("update User user set user.logged = '0' where user = :currentUser ")
    Integer logoutUser(@Param("currentUser") User currentUser);

    @Query("select user from User user " +
            "where user.logged = true " +
            "and user.loggedInOnApplication = :applicationName")
    List<User> findAllLoggedInUsersOfThisApplication(@Param("applicationName") String applicationName);
}