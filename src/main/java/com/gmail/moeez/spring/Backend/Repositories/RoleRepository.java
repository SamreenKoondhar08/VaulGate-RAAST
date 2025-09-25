package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
//public interface repSchedulerDefinitionRepository extends CrudRepository<RepSchedulerDefinition, Long> {
public interface RoleRepository extends JpaRepository<Role, Long> {

    @Query("select role from Role role where role.creatorUser = :user")
    List<Role> findRolesByCreatorUser(User user);

    @Query("select distinct count(entity) from Role entity WHERE entity.name = :roleName" )
    Integer countDistinctByRoleName(@Param("roleName")String roleName);

    @Query("select entity from Role entity " +
            "WHERE" +
            "(:roleName is null or entity.name =:roleName) order by entity.id desc "
    ) List<Role> findByFilterCriteria(@Param("roleName") String roleName, Pageable sort);

    @Query("select count(entity) from Role entity " +
            "WHERE" +
            "(:roleName is null or entity.name =:roleName) order by entity.id desc "
    ) Integer countFindByFilterCriteria(@Param("roleName") String roleName);


    /**
     * Get Enabled Role List to be assigned to user in user form
     */
    @Query("select entity from Role entity WHERE" +
            "(:roleName is null or entity.name =:roleName) " +
            "and entity.status = '1'" + //Enabled
            "order by entity.id desc "
    ) List<Role> findAllEnabledRoles(@Param("roleName") String roleName, Pageable pageable);

    /**
     * Get Enabled Role List to be assigned to user in user form
     */
    @Query("select count(entity) from Role entity WHERE" +
            "(:roleName is null or entity.name =:roleName) " +
            "and entity.status = '1'" + //Enabled
            "order by entity.id desc "
    ) Integer countAllEnabledRoles(@Param("roleName") String roleName);

}
