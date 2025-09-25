package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;

/**
 * Created by HP on 9/18/2019.
 */
public class ExpiredUserException extends Exception {
    private String userStatus;

    public ExpiredUserException() {
        this.userStatus = "This user is Expired. Please Contact System Administrator";
    }

//    public ExpiredUserException(User user, UserRepositoryImplementation userRepositoryImplementation, UserPwdPolicyImplementation userPwdPolicyImplementation, ) {
//        this.userStatus = "This user is Expired. Please Contact System Administrator";
//        ForcefullyChangePasswordDialog forcefullyChangePasswordDialog = new ForcefullyChangePasswordDialog(user, userRepositoryImplementation, userPwdPolicyImplementation);
//        forcefullyChangePasswordDialog.setOpened(true);
//    }

    public String getUserStatus() {
        return userStatus;
    }
}
