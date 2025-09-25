package com.gmail.moeez.spring.ui.components.logout;

import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.GeneralUserManagementImplementation;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.springframework.security.core.context.SecurityContextHolder;

public class LogoutComponent extends Dialog {
    Dialog dialog;
    public static String CLASS_NAME = "logout";
    Button save ;
    Button cancel ;

//    @Autowired
    private GeneralUserManagementImplementation generalUserManagementImplementation;

//    public LogoutComponent(GeneralUserManagementImplementation generalUserManagementImplementation) {
//        this.generalUserManagementImplementation = generalUserManagementImplementation;
//    }



    public LogoutComponent(GeneralUserManagementImplementation generalUserManagementImplementation) {
        this.generalUserManagementImplementation = generalUserManagementImplementation;

        dialog = new Dialog();
        dialog.setCloseOnEsc(true);
        dialog.setCloseOnOutsideClick(true);
        dialog.setMinWidth("300px");


        VerticalLayout verticalLayout = new VerticalLayout();
        Label message = new Label("logout");

        save = new Button(getTranslation("Logout.Logout"), VaadinIcon.CHECK.create());
        save.addClickListener(e -> {
            logOutSession();
            dialog.close();
        });

        cancel = new Button(getTranslation("main.Cancel"), VaadinIcon.CLOSE.create());
        cancel.addClickListener(e -> {
            dialog.close();
        });

        save.addClassName("custom-primary-button");
        cancel.addClassName("custom-secondary-button");

        HorizontalLayout buttonsLayout = new HorizontalLayout();
        buttonsLayout.add(save, cancel);
        buttonsLayout.setSpacing(true);

        verticalLayout.add(message, buttonsLayout);
        verticalLayout.setHorizontalComponentAlignment(FlexComponent.Alignment.END, buttonsLayout);


//        Block for loading static values from properties file
        try{
            message.setText(getTranslation("Logout.Message"));
        }catch(Exception e){
            e.printStackTrace();
        }

         dialog.add(verticalLayout);
         dialog.setOpened(true);
    }

    public void logOutSession(){
        secLog(UserAction.LOGOUT, (User)SpringVaadinSession.getCurrent().getAttribute("User"));
        SpringVaadinSession.getCurrent().getSession().invalidate();

//        Session Destroyed implemented, no need for below lines
//        this.generalUserManagementImplementation.logoutUser(((User) SpringVaadinSession.getCurrent().getAttribute("User")));
//        UI.getCurrent().getPage().executeJavaScript("window.location.href=''");
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

}
