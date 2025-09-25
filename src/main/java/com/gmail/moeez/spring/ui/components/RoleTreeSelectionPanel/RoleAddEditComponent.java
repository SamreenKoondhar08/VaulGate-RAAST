package com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserRoles;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.AccessService;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.MyBitSet;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import com.vaadin.flow.theme.lumo.Lumo;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RoleAddEditComponent extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(RoleAddEditComponent.class);
    private RoleRepositoryImplementation roleRepositoryImplementation;
    private RoleTreeSelectionPanel roleTreeSelectionPanel;
    private ConfigurableFilterDataProvider<Role,Void,String> dp;

    private Boolean hasId;

    private Role role;
    private String originalPermissions;
    private Binder<Role> binder = new Binder<>(Role.class);
    private TextField roleName = new TextField();
    private Button save;
    private Button cancel;
    private Dialog Dialog;
    ComboBox<EnumCaptions.ActiveInactiveEnum> statusComboBox = new ComboBox();


    public RoleAddEditComponent(RoleRepositoryImplementation roleRepositoryImplementation, Role role, Dialog Dialog) {
        try {
            this.roleRepositoryImplementation = roleRepositoryImplementation;
            this.role = role;
            this.originalPermissions = this.role.getPermissions();
            this.Dialog = Dialog;
//        this.roleTreeSelectionPanel = new RoleTreeSelectionPanel(getUsersAllowedPermissions());
            this.roleTreeSelectionPanel = new RoleTreeSelectionPanel(AccessService.getPermissionsBytes(this.role.getPermissions()));


            this.hasId = this.role.getId() != null ? true : false;

            initiateFormFields();
            initiateBinder();
            initiateForm();
        }catch(Exception e){
            Logger.error("Error in attaching view: \n" + ExceptionUtils.getStackTrace(e));
        }

    }

    private void initiateFormFields(){
        roleName.setRequired(true);
        roleName.setRequiredIndicatorVisible(true);
//        roleName.setEnabled(!hasId);
//        roleName.setReadOnly(hasId);

        this.statusComboBox.setDataProvider(DataProvider.ofCollection(EnumCaptions.ActiveInactiveEnum.listOfValues()));
        this.statusComboBox.setItemLabelGenerator(statusEnum -> getTranslation(statusEnum.getName()));
        this.statusComboBox.setClearButtonVisible(true);
        this.statusComboBox.setPlaceholder("Role.status");

    }

    private void initiateBinder(){
        this.binder.forField(roleName)
                .withValidator(roleName -> roleName != null ,"Kindly provide Role Name")
//                .withValidator(complaintID -> roleName.matches("\\d+"), "Kindly provide appropriate Role Name")
                .withValidator(roleName -> !roleNameExists(roleName), "Role Name Already Present")
                .bind(Role::getName, Role::setName);

//        this.binder.forField(this.roleTreeSelectionPanel)
//                .withValidator(roleName -> roleName != null ,"Kindly select roles")
//                .bind(getUsersAllowedPermissions(), );

        this.binder.forField(statusComboBox)
                .withValidator(statusComboBox -> statusComboBox != null && statusComboBox.getKey() != null && !statusComboBox.getKey().equals("")  ,"Kindly provide status ")
                .bind(entity -> EnumCaptions.ActiveInactiveEnum.valueOfKey(entity.getStatus())
                        ,(entity,statusComboBox) -> entity.setStatus(statusComboBox != null ? statusComboBox.getKey() : ""));


        this.binder.readBean(this.role);
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.S);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 3,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));

        this.addFormItem(roleName, getTranslation("Role.roleName"));
        this.addFormItem(statusComboBox,getTranslation("Role.status"));
        this.add(this.roleTreeSelectionPanel, 4);



        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");


        save.addClickListener(e -> {
            try {
                if (this.binder.isValid()) {
                    this.binder.writeBean(this.role);

                    if(this.roleTreeSelectionPanel.getSelectedAccessess().size()>0){
                        this.role.setPermissions(this.roleTreeSelectionPanel.getAllowedPermissions());
                        if(hasId || this.role.getId()!= null) {
                            updateObjectRole(this.role);
                        }else{
                            insertObjectRole(this.role);
                        }

                        Logger.info("Save/Update Successful with id: " + this.role.getId());
                        presentSuccessfulNotification();
                        this.Dialog.setOpened(false);



//                    this.detailsDrawer.hide();
//                    this.dp.refreshAll();
                    }
                    else{
                        presentUnsucessfulNotification("Role.error.roleSelect");
                    }
                }
                else {
                    BinderValidationStatus<Role> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText);
                }
//
            }catch(Exception ex){
                this.binder.readBean(this.role);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
            }
        });
        cancel.addClickListener(e -> {
//            this.roleTreeSelectionPanel.setRolesSelectionFromUserData(new MyBitSet(AccessService.getPermissionsBytes(this.originalPermissions)));
            this.binder.readBean(this.role);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.add(actions,3);
        UIUtils.setBackgroundColor("white", this);
    }

    private void updateObjectRole(Role role){
        this.roleRepositoryImplementation.save(role);
    }

    private void insertObjectRole(Role role){
//      role.setCreatedDateTime(DateTime.now());
        role.setCreatorUser((User)SpringVaadinSession.getCurrent().getAttribute("User"));
        role.setPermissions(this.roleTreeSelectionPanel.getAllowedPermissions());
//        role.setStatus("1");
        this.roleRepositoryImplementation.save(role);
    }


    private Boolean roleNameExists(String productID){
        if(!hasId && this.roleRepositoryImplementation.countDistinctByRoleName(productID) > 0){
            return true;
        }
        return false;
    }

    private byte[] getUsersAllowedPermissions(){
        User user = (User) SpringVaadinSession.getCurrent().getAttribute("User");
        user.setAllDeniedPermissions(AccessService.getPermissionsBytes(user.getDeniedPermissions()));
        byte[] allowed = AccessService.getPermissionsBytes(user.getPermissions());

        List<Role> roles = new ArrayList<>();
        for(UserRoles userRoles : user.getUserRoles()){
            roles.add(userRoles.getRoles());
        }

        for (Role role : roles) {
            allowed = AccessService.addPermissions(allowed, role.getPermissions());
        }

        return allowed;
    }


    private void presentSuccessfulNotification(){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_START);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification.setDuration(10000);
        notification.setText(getTranslation("main.SaveSuccessful"));
        notification.setOpened(true);
    }

    private void presentRefreshNotification(){
        Notification refreshNotification = new Notification();
        refreshNotification.setPosition(Notification.Position.BOTTOM_START);
        refreshNotification.setThemeName(NotificationVariant.LUMO_CONTRAST.getVariantName());
        refreshNotification.setDuration(10000);
        refreshNotification.setText(getTranslation("main.refreshNotification"));
        refreshNotification.setOpened(true);
    }

    private void presentUnsucessfulNotification(Exception message){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
        notification.setDuration(10000);
        notification.setText("Error: " + message.getCause());
        notification.setOpened(true);
    }

    private void presentUnsucessfulNotification(String message){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_END);
        notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
        notification.setDuration(10000);
        notification.setText("Error: " + getTranslation(message));
        notification.setOpened(true);
    }
}
