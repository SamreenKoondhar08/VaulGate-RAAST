package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.UserRoles;
import com.gmail.moeez.spring.Backend.Models.User.UserStatus;
import com.gmail.moeez.spring.Backend.Repositories.UserRepository;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Repositories.UserRolesRepository;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserRepositoryImplementation  {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRolesRepository userRolesRepository;

    @PersistenceContext
    private EntityManager em;

    public UserRepositoryImplementation() {
    }

    public UserRepositoryImplementation(EntityManager entityManager, UserRepository userRepository) {
        this.em = entityManager;
//        this.userRepository = userRepository;
    }

    public UserRepositoryImplementation(UserRepository userRepository) {
//        this.userRepository = userRepository;
    }

    public UserRepositoryImplementation(EntityManager entityManager) {
        this.em = entityManager;
    }


    public List<User> findlAllByCriteria(UserService.UserCriteria userCriteria, int count, String sortProp, boolean isAsc){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<User> cq = cb.createQuery(User.class);
        Root<User> user = cq.from(User.class);
        List<Predicate> predicates = new ArrayList<>();

//        if (userCriteria == null) {
//            predicates.add(cb.equal(book.get("author"), authorName));
//        }

        if (userCriteria.firstName != null) {
            predicates.add(cb.equal(user.get("firstName"), userCriteria.firstName));
        }

        if (userCriteria.username != null) {
            predicates.add(cb.equal(user.get("username"), userCriteria.username));
        }

        if (userCriteria.prefix != null) {
            predicates.add(cb.equal(user.get("prefix"), userCriteria.prefix));
        }

        if (userCriteria.gender != null) {
            predicates.add(cb.equal(user.get("gender"), userCriteria.gender));
        }

        if (userCriteria.status != null && userCriteria.status.size() > 0) {
            predicates.add(cb.equal(user.get("status"), userCriteria.status));
        }

        if (userCriteria.logged != null) {
            predicates.add(cb.equal(user.get("logged"), userCriteria.logged));
        }

        if (userCriteria.monitorExpirable != null) {
            predicates.add(cb.equal(user.get("monitorExpirable"), userCriteria.monitorExpirable));
        }

        if (userCriteria.personnelCode != null) {
            predicates.add(cb.equal(user.get("personnelCode"), userCriteria.personnelCode));
        }

        if (userCriteria.nationalCode != null) {
            predicates.add(cb.equal(user.get("nationalCode"), userCriteria.nationalCode));
        }

        if (userCriteria.ip != null && userCriteria.ip.length() > 0) {
            predicates.add(cb.like(user.get("ip"), "%" + userCriteria.ip + "%"));
        }

//            Remaining
//        roles, creatorUser, createdDateTime, lastLoginDate, branch



        //This line puts every where clause object into the where clause
        cq.where(predicates.toArray(new Predicate[0]));

        return em.createQuery(cq).getResultList();
    }

    public List<User> findlAllByCriteria(UserService.UserCriteria userCriteria){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<User> cq = cb.createQuery(User.class);
        Root<User> user = cq.from(User.class);
        List<Predicate> predicates = new ArrayList<>();

        return em.createQuery(cq).getResultList();
    }

    public List<User> findlAllByCriteria2(UserService.UserCriteria userCriteria){
        Criteria crit = em.unwrap(Session.class).createCriteria(User.class);
        crit.add(Restrictions.eq("firstName", userCriteria.firstName));
        List<User> students = crit.list();
        return students;
    }

    public User findUserById(Integer Id){
        return this.userRepository.findUserById(Id);
    }

    public User findUserByUsername(String username){
        return this.userRepository.findUserByUsername(username);
    }

    public List<User> findAllOrderById(){
        return this.userRepository.findAllOrderById();
    };

    public Long countAll(){
        return this.userRepository.countAll();
    };

    public List<User> findAll() {
        return this.userRepository.findAll();
    }

    public User findById(User user){
        return this.userRepository.findById(user.getId());
    }


//    @Transactional
//    public void save(User user) throws Exception{
//        List<UserRoles> userRolesFromDB = this.userRolesRepository.findUserRolesListFromUser(user);
//
//        if(userRolesFromDB.size() > 0) {
//            /**
//             * User Selected Roles minus Roles in DB
//             */
//            List<UserRoles> newElements = new ArrayList<>();
////            newElements.addAll(user.getNewUserRoles());
////            newElements.removeAll(userRolesFromDB);
//
//            //Looping through selected roles
//
//
//            for(Role role : user.getRoleList()){
//                for(UserRoles userRoles : userRolesFromDB){
//                    if(!userRoles.getRoles().equals(role)){
//                        UserRoles newUserRole = new UserRoles();
//                        newUserRole.setCreatorUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));
//                        newUserRole.setRoles(role);
//                        newUserRole.setUser(user);
//                        newElements.add(newUserRole);
//                    }
//                }
//            }
//
//
//
//
//            /**
//             * Roles in DB minus User Selected Roles
//             */
//            List<UserRoles> missingRoles = new ArrayList<>();
//            missingRoles.addAll(userRolesFromDB);
//            missingRoles.removeAll(user.getNewUserRoles());
//
//            if (missingRoles.size() > 0) {
//                this.userRolesRepository.deleteAll(missingRoles);
//            }
//
//            if (newElements.size() > 0) {
//                if (!((this.userRolesRepository.saveAll(newElements)).size() > 0)) {
//                    throw new Exception("Unable To save new Selected Roles");
//                }
//                ;
//            }
//        }else{
//            if (user.getRoleList().size() > 0) {
//                for(Role role : user.getRoleList()){
//                    UserRoles userRoles = new UserRoles()
//                }
//            }
//        }
//
//        this.userRepository.save(user);
//    }

    public User save(User user){
        return this.userRepository.save(user);
    }

    @Transactional
    public Integer logoutUser(@Param("currentUser") User currentUser){
        return this.userRepository.logoutUser(currentUser);
    };

//    @Transactional
//    public void saveWithUserRoles(User user) throws Exception{
////        List<UserRoles> userRolesFromDB = this.userRolesRepository.findUserRolesListFromUser(user);
//        List<UserRoles> newUserRoles = new ArrayList<>();
//
//
////        if(user.getNewUserRoles().size()>0) {
////            //////////////////////////////////////////////////////////////////////////
////            List<UserRoles> commonUserRoles = new ArrayList<>();
////
////            //Getting Common Roles (DB VS Selected From Tree)
////            for (UserRoles userRoles : user.getNewUserRoles()) {
////                for (Role role : user.getRoleList()) {
////                    if (userRoles.getRoles().equals(role)) {
////                        commonUserRoles.add(userRoles);
////                    }
////                }
////            }
////
////            //Getting new UserRoles (Common User Roles VS Selected From Tree)
////            for (Role role : user.getRoleList()) {
////                //If common roles are present, compare the role of Selected Roles and common roles
////                if(commonUserRoles.size() > 0) {
////                    for (UserRoles userRoles : commonUserRoles) {
////                        if (!userRoles.getRoles().equals(role)) {
////                            UserRoles newRoles = new UserRoles();
////                            newRoles.setCreatorUser((User) SpringVaadinSession.getCurrent().getAttribute("User"));
////                            newRoles.setUser(user);
////                            newRoles.setRoles(role);
////
////                            newUserRoles.add(newRoles);
////                        }
////                    }
////                }
////                //If common roles are not present
////                else{
////                    UserRoles newRoles = new UserRoles();
////                    newRoles.setCreatorUser((User) SpringVaadinSession.getCurrent().getAttribute("User"));
////                    newRoles.setUser(user);
////                    newRoles.setRoles(role);
////
////                    newUserRoles.add(newRoles);
////                }
////            }
////
////            //Removing common elements from the list to be deleted
////            user.getNewUserRoles().removeAll(commonUserRoles);
////
////            //Deleting the now not selected roles
//////            this.userRolesRepository.deleteAll(user.getNewUserRoles());
////
////            if (newUserRoles.size() > 0) {
////                user.getNewUserRoles().addAll(newUserRoles);
//////                newUserRoles = this.userRolesRepository.saveAll(newUserRoles);
//////                if (!(newUserRoles.size() > 0)) {
//////                    throw new Exception("Unable to save the new Roles in DB");
//////                }
////            }
////
////        //////////////////////////////////////////////////////////////////
////        }else{
////            for(Role role : user.getRoleList()){
////                UserRoles newRoles = new UserRoles();
////                newRoles.setCreatorUser((User) SpringVaadinSession.getCurrent().getAttribute("User"));
////                newRoles.setUser(user);
////                newRoles.setRoles(role);
////
////                newUserRoles.add(newRoles);
////            }
////
////            if (newUserRoles.size() > 0) {
////                user.getNewUserRoles().addAll(newUserRoles);
////
//////                newUserRoles = this.userRolesRepository.saveAll(newUserRoles);
//////                if (!(newUserRoles.size() > 0)) {
//////                    throw new Exception("Unable to save the new Roles in DB");
//////                }
////            }
////
////        }
//
//
//
////        user.getRoleList().clear();
////        user.getRoleList().removeAll(user.getRoleList());
//
//        List<UserRoles>userSelectedRoleList = new ArrayList<>();
//        for(Role userSelectedRoles : user.getRoleList()){
//            UserRoles userSelectedUserRoles = new UserRoles();
//            userSelectedUserRoles.setRoles(userSelectedRoles);
//            userSelectedUserRoles.setCreatorUser((User) SpringVaadinSession.getCurrent().getAttribute("User"));
//            userSelectedUserRoles.setUser(user);
//            userSelectedRoleList.add(userSelectedUserRoles);
//        }
//
//        for(UserRoles userSelectedRole : userSelectedRoleList){
//            for(UserRoles oldUserRoles : user.getNewUserRoles()){
//                if(userSelectedRole.getRoles().equals(oldUserRoles.getRoles())){
//                // Should work when entity map works, but entity map has an issue
////                    newUserRoles.add(oldUserRoles);
//                }
//                else{
//                    newUserRoles.add(userSelectedRole);
//                }
//            }
//        }
//
////        user.setUserRoles(newUserRoles);
//        int saveElementsSize = this.userRolesRepository.saveAll(new ArrayList<>(newUserRoles)).size();
//        if(!(saveElementsSize == newUserRoles.size())){
//            throw new Exception("Unable to save all new User Roles");
//        }
//
//        user = this.userRepository.save(user);
//        if(user.getId() == null ){
//            throw new Exception("Unable to save User in DB");
//        }
//
//    }

    @Transactional
    public void saveWithUserRoles(User user) throws Exception{
        if(user.getId() != null) {
            //Searching for missing elements in roles in DB
            List<UserRoles> rolesInDBMissingInNewSelectedRoles = new ArrayList<>();
            for (UserRoles dbRoles : user.getUserRoles()) {
                if (!user.getNewUserRoles().contains(dbRoles)) {
                    rolesInDBMissingInNewSelectedRoles.add(dbRoles);
                }
            }

            //Deleting Extra old objects
            for (UserRoles deleteRecord : rolesInDBMissingInNewSelectedRoles) {
                if ((this.userRolesRepository.deleteObject(deleteRecord)) <= 0) {
                    throw new Exception("Error in deleting UserRole record");
                }
            }

            user.setUserRoles(user.getNewUserRoles());

            if(!((this.userRolesRepository.saveAll(user.getUserRoles()).size()) == user.getUserRoles().size())){
                throw new Exception("Unable to save all new User Roles");
            }

            if((this.userRepository.save(user).getId()) == null ){
                throw new Exception("Unable to save User in DB");
            }

        }
        else{
            user.setUserRoles(user.getNewUserRoles());

            if((this.userRepository.save(user).getId()) == null ){
                throw new Exception("Unable to save User in DB");
            }

            if(!((this.userRolesRepository.saveAll(user.getUserRoles()).size()) == user.getUserRoles().size())){
                throw new Exception("Unable to save all new User Roles");
            }


        }


    }


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    Data Provider
    public List<User> findAllUser(){
        return this.userRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<User> findAllUser(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("username") String username
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.userRepository.findAllUser(username, pageable);
    }

    public Integer countAllInIntegers(@Param("username") String username){
        return this.userRepository.countAllBy(username);
    }


    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search User by filters Block
     */
    public List<User> findUserByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("username") String username,
            @Param("logged") Boolean logged,
            @Param("status") String status){
        return this.userRepository.findUserByFilterCriteria(
                firstName,
                lastName,
                username,
                logged,
                status,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countUserByFilterCriteria(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("username") String username,
            @Param("logged") Boolean logged,
            @Param("status") String status
    ){
        return this.userRepository.countUserByFilterCriteria(
                firstName,
                lastName,
                username,
                logged,
                status
        );
    }

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////


    public Integer countDistinctByUsername(@Param("username")String username){
        return this.userRepository.countDistinctByUsername(username);
    }

    //region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
    /*Added by Anas for user role permission report*/
    public List<Role> findUserRoles(User user){
        return this.userRolesRepository.findUserRoles(user);
    };
    //endregion



    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----START ---

    public List<User> findAllUsersForDownload(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("username") String username,
            @Param("logged") Boolean logged,
            @Param("status") String status
    ) {
        return this.userRepository.findAllUsersForDownload(
                firstName,
                lastName,
                username,
                logged,
                status
        );
    }
    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----END ---

}
