package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.Configuration.persistence.IEnum;

import javax.persistence.Embeddable;
import java.util.ArrayList;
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
	public static final UserAction SHARE = new UserAction((byte) 15); // Value 15 ko SHARE kiya, aur neechay UNSHARE ko 16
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
	// userActionList ko static block mein initialize karein taa ke baar baar add na ho
	public static final List<UserAction> userActionList = initializeUserActions();

	public UserAction() {
	}

	// List ko sirf aik baar initialize karne ke liye naya private method
	private static List<UserAction> initializeUserActions(){
		List<UserAction> actions = new ArrayList<>();
		actions.add(LOGIN);
		actions.add(LOGOUT);
		actions.add(VIEW_PAGE);
		actions.add(VIEW);
		actions.add(SEARCH);
		actions.add(EDIT);
		actions.add(UPDATE);
		actions.add(ADD);
		actions.add(CREATE);
		actions.add(DELETE);
		actions.add(TOOGLE);
		actions.add(CHG_PASS);
		actions.add(IMPORT);
		actions.add(EXPORT);
		actions.add(SHARE);
		actions.add(UNSHARE);
		actions.add(EXPEL_USER);
		actions.add(BACKOFFICE_CHG_PASS);
		actions.add(EXPIRED_CHG_PASS);
		actions.add(DOWNLOAD);
		actions.add(UPLOAD);
		actions.add(BACKOFFICE_UPDATE_PASS);
		actions.add(SEND);
		actions.add(CREATE_FORM);
		actions.add(EDIT_FORM);
		actions.add(DELETE_FORM);
		actions.add(ENABLE_DISABLE_FORM);
		actions.add(ENABLE_DISABLE);
		actions.add(PAGE_OPEN);
		actions.add(EXPAND_DETAILS);
		return actions;
	}



	public static List<UserAction> getUserActionsList(){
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
				return "TOOGLE";
			case 12:
				return "CHG_PASS";
			case 13:
				return "IMPORT";
			case 14:
				return "EXPORT";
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
			case 24: // Samreen Koondhar ke additions
				return "CREATE_FORM";
			case 25:
				return "EDIT_FORM";
			case 26:
				return "DELETE_FORM";
			case 27:
				return "ENABLE_DISABLE_FORM";
			case 28:
				return "ENABLE_DISABLE";
			case 29:
				return "PAGE_OPEN";
			case 30:
				return "EXPAND_DETAILS";
			default:
				return "-";
		}
	}
}