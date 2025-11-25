package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserRoles;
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
public interface UserRolesRepository extends JpaRepository<UserRoles, Long> {

    @Query("select uroles.roles from UserRoles uroles where uroles.user = :user")
    List<Role> findUserRoles(User user);

    /**
     * Made a separate method for update: edit/add of UserRoles
     * @param user
     * @return
     */
    @Query("select entity from UserRoles entity where entity.user = :user")
    List<UserRoles> findUserRolesListFromUser(User user);

    /**
     * Not working
     * @param userRole
     * @return
     */
//    @Modifying//(flushAutomatically = true)
//    @Query("delete from UserRoles entity where entity in (:userRoles)")
//    List<UserRoles> deleteAll(@Param("userRoles") List<UserRoles> userRoles);

    @Modifying//(flushAutomatically = true)
    @Query("delete from UserRoles entity where entity = :userRoles")
    int deleteObject(@Param("userRoles") UserRoles userRole);


    // Bulk Export Added by Samreen Koondhar on 06/11/2025
    @Query("select entity from Role entity WHERE" +
            "(:roleName is null or entity.name =:roleName) " +
            "order by entity.id desc "
    ) List<Role> findAllRolesForDownload(
            @Param("roleName") String roleName);

    /// //////END
}
