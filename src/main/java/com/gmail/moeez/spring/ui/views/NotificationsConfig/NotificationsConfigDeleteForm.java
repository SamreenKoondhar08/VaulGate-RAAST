package com.gmail.moeez.spring.ui.views.NotificationsConfig;

import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.ChannelUIImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications.NotificationsConfigImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.RequestHandler;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class NotificationsConfigDeleteForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(NotificationsConfigDeleteForm.class);

    private NotificationsConfig entity;
    private NotificationsConfigImplementation notificationsConfigImplementation;
    ConfigurableFilterDataProvider<NotificationsConfig,Void,NotificationsConfigFilter> dp;

    private DetailsDrawer detailsDrawer;
    private Boolean hasId;

    //Form Elements

    private Button save;

    public NotificationsConfigDeleteForm(NotificationsConfigImplementation notificationsConfigImplementation,NotificationsConfig entity,
            ConfigurableFilterDataProvider<NotificationsConfig,Void,NotificationsConfigFilter> dp
            , DetailsDrawer detailsDrawer) {
        this.entity = entity;
        this.hasId = this.entity.getId() != null ? true : false;
        this.detailsDrawer = detailsDrawer;
        this.notificationsConfigImplementation = notificationsConfigImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateForm();

    }

    private void initiateFormFields(){
    }


    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 2,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 3,
                        ResponsiveStep.LabelsPosition.TOP));

        this.addFormItem(UIUtils.createH6Label("Are you sure you want to delete this record?"), "");

        save = UIUtils.createPrimaryButton(getTranslation("main.Delete"));
        save.addClassName("custom-primary-button");

        save.addClickListener(e -> {
            try {
                if(hasId){
                    this.notificationsConfigImplementation.delete(this.entity);
                    presentSuccessfulNotification();
                    this.dp.refreshAll();
                    this.detailsDrawer.hide();
                }

            }catch(Exception ex){
                this.Logger.error("Error : \n" + ExceptionUtils.getStackTrace(ex));
                presentUnsucessfulNotification(ex);
            }
        });
        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save);
//        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.addFormItem(actions,"");
    }

    public DetailsDrawer getDetailsDrawer() {
        return detailsDrawer;
    }

    public void setDetailsDrawer(DetailsDrawer detailsDrawer) {
        this.detailsDrawer = detailsDrawer;
    }

    private void presentCustomNotification(String message){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        notification.setDuration(10000);
        notification.setText(message);
        notification.setOpened(true);
    }

    private void presentSuccessfulNotification(){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_START);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification.setDuration(10000);
        notification.setText(getTranslation("main.SaveSuccessful"));
        notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        notification.setDuration(10000);
        notification.setText("Error: " + message.getCause().getMessage());
        notification.setOpened(true);
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
}
