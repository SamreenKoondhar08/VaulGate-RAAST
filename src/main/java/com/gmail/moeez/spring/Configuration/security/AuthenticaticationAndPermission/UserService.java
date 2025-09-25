package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;

import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserPwdPolicyImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Backend.Models.User.*;

import com.gmail.moeez.spring.Configuration.ApplicationProperties;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.PortalProperties;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.PasswordServicePackage.BasePasswordPolicyService;
import com.gmail.moeez.spring.ui.views.UserManagement.Users.ChangePasswordDialog;
import com.gmail.moeez.spring.ui.views.UserManagement.Users.ForcefullyChangePasswordDialog;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.security.auth.login.LoginException;
import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class UserService {
    protected MyLogger Logger = MyLogger.getLogger(UserService.class);

    //    private UserRepository userRepository;
//    private RoleRepository roleRepository;
    @Autowired
    private RoleRepositoryImplementation roleRepositoryImplementation;

    @Autowired
    public UserRepositoryImplementation userRepositoryImplementation;

    @Autowired
    public UserPwdPolicyImplementation userPwdPolicyImplementation;

    @Autowired
    private BasePasswordPolicyService basePasswordPolicyService;


    public static final String ROOT_USERNAME = "root";
    private Notification notification = new Notification();


//    BasePasswordPolicyService basePasswordPolicyService = new BasePasswordPolicyService();
//    private static final String MAX_WRONG_LOGIN = BasePasswordPolicyService.findByType("L_WPA").getValue();
//    private static final String MAX_WRONG_LOGIN = BasePasswordPolicyService.findByType("L_WPA").getValue();

    //private static final byte MAX_WRONG_LOGIN = 5;


//    public UserService() {
//        this.roleRepositoryImplementation = roleRepositoryImplementation;
//        this.userRepositoryImplementation = userRepositoryImplementation;
//    }

    public UserService(RoleRepositoryImplementation roleRepositoryImplementation, UserRepositoryImplementation userRepositoryImplementation) {
        this.roleRepositoryImplementation = roleRepositoryImplementation;
        this.userRepositoryImplementation = userRepositoryImplementation;
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification.setDuration(10000);
        notification.setPosition(Notification.Position.BOTTOM_END);

    }

    public User findUser(String username) {
//        Session session = HibernateUtil.getCurrentSession();
//        return (User) session.createQuery("from User u where u.username=:username")
//                .setString("username", username)
//                .uniqueResult();

        return (User)this.userRepositoryImplementation.findUserByUsername(username);
    }

//    public static User loadUser(String username) {
//        Session session = HibernateUtil.getCurrentSession();
//        return (User) session.createQuery("from User u where lower(u.username)=lower(:username)")
//                .setString("username", username)
//                .uniqueResult();
//    }

    public  User load(int id) {
//        return HibernateUtil.findById(User.class, id);
        return this.userRepositoryImplementation.findUserById(id);
    }

//    public static List<User> quickFind(String str) {
//        Session session = HibernateUtil.getCurrentSession();
//
//        Query query = session.createQuery("from User ent where '' like :str or ent.id=:id or ent.username like :str or ent.firstName like :str or ent.lastName like :str");
//        query.setParameter("str", HQLBuilder.like(str));
//        try {
//            query.setParameter("id", new Integer(str));
//        } catch (Exception e) {
//            query.setParameter("id", new Integer(0));
//        }
//        return query.list();
//    }

    public static boolean verifyUserPassword(User user, String password) {
        if (user == null || password == null)
            return false;
        String salt = user.getPasswordSalt();
        String encryptedPassword = PasswordService.encrypt(password, salt);
        return encryptedPassword.equals(user.getPassword());
    }

    public void simpleAuthenticate(String username, String password) throws DisabledUserException, LoginException {
        User user = findUser(username);
//        if (user != null && !UserStatus.ENABLED.equals(user.getStatus())) {
        if (user != null && !EnumCaptions.UIUserStatusEnum.ENABLED.getKey().equals(user.getStatus())) {
            notification.setText("Disabled User Exception");
            notification.setOpened(true);
//            throw new DisabledUserException(user.getStatus());
            throw new LoginException("Disabled User Exception");
        }

        if (user == null || !verifyUserPassword(user, password)) {
            notification.setText("Incorrect username or password");
            notification.setOpened(true);
            throw new LoginException("Wrong username or password");
        }
    }

    public User authenticate(String username, String password, String ip) throws LoginException, DisabledUserException, ExpiredUserException {

//        //Hardcoding username and password for testing
//        username = "root";
//        password = "Vaulsys@123";

        User user = findUser(username);
//        String MAX_WRONG_LOGIN = (this.basePasswordPolicyService).findByType("L_WPA").getValue();
        String MAX_WRONG_LOGIN = (this.basePasswordPolicyService).findByCode("L_WPA").getValue();
        String EXPIRED_PASSWORD_REMINDER_DAYS = (this.basePasswordPolicyService).findByCode("EP_REM_DAY").getValue();


        if (user != null) {
//            if (!UserStatus.ENABLED.equals(user.getStatus()))
//                if(UserStatus.EXPIRED.equals(user.getStatus())){
//                    notification.setText("Expired User Exception");
//                    notification.setOpened(true);
//                    throw new ExpiredUserException();
//                }else {
//                    notification.setText("Disabled User Exception");
//                    notification.setOpened(true);
//                    throw new DisabledUserException(user.getStatus());
//                }
//            HibernateUtil.getCurrentSession().lock(user, LockMode.UPGRADE_NOWAIT);
            if (!EnumCaptions.UIUserStatusEnum.ENABLED.getKey().equals(user.getStatus()))
                if(EnumCaptions.UIUserStatusEnum.EXPIRED.getKey().equals(user.getStatus())){
                    makeNotification("Expired User Exception");
                    throw new ExpiredUserException();
                }else {
                    makeNotification("Disabled User Exception");
//                    Logger.error("Disabled User Exception. Username: " + user.getUsername());
                    throw new DisabledUserException(user.getStatus());
                }
//            HibernateUtil.getCurrentSession().lock(user, LockMode.UPGRADE_NOWAIT);
        }


        /**
         * Expiry check
         */
        if (user != null) {
            if ( EnumCaptions.UIUserStatusEnum.ENABLED.getKey().equals(user.getStatus()) && user.getExpiryDays() != null) {
                Long expDays = Long.valueOf(0);
                if(user.getLastEnabledDateTime() != null ) {
                    expDays = ChronoUnit.DAYS.between(user.getLastEnabledDateTime(), LocalDateTime.now());
                }else if(user.getLastLoginDateTime() != null ) {
                    expDays = ChronoUnit.DAYS.between(user.getLastLoginDateTime(), LocalDateTime.now());
                }else if(user.getCreatedDateTime() != null ) {
                    expDays = ChronoUnit.DAYS.between(user.getCreatedDateTime(), LocalDateTime.now());
                }

                if(Long.parseLong(user.getExpiryDays()) <= expDays){
                    user.setStatus(EnumCaptions.UIUserStatusEnum.EXPIRED.getKey());
                    this.userRepositoryImplementation.save(user);

                    makeNotification("Expired User Exception");
                    throw new ExpiredUserException();
                }


                if( expDays < Long.parseLong(EXPIRED_PASSWORD_REMINDER_DAYS)  && expDays > 0){
                    SpringVaadinSession.getCurrent().setAttribute("ShowPasswordExpiryReminder",  true);
                }

            }
        }
        //Disable Multiple Login
        if(user != null && user.getLogged())
        {
            makeNotification("User already logged in");
//            Logger.error("User already logged in. Username: " + user.getUsername());
            throw new LoginException("User already logged in. Username: " + user.getUsername());
        }
        //===============================================================================================

        if (user == null || !verifyUserPassword(user, password)) {
            if (user != null && !"root".equals(username)) {
                byte tries = 0;
                if (user.getNoOfWrongTries() != null)
                    tries = user.getNoOfWrongTries();
                user.setNoOfWrongTries(++tries);
                if (String.valueOf(tries).equals(MAX_WRONG_LOGIN)) {
//                    user.setStatus(UserStatus.SECURITY_BLOCKED);
                    user.setStatus(EnumCaptions.UIUserStatusEnum.SECURITY_BLOCKED.getKey());
                    user.setNoOfWrongTries((byte) 0);
                }
                if (String.valueOf(tries).equals(MAX_WRONG_LOGIN)) {
//                    HibernateUtil.saveOrUpdate(user);
                    this.userRepositoryImplementation.save(user);

                    makeNotification("Disabled User Exception");
//                    Logger.error("Disabled User Exception. Username: " + user.getUsername());
                    throw new DisabledUserException(EnumCaptions.UIUserStatusEnum.SECURITY_BLOCKED.getKey());
                }
            }

            this.userRepositoryImplementation.save(user);

            makeNotification("Bad password");
//            Logger.error("Bad password. Username: " + user.getUsername());
            throw new LoginException("Bad password. Username: " + user.getUsername());
        }

        if (ip != null) {
            user.setPreviousIp(user.getLastIp());
            user.setLastIp(ip);
            user.setLogged(true);
        }
//        user.setPreviousLoginDate(user.getLastLoginDate());
//        user.setLastLoginDate(DateTime.now());
        user.setLastLoginDateTime(LocalDateTime.now());
        user.setNoOfWrongTries((byte) 0);
//        HibernateUtil.saveOrUpdate(user);

        try {
//
//            ApplicationProperties temp = new ApplicationProperties();
//            String temp2 = temp.getPropertyValue("application.name");
            user.setLoggedInOnApplication((new ApplicationProperties()).getPropertyValue("application.name"));
        }catch(Exception e){
            Logger.error("Error in authentication" + ExceptionUtils.getStackTrace(e));
        }

        this.userRepositoryImplementation.save(user);

        user.setAllDeniedPermissions(AccessService.getPermissionsBytes(user.getDeniedPermissions()));
        byte[] allowed = AccessService.getPermissionsBytes(user.getPermissions());

//        for (Role role : user.getRoles())
//            allowed = AccessService.addPermissions(allowed, role.getPermissions());

        List<Role>roles = new ArrayList<>();
        for(UserRoles userRoles : user.getUserRoles()){
            roles.add(userRoles.getRoles());
        }

        for (Role role : roles)
            allowed = AccessService.addPermissions(allowed, role.getPermissions());

        user.setAllAllowedPermissions(allowed);
        return user;
    }

    public static void changeUserPassword(User user, String password) {
        String salt = PasswordService.generateSalt();
        String encryptedPassword = PasswordService.encrypt(password, salt);
        user.setPasswordSalt(salt);
        user.setPassword(encryptedPassword);
    }

//    public static void secLog(UserAction action, Object descObj) {
//        //Authorize authorize = panel.getClass().getAnnotation(Authorize.class);
//        //if (!SwitchApplication.isInTestMode() && authorize != null && authorize.view().isDoLog()) {
//        String ip = ((WebRequest) RequestCycle.get().getRequest()).getHttpServletRequest().getRemoteHost();
//        String desc = null;
//        if (descObj != null) {
//            if (UserAction.CHG_PASS.equals(action)) {
//                desc = descObj.toString();
//                SecurityLog log = new SecurityLog(PrincipalUtil.getCurrentUser().getUsername(), action, ip, true,"", desc);
//                SecurityLogService.Instance.info(log);
//            }
//        }
//    }

    public static boolean hasPermission(User user, Access access) {
        return user != null && !AccessService.hasPermission(user.getAllDeniedPermissions(), access) &&
                AccessService.hasPermission(user.getAllAllowedPermissions(), access);
    }

    public List<Role> getRoles(User user) {
//        String query = "select u.roles from User u where u.id = :userid";
//        Map<String, Object> params = new HashMap<String, Object>(1);
//        params.put("userid", user.getId());
//        return HibernateUtil.find(query, params);

        //THIS WILL NOT WORK
        return this.roleRepositoryImplementation.findRolesByCreatorUser(user);
    }

    public static boolean isRoot(User user) {
        return user != null && ROOT_USERNAME.equals(user.getUsername());
    }

    public  List<User> list(UserCriteria criteria, int first, int count, String sortProp, boolean isAsc) {
//        Session session = HibernateUtil.getCurrentSession();
//        HQLBuilder builder = new HQLBuilder(session, User.class);
//        applyUserCriteria(builder, criteria);
//        builder.addOrder(sortProp, isAsc);
//        Query query = builder.createQuery();
//        query.setFirstResult(first).setMaxResults(count);
//        return (List<User>) query.list();
        return this.userRepositoryImplementation.findlAllByCriteria(criteria, count, sortProp, isAsc);
    }

    public  Long count(UserCriteria criteria) {
//        Session session = HibernateUtil.getCurrentSession();
//        HQLBuilder builder = new HQLBuilder(session, User.class, "select count(*)");
//        applyUserCriteria(builder, criteria);
//        Query query = builder.createQuery();
//        return (Long) query.uniqueResult();
        return this.userRepositoryImplementation.countAll();
    }


    public  void expelOnlineUsers() {
//        Session session = HibernateUtil.getCurrentSession();
//        HQLBuilder builder = new HQLBuilder(session, User.class);
//        builder.addClause("and ent.logged=:logged", "logged", true);
//        Query query = builder.createQuery();
//        List<User> onlineUsers = query.list();
//        for (User onlineUser : onlineUsers) {
//            UserSessionManager.invalidateSession(onlineUser.getUsername());
//        }
    }

//    private static void applyUserCriteria(HQLBuilder builder, UserCriteria uc) {
//        if (uc == null)
//            return;
//
//        if (uc.firstName != null) {
//            builder.addClause("and ent.firstName like :firstName", "firstName", "%" + uc.firstName + "%");
//        }
//        if (uc.lastName != null) {
//            builder.addClause("and ent.lastName like :lastName", "lastName", "%" + uc.lastName + "%");
//        }
//        if (uc.username != null) {
//            builder.addClause("and ent.username like :username", "username", "%" + uc.username + "%");
//        }
//        if (uc.prefix != null) {
//            builder.addClause("and ent.prefix=:prefix", "prefix", uc.prefix);
//        }
//        if (uc.gender != null) {
//            builder.addClause("and ent.gender=:gender", "gender", uc.gender);
//        }
//        if (uc.status != null && uc.status.size() > 0) {
//            builder.addClause("and ent.status in (:status)", "status", uc.status);
//        }
//        if (uc.logged != null) {
//            builder.addClause("and ent.logged=:logged", "logged", uc.logged);
//        }
//        if (uc.monitorExpirable != null) {
//            builder.addClause("and ent.monitorExpirable=:monitorExpirable", "monitorExpirable", uc.monitorExpirable);
//        }
//        if (uc.personnelCode != null) {
//            builder.addClause("and ent.personnelCode like :personnelCode", "personnelCode", HQLBuilder.like(uc.personnelCode));
//        }
//        if (uc.nationalCode != null) {
//            builder.addClause("and ent.nationalCode like :nationalCode", "nationalCode", HQLBuilder.like(uc.nationalCode));
//        }
//        if (uc.ip != null && uc.ip.length() > 0) {
//            builder.addClause("and ent.lastIp like :ip", "ip", uc.ip);
//        }
//        if (uc.roles != null && !uc.roles.isEmpty()) {
//            builder.addClause("and ( select count(r) from ent.roles r where r in (:roles) ) >= :n ", "roles", uc.roles);
//            builder.addParam("n", 1L);
//        }
//
//        if (uc.creatorUser != null && uc.creatorUser.size() > 0)
//            builder.addClause("and ent.creatorUser in (:creatorUser_)", "creatorUser_", uc.creatorUser);
//
//        if (uc.createdDateTime != null) {
//            if (!DateTime.isNullOrUnknown(uc.createdDateTime[0]))
//                builder.addDateTimeGt("createdDateTime", "lcreatedDateTime", uc.createdDateTime[0]);
//            if (!DateTime.isNullOrUnknown(uc.createdDateTime[1]))
//                builder.addDateTimeLt("createdDateTime", "ucreatedDateTime", uc.createdDateTime[1]);
//        }
//
//        if (uc.lastLoginDate != null) {
//            if (!DateTime.isNullOrUnknown(uc.lastLoginDate[0]))
//                builder.addDateTimeGt("lastLoginDate", "llastLoginDate", uc.lastLoginDate[0]);
//            if (!DateTime.isNullOrUnknown(uc.lastLoginDate[1]))
//                builder.addDateTimeLt("lastLoginDate", "ulastLoginDate", uc.lastLoginDate[1]);
//        }
//        if (uc.branch != null) {
//            builder.addJoinClause("inner join ent.branch branch");
//            if (uc.branch.hasCriteria()) {
//                HQLBuilder hqb = uc.branch.getCriteria();
//                builder.addInnerBuilder("ent", "branch", hqb, true);
//            } else if (uc.branch.hasRecords())
//                builder.addClause("and branch in (:branch_)", "branch_", uc.branch.getRecords());
//        }
//    }

	
    public static long getDiffDayy(String date){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate today = LocalDate.now();
        LocalDate yesterday = LocalDate.parse(date, formatter);
        return Duration.between(yesterday.atStartOfDay(), today.atStartOfDay()).toDays();
    }

    public  class UserCriteria implements Serializable {
        public String firstName;
        public String lastName;
        public String username;
        public String prefix;
        public Gender gender;
        public String personnelCode;
        public String nationalCode;
        public String ip;
//        public DateTime[] lastLoginDate = new DateTime[2];
        public Boolean logged;
        public Boolean monitorExpirable;
        public List<UserStatus> status;
        public List<Role> roles;
        public Collection<User> creatorUser;
//        public SelectionPanelModel<Branch> branch;
//        public DateTime[] createdDateTime = new DateTime[2];

        @Override
        public String toString() {
            return ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE);
        }
    }

    public void makeNotification(String message){
        Notification notification = new Notification(message);
        notification.setThemeName(NotificationVariant.LUMO_CONTRAST.getVariantName());
        notification.setDuration(10000);
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.setOpened(true);
    }
}