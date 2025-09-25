package com.gmail.moeez.spring.Backend.Models.User;

//import ir.fanap.nanoswitch.calendar.DateTime;
//import ir.fanap.nanoswitch.calendar.DayDate;
//import ir.fanap.nanoswitch.contact.Contact;
//import ir.fanap.nanoswitch.entity.impl.Branch;
//import ir.fanap.nanoswitch.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@DynamicUpdate
@Table(name = "u_user")
public class User  {        //implements IEntity<Integer>

    @Id
    @GeneratedValue(generator = "U_USER_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "U_USER_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "U_USER_SEQ")
            })
    private Integer id;

    //Moeez Edited, Dated 16th Jan 2020, For multiple applications accessing same Database User Handling
    @Column(name = "LOGIN_APP")
    private String loggedInOnApplication;

    private String password;

    @Column(name = "PASSWORDSALT")
    private String passwordSalt;

    @Column(name = "FIRSTNAME")
    private String firstName;

    @Column(name = "LASTNAME")
    private String lastName;

    @Column(name = "national_code")
    private String nationalCode;

    @Column(unique = true)
    private String username;

    @Column(name = "BIRTHPLACE")
    private String birthPlace;

    @Column(name = "father_name")
    private String fatherName;

    private String prefix;

//    @Embedded
//    @AttributeOverrides({
//            @AttributeOverride(name = "gender", column = @Column(name = "u_gender"))})
//    private Gender gender;

    @Column(name = "gender")
    private String gender;
//
//    @Embedded
//    @AttributeOverrides({
//            @AttributeOverride(name = "status", column = @Column(name = "status"))})
//    private UserStatus status = UserStatus.ENABLED;

    @Column(name = "status")
    private String status;

//    @Embedded
//    private Contact Contact;

    @Column(name = "personnel_code")
    private String personnelCode;

//    @ManyToMany(fetch = FetchType.LAZY, targetEntity = Role.class)
//    @JoinTable(name = "u_user_roles")
////    @ForeignKey(name = "user_roles_fk", inverseName = "user_roleusr_fk")
//    private Set<Role> roles;

//    @ManyToMany(fetch = FetchType.EAGER, targetEntity = Role.class)
//    @JoinTable(name = "u_user_roles")
//    @ForeignKey(name = "user_roles_fk", inverseName = "user_roleusr_fk")
//    private Set<Role> roles;

    @OneToMany(fetch = FetchType.EAGER, cascade=CascadeType.ALL)    //, orphanRemoval = true
    @JoinColumn(name = "U_USER_ID", referencedColumnName = "ID")    //, insertable = true
    private List<UserRoles> userRoles;
//    private Set<UserRoles> userRoles;

    @Transient
    private List<UserRoles> newUserRoles;

    private String permissions;

    @Column(name = "DENIEDPERMISSIONS")
    private String deniedPermissions;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "creator_user")
//    @ForeignKey(name = "user_user_fk")
    protected User creatorUser;

//    @ManyToMany(fetch = FetchType.EAGER, targetEntity = Branch.class)
//    @JoinTable(name = "u_user_branches")
//    @ForeignKey(name = "user_branches_fk", inverseName = "user_branchusr_fk")
//    private Set<Branch> branch;
//
//    @AttributeOverrides({
//            @AttributeOverride(name = "dayDate.date", column = @Column(name = "created_date")),
//            @AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "created_time"))})
//    protected DateTime createdDateTime = DateTime.UNKNOWN;

    @Column(name = "LASTIP")
    private String lastIp;

    @Transient
    private String previousIp;

    private Boolean logged = false;

    @Column(name = "mnr_exp")
    private Boolean monitorExpirable = false;

    @Column(name = "pwd_exp_dur")
    private String expiryDays;

    @Column(name = "no_of_tries")
    private Byte noOfWrongTries;

//    @AttributeOverrides({
//            @AttributeOverride(name = "dayDate.date", column = @Column(name = "last_login_date")),
//            @AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "last_login_time"))})
//    private DateTime lastLoginDate = DateTime.UNKNOWN;
//
//    @AttributeOverrides({
//            @AttributeOverride(name = "dayDate.date", column = @Column(name = "last_enabled_date")),
//            @AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "last_enabled_time"))})
//    private DateTime lastEnabledDate = DateTime.UNKNOWN;
//
//    @AttributeOverride(name = "date", column = @Column(name = "last_chg_pass_date"))
//    private DayDate lastChgPassDate = DayDate.UNKNOWN;

    @Column(name = "CREATED_DATETIME", columnDefinition = "TIMESTAMP")
    private LocalDateTime createdDateTime;

    @Column(name = "LAST_LOGIN_DATETIME", columnDefinition = "TIMESTAMP")
    private LocalDateTime lastLoginDateTime;

    @Column(name = "LAST_ENABLED_DATETIME", columnDefinition = "TIMESTAMP")
    private LocalDateTime lastEnabledDateTime;

    @Column(name = "LASTPASS_CHANGE_DT", columnDefinition = "TIMESTAMP")
    private LocalDateTime lastChgPassDateTime;
//
//    @Transient
//    private DateTime previousLoginDate;

    @Transient
    private byte[] allAllowedPermissions;

    @Transient
    private byte[] allDeniedPermissions;

    @Transient
    private String retypePassword;

    @Transient
    private String oldPassword;

    @Transient
    private List<Role> roleList;

    @Transient
    private Role role;

    @Column(name = "IS_MASKING_APPLICABLE")
    private Boolean isMaskingApplicable;

    public User() {
    }

    public User(String username) {
        this.username = username;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordSalt() {
        return passwordSalt;
    }

    public void setPasswordSalt(String passwordSalt) {
        this.passwordSalt = passwordSalt;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return (getPrefix() != null ? getPrefix() + " " : "")
                + (getFirstName() != null ? getFirstName() : "") + " "
                + (getLastName() != null ? getLastName() : "");
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }
//
//    public Contact getContact() {
//        return Contact;
//    }
//
//    public void setContact(Contact Contact) {
//        this.Contact = Contact;
//    }

    public String getPersonnelCode() {
        return personnelCode;
    }

    public void setPersonnelCode(String personnelCode) {
        this.personnelCode = personnelCode;
    }

//    public Set<Role> getRoles() {
//        if (roles == null)
//            roles = new HashSet<Role>();
//        return roles;
//    }
//
//    public void addRole(Role role) {
//        if (this.roles == null) {
//            roles = new HashSet<Role>(3);
//        }
//        this.roles.add(role);
//    }
//
//    public void addRoles(Collection<Role> roles) {
//        if (this.roles == null) {
//            this.roles = new HashSet<Role>(3);
//        }
//        if (roles != null)
//            this.roles.addAll(roles);
//    }
//
////    public void addBranches(Collection<Branch> branches) {
////        if (this.branch == null) {
////            this.branch = new HashSet<Branch>(3);
////        }
////        this.branch.clear();
////        if (branches != null)
////            this.branch.addAll(branches);
////    }
//
//    public void clearRoles() {
//        if (this.roles == null) {
//            return;
//        }
//        roles.clear();
//    }
//
//    public void removeRole(Role role) {
//        if (roles != null) {
//            roles.remove(role);
//        }
//    }

    public String getPermissions() {
        return permissions;
    }

    public void setPermissions(String permissions) {
        this.permissions = permissions;
    }

    public String getDeniedPermissions() {
        return deniedPermissions;
    }

    public void setDeniedPermissions(String deniedPermissions) {
        this.deniedPermissions = deniedPermissions;
    }

//    public boolean hasRole(Role role) {
//        return roles != null && roles.contains(role);
//    }

    public User getCreatorUser() {
        return creatorUser;
    }

    public void setCreatorUser(User creatorUser) {
        this.creatorUser = creatorUser;
    }

//    public DateTime getCreatedDateTime() {
//        return createdDateTime;
//    }
//
//    public void setCreatedDateTime(DateTime createdDateTime) {
//        this.createdDateTime = createdDateTime;
//    }
//
//    public DateTime getLastEnabledDate() {
//        return lastEnabledDate;
//    }
//
//    public void setLastEnabledDate(DateTime lastEnabledDate) {
//        this.lastEnabledDate = lastEnabledDate;
//    }

    public String getLastIp() {
        return lastIp;
    }

    public void setLastIp(String lastIp) {
        this.lastIp = lastIp;
    }

    public String getPreviousIp() {
        return previousIp;
    }

    public void setPreviousIp(String previousIp) {
        this.previousIp = previousIp;
    }

    public String getNationalCode() {
        return nationalCode;
    }

    public void setNationalCode(String nationalCode) {
        this.nationalCode = nationalCode;
    }

    public Boolean getLogged() {
        return logged;
    }

    public void setLogged(Boolean logged) {
        this.logged = logged;
    }

    public Byte getNoOfWrongTries() {
        return noOfWrongTries;
    }

    public void setNoOfWrongTries(Byte noOfWrongTries) {
        this.noOfWrongTries = noOfWrongTries;
    }

//    public DateTime getLastLoginDate() {
//        return lastLoginDate;
//    }
//
//    public void setLastLoginDate(DateTime lastLoginDate) {
//        this.lastLoginDate = lastLoginDate;
//    }
//
//    public DateTime getPreviousLoginDate() {
//        return previousLoginDate;
//    }
//
//    public void setPreviousLoginDate(DateTime previousLoginDate) {
//        this.previousLoginDate = previousLoginDate;
//    }

    public byte[] getAllAllowedPermissions() {
        return allAllowedPermissions;
    }

    public void setAllAllowedPermissions(byte[] allAllowedPermissions) {
        this.allAllowedPermissions = allAllowedPermissions;
    }

    public byte[] getAllDeniedPermissions() {
        return allDeniedPermissions;
    }

    public void setAllDeniedPermissions(byte[] allDeniedPermissions) {
        this.allDeniedPermissions = allDeniedPermissions;
    }

    public Boolean getMonitorExpirable() {
        return monitorExpirable;
    }

    public void setMonitorExpirable(Boolean monitorExpirable) {
        this.monitorExpirable = monitorExpirable;
    }

    public String getExpiryDays() {
        return expiryDays;
    }

    public void setExpiryDays(String expiryDays) {
        this.expiryDays = expiryDays;
    }

//    public DayDate getLastChgPassDate() {
//        return lastChgPassDate;
//    }
//
//    public void setLastChgPassDate(DayDate lastChgPassDate) {
//        this.lastChgPassDate = lastChgPassDate;
//    }
//
//    public Set<Branch> getBranch() {
//        return branch;
//    }
//
//    public void setBranch(Set<Branch> branch) {
//        this.branch = branch;
//    }


    public String getLoggedInOnApplication() {
        return loggedInOnApplication;
    }

    public void setLoggedInOnApplication(String loggedInOnApplication) {
        this.loggedInOnApplication = loggedInOnApplication;
    }

    public Boolean getMaskingApplicable() {
        return isMaskingApplicable;
    }

    public void setMaskingApplicable(Boolean maskingApplicable) {
        isMaskingApplicable = maskingApplicable;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof User)) {
            return false;
        }

        User user = (User) o;

        if (!id.equals(user.id)) {
            return false;
        }
        if (username != null ? !username.equals(user.username) : user.username != null) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        int result;
        result = id;
        result = 31 * result + (username != null ? username.hashCode() : 0);
        return result;
    }

    public List<UserRoles> getUserRoles() {
        return userRoles;
    }

    public void setUserRoles(List<UserRoles> userRoles) {
        this.userRoles = userRoles;
    }


//    public Set<UserRoles> getNewUserRoles() {
//        return userRoles;
//    }

//    public void setUserRoles(Set<UserRoles> userRoles) {
//        this.userRoles = userRoles;
//    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public LocalDateTime getLastLoginDateTime() {
        return lastLoginDateTime;
    }

    public void setLastLoginDateTime(LocalDateTime lastLoginDateTime) {
        this.lastLoginDateTime = lastLoginDateTime;
    }

    public LocalDateTime getLastEnabledDateTime() {
        return lastEnabledDateTime;
    }

    public void setLastEnabledDateTime(LocalDateTime lastEnabledDateTime) {
        this.lastEnabledDateTime = lastEnabledDateTime;
    }

    public LocalDateTime getLastChgPassDateTime() {
        return lastChgPassDateTime;
    }

    public void setLastChgPassDateTime(LocalDateTime lastChgPassDateTime) {
        this.lastChgPassDateTime = lastChgPassDateTime;
    }

    public String getRetypePassword() {
        return retypePassword;
    }

    public void setRetypePassword(String retypePassword) {
        this.retypePassword = retypePassword;
    }

    public List<Role> getRoleList() {
        return roleList;
    }

    public void setRoleList(List<Role> roleList) {
        this.roleList = roleList;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public List<UserRoles> getNewUserRoles() {
        return newUserRoles;
    }

    public void setNewUserRoles(List<UserRoles> newUserRoles) {
        this.newUserRoles = newUserRoles;
    }

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + ", " + username;
    }
}
