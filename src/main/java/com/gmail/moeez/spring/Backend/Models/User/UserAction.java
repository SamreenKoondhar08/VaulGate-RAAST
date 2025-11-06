package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

import javax.persistence.Embeddable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;

@Embeddable
public class UserAction implements IEnum {
	public static final UserAction LOGIN = new UserAction((byte) 1);
	public static final UserAction LOGOUT = new UserAction((byte) 2);
	public static final UserAction VIEW_PAGE = new UserAction((byte) 3);
	public static final UserAction VIEW = new UserAction((byte) 4);
	public static final UserAction SEARCH = new UserAction((byte) 5);
	public static final UserAction EDIT = new UserAction((byte) 6);
	public static final UserAction UPDATE = new UserAction((byte) 7);
	public static final UserAction ADD = new UserAction((byte) 8);
	public static final UserAction CREATE = new UserAction((byte) 9);
	public static final UserAction DELETE = new UserAction((byte) 10);
	public static final UserAction TOOGLE = new UserAction((byte) 11);
	public static final UserAction CHG_PASS = new UserAction((byte) 12);
	public static final UserAction IMPORT = new UserAction((byte) 13);
	public static final UserAction EXPORT = new UserAction((byte) 14);
	public static final UserAction SHARE = new UserAction((byte) 15);
	public static final UserAction UNSHARE = new UserAction((byte) 16);
	public static final UserAction EXPEL_USER = new UserAction((byte) 17);
	public static final UserAction BACKOFFICE_CHG_PASS = new UserAction((byte) 18);
	public static final UserAction EXPIRED_CHG_PASS = new UserAction((byte) 19);
	public static final UserAction DOWNLOAD = new UserAction((byte) 20);
	public static final UserAction UPLOAD = new UserAction((byte) 21);
	public static final UserAction BACKOFFICE_UPDATE_PASS = new UserAction((byte) 22);
	public static final UserAction SEND = new UserAction((byte) 23);

	/// ///// Added by Samreen Koondhar on 10/10/2025
	public static final UserAction CREATE_FORM = new UserAction((byte) 24);
	public static final UserAction EDIT_FORM = new UserAction((byte) 25);
	public static final UserAction DELETE_FORM = new UserAction((byte) 26);
	public static final UserAction ENABLE_DISABLE_FORM = new UserAction((byte) 27);
	public static final UserAction ENABLE_DISABLE = new UserAction((byte) 28);
	public static final UserAction PAGE_OPEN = new UserAction((byte) 29);
	public static final UserAction EXPAND_DETAILS = new UserAction((byte) 30);

	private byte action;
    public static List<UserAction> userActionList = new ArrayList<>();

    public UserAction() {
    }

	public static List<UserAction> getUserActionsList(){
		userActionList.add(0, LOGIN);
		userActionList.add(1, LOGOUT);
		userActionList.add(2, VIEW_PAGE);
		userActionList.add(3, VIEW);
		userActionList.add(4, SEARCH);
		userActionList.add(5, EDIT);
		userActionList.add(6, UPDATE);
		userActionList.add(7, ADD);
		userActionList.add(8, CREATE);
		userActionList.add(9, DELETE);
		userActionList.add(10, TOOGLE);
		userActionList.add(11, CHG_PASS);
		userActionList.add(12, IMPORT);
		userActionList.add(13, EXPORT);
		userActionList.add(14, SHARE);
		userActionList.add(15, UNSHARE);
		userActionList.add(16, EXPEL_USER);
		userActionList.add(17, BACKOFFICE_CHG_PASS);
		userActionList.add(18, EXPIRED_CHG_PASS);
		userActionList.add(19, DOWNLOAD);
		userActionList.add(20, UPLOAD);
		userActionList.add(21, BACKOFFICE_UPDATE_PASS);
		userActionList.add(22, SEND);
/// ///// Added by Samreen Koondhar on 10/10/2025
		userActionList.add(23, CREATE_FORM);
		userActionList.add(24, EDIT_FORM);
		userActionList.add(25, DELETE_FORM);
		userActionList.add(26, ENABLE_DISABLE_FORM);
		userActionList.add(27, ENABLE_DISABLE);
		userActionList.add(28, PAGE_OPEN);
		userActionList.add(29, EXPAND_DETAILS);

        return userActionList;
    }


    public UserAction(byte action) {
        this.action = action;
    }

    public byte getAction() {
        return action;
    }

    @Override
    public int hashCode() {
        return action;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (!(obj instanceof UserAction))
            return false;
        UserAction other = (UserAction) obj;
        if (action != other.action)
            return false;
        return true;
    }

    @Override
    public String toString() {
        switch (action) {
            case 1:
                return "LOGIN";
            case 2:
                return "LOGOUT";
            case 3:
                return "VIEW_PAGE";
            case 4:
                return "VIEW";
            case 5:
                return "SEARCH";
            case 6:
                return "EDIT";
            case 7:
                return "UPDATE";
            case 8:
                return "ADD";
            case 9:
                return "CREATE";
            case 10:
                return "DELETE";

            case 11:
                return "CHG_PASS";
            case 12:
                return "IMPORT";
            case 13:
                return "EXPORT";
            case 14:
                return "SHARE";

			case 15:
				return "SHARE";
			case 16:
				return "UNSHARE";
			case 17:
				return "EXPEL_USER";
			case 18:
				return "BACKOFFICE_CHG_PASS";
			case 19:
				return "EXPIRED_CHG_PASS";
			case 20:
				return "DOWNLOAD";
			case 21:
				return "UPLOAD";
			case 22:
				return "BACKOFFICE_UPDATE_PASS";
			case 23:
				return "SEND";
			default:
				return "-";
		}
	}
}
