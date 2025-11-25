package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Repositories.RoleRepository;
import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // 👈 Yeh import add kiya gaya hai

import java.util.List;

@Service
public class RoleRepositoryImplementation{

    @Autowired
    RoleRepository roleRepository;

    public RoleRepositoryImplementation() {
    }

    public RoleRepositoryImplementation(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<Role> findRolesByCreatorUser(User user){
        return this.roleRepository.findRolesByCreatorUser(user);
    }

    public Integer countDistinctByRoleName(@Param("roleName")String roleName){
        return this.roleRepository.countDistinctByRoleName(roleName);
    }


    public List<Role> findRoleByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("roleName") String roleName
    ){
        return this.roleRepository.findByFilterCriteria(
                roleName,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindRoleByFilterCriteria(@Param("roleName") String roleName){
        return this.roleRepository.countFindByFilterCriteria(roleName);
    }

    @Transactional // 👈 Fix: Ab yeh method transaction ke andar chalega
    public Role save(Role role){
        return this.roleRepository.save(role);
    }

    public List<Role> findAllEnabledRoles(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("roleName")String roleName
    ){ return this.roleRepository.findAllEnabledRoles(roleName, new OffsetBasedPageRequest(offset, limit)); }

    public Integer countAllEnabledRoles(@Param("channelIdOrName")String channelIdOrName){
        return this.roleRepository.countAllEnabledRoles(channelIdOrName);
    }

    //region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
    /*Added by Anas for user role permission report*/
    public List<Role> findAll(){
        return this.roleRepository.findAll();
    }
    //endregion
}