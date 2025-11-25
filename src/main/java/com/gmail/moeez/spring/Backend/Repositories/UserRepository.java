package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
//public interface repSchedulerDefinitionRepository extends CrudRepository<RepSchedulerDefinition, Long> {
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("select u from User u where u.username = :username")
    User findUserByUsername(String username);


    User findUserById(Integer Id);

    @Query("select u from User u order by u.id")
    List<User> findAllOrderById();

    @Query("select count(u) from User u")
    Long countAll();

    User findById(Integer Id);


    @Query("select user from User user " +
            " where (:username is null or lower(user.username) like lower(concat('%', :username, '%')))"
    )
    List<User> findAllUser(@Param("username") String username, Pageable pageable);

    @Query("select count(user) from User user " +
            " where (:username is null or lower(user.username) like lower(concat('%', :username, '%')))"
    )
    Integer countAllBy(@Param("username") String username);


    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search User by filters Block
     */
    @Query("select entity from User entity WHERE" +
            "(:firstName is null or entity.firstName =:firstName) " +
            "and (:lastName is null or entity.lastName =:lastName) " +
            "and (:username is null or entity.username =:username) " +
            "and (:logged is null or entity.logged =:logged) " +
            "and (:status is null or entity.status =:status) " +
            "order by entity.id desc "
    ) List<User> findUserByFilterCriteria(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("username") String username,
            @Param("logged") Boolean logged,
            @Param("status") String status,
            Pageable sort);

    @Query("select count(entity) from User entity WHERE" +
            "(:firstName is null or entity.firstName =:firstName) " +
            "and (:lastName is null or entity.lastName =:lastName) " +
            "and (:username is null or entity.username =:username) " +
            "and (:logged is null or entity.logged =:logged) " +
            "and (:status is null or entity.status =:status) " +
            "order by entity.id desc "
    ) Integer countUserByFilterCriteria(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("username") String username,
            @Param("logged") Boolean logged,
            @Param("status") String status
    );

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    @Query("select distinct count(entity) from User entity WHERE entity.username = :username" )
    Integer countDistinctByUsername(@Param("username")String username);


    /**
     * Logout selected user , session invalidation operations
     */
    @Modifying(flushAutomatically = true)
    @Query("update User user set user.logged = '0' where user = :currentUser ")
    Integer logoutUser(@Param("currentUser") User currentUser);


    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----START ---
    @Query("select entity from User entity WHERE" +
            "(:firstName is null or entity.firstName =:firstName) " +
            "and (:lastName is null or entity.lastName =:lastName) " +
            "and (:username is null or entity.username =:username) " +
            "and (:logged is null or entity.logged =:logged) " +
            "and (:status is null or entity.status =:status) " +
            "order by entity.id desc "
    ) List<User> findAllUsersForDownload(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("username") String username,
            @Param("logged") Boolean logged,
            @Param("status") String status);
    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----END ---
}
