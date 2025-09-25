package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.MyBitSet;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AccessModel implements Serializable {
	private Access access;
	private AccessModel parent;
	private List<AccessModel> children;
	private boolean selected = false;
	private boolean fromRoleHasBeenSet = false;
	private MyBitSet fromRole;

	public AccessModel(Access access, AccessModel parent, MyBitSet allowed, MyBitSet denied, MyBitSet fromRole) {
		this.access = access;
		this.parent = parent;
		this.fromRole = fromRole;

		fromRoleHasBeenSet = (parent != null && parent.isInheritedFromRole()) || (fromRole != null && fromRole.isSet(access.getBitNo()));
		if (parent != null)
			parent.addChild(this);

		if (allowed != null)
			selected = allowed.isSet(access.getBitNo()) || (access.getParent() != null && allowed.isSet(access.getParent().getBitNo()));

		if (denied != null)
			selected = selected || (isInheritedFromRole() && denied.isSet(access.getBitNo()));
	}

	public Access getAccess() {
		return access;
	}

	public void setAccess(Access access) {
		this.access = access;
	}

	public AccessModel getParent() {
		return parent;
	}

	public void setParent(AccessModel parent) {
		this.parent = parent;
	}

	public List<AccessModel> getChildren() {
		return children;
	}

	public void addChild(AccessModel access) {
		if (children == null)
			children = new ArrayList<AccessModel>();
		children.add(access);
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	public boolean hasChildren() {
		return children != null && children.size() > 0;
	}

	public boolean isInheritedFromRole() {
		return (parent != null && parent.isInheritedFromRole()) || (fromRole != null && fromRole.isSet(access.getBitNo()));
	}

	public boolean isDenied() {
		boolean res = selected && isInheritedFromRole();
		if (parent != null)
			res &= !parent.isAllowed();
		return res;
	}

	public boolean isAllowed() {
		return selected && !isInheritedFromRole();
	}

	public void update() {
		if (selected) {
			if ((!fromRoleHasBeenSet && isInheritedFromRole()) || (fromRoleHasBeenSet && !isInheritedFromRole())) {
				selected = false;
				fromRoleHasBeenSet = !fromRoleHasBeenSet;
			}
		}

		selected |= isParentSelected();
	}

	public boolean isParentSelected() {
		return parent != null && parent.isSelected();
	}
}
