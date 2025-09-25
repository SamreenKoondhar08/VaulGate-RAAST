package com.gmail.moeez.spring.ui.views.UserManagement.Users;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserRoles;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.ListItem;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.spring.SpringVaadinSession;

import java.util.List;

public class SelectedRolesContainer extends FlexBoxLayout {
    private List<UserRoles> newUserRoles;
    private Label ClickToDeleteLabel = new Label(getTranslation("User.roleSelectionMessage"));

    public SelectedRolesContainer(List<UserRoles> newUserRoles) {
        this.newUserRoles = newUserRoles;

        makeListItems();


        this.setFlexDirection(FlexDirection.COLUMN);
        this.setPadding(Vertical.RESPONSIVE_X, Horizontal.RESPONSIVE_X);
        this.setFlexWrap(FlexWrap.WRAP);
    }

    public void makeListItems(){
        this.add(this.ClickToDeleteLabel);

        for(UserRoles userRole : this.newUserRoles){
//            ListItem listItem = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION), userRole.getRoles().getName() != null ? userRole.getRoles().getName() : "Role");
            ListItem listItem = new ListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION), userRole.getRoles() != null ? userRole.getRoles().getName() : "Role");
            listItem.addClickListener(event -> {
                this.remove(listItem);
                this.newUserRoles.remove(userRole);
            });
            listItem.setPadding(Vertical.S, Horizontal.S);
            listItem.setDividerVisible(true);
            listItem.setBorderRadius(BorderRadius.M);
            listItem.setHeight("40px");
            this.add(listItem);
        }
    }

    public void updateUserRoles(Role role, User user){
        UserRoles newUserRoles = new UserRoles();
        newUserRoles.setRoles(role);
        newUserRoles.setCreatorUser((User) SpringVaadinSession.getCurrent().getAttribute("User"));
        newUserRoles.setUser(user);

        addNonDuplicateRole(newUserRoles);
        this.removeAll();
        makeListItems();
    }

    private void addNonDuplicateRole(UserRoles newUserRoles){
        int newRoleChecker = 0;
        for(UserRoles userRoles : this.newUserRoles){
            if(userRoles.getRoles() != null && userRoles.getRoles().equals(newUserRoles.getRoles())){
                newRoleChecker++;
            }
        }

        if(newRoleChecker == 0){
            this.newUserRoles.add(newUserRoles);
        }
    }

    public void setNewUserRoles(List<UserRoles> newUserRoles) {
        this.newUserRoles = newUserRoles;
    }

    public List<UserRoles> getNewUserRoles(){
        return this.newUserRoles;
    }
}
