package com.gmail.moeez.spring.ui.components.ExpelUserComponent;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.SessionManagement.CustomSessionDestroyManagement;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.DataProvider;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class ExpelUserComponent extends Dialog {
    private MyLogger Logger = MyLogger.getLogger(ExpelUserComponent.class);
    private DataProvider dataProvider;
    private DetailsDrawer detailsDrawer;

    public static String CLASS_NAME = "logout";
    Button save ;
    Button cancel ;

    private UserRepositoryImplementation userRepositoryImplementation;

    public ExpelUserComponent(UserRepositoryImplementation userRepositoryImplementation, User user, DataProvider dataProvider, DetailsDrawer detailsDrawer) {
        try{
            Logger.info("Expel User started for user: " + user.getUsername());
            this.userRepositoryImplementation = userRepositoryImplementation;
            this.dataProvider = dataProvider;
            this.detailsDrawer = detailsDrawer;

            this.setCloseOnEsc(true);
            this.setCloseOnOutsideClick(true);
            this.setMinWidth("300px");


            VerticalLayout verticalLayout = new VerticalLayout();
            Label message = new Label("Expel");

            save = new Button(getTranslation("User.expelUserSession"), VaadinIcon.CHECK.create());
            save.addClickListener(e -> {
                expelSessions(user);
                this.close();
            });

            cancel = new Button(getTranslation("main.Cancel"), VaadinIcon.CLOSE.create());
            cancel.addClickListener(e -> {
                this.close();
            });

            save.addClassName("custom-primary-button");
            cancel.addClassName("custom-secondary-button");

            HorizontalLayout buttonsLayout = new HorizontalLayout();
            buttonsLayout.add(save, cancel);
            buttonsLayout.setSpacing(true);

            verticalLayout.add(message, buttonsLayout);
            verticalLayout.setHorizontalComponentAlignment(FlexComponent.Alignment.END, buttonsLayout);


//          Block for loading static values from properties file
            message.setText(getTranslation("User.expelMessage"));
            this.add(verticalLayout);

        }catch(Exception e){
//            e.printStackTrace();
            Logger.error("Error in making expel user \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    public void expelSessions(User user){
        try {
            this.userRepositoryImplementation.logoutUser(user);
            CustomSessionDestroyManagement.destroyAllSessionsOfUser(user);
            presentSuccessfulNotification();
            this.detailsDrawer.hide();
            this.dataProvider.refreshAll();
            Logger.info("Expel User successful for user: " + user.getUsername());
        }catch(Exception e){
            Logger.error("Error in expel user operations\n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private void presentSuccessfulNotification(){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_START);
        notification.setThemeName(NotificationVariant.LUMO_CONTRAST.getVariantName());
        notification.setDuration(10000);
        notification.setText(getTranslation("User.expelSuccessful"));
        notification.setOpened(true);
    }
}
