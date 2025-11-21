package com.gmail.moeez.spring.ui.views.UserManagement.Users;


import com.gmail.moeez.spring.Backend.GeneralDataProviders.ChannelUIDataProvider;
import com.gmail.moeez.spring.Backend.GeneralDataProviders.RoleDataProvider;
import com.gmail.moeez.spring.Backend.Models.User.*;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserPwdPolicyImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.microsoft.schemas.vml.STExt;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.KeyNotifier;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.*;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

//import org.vaadin.klaudeta.PaginatedGrid;

@Route(value="userform", layout = MainLayout.class)
public class UserAddEditForm extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier, AfterNavigationListener {
    protected MyLogger Logger = MyLogger.getLogger(UserAddEditForm.class);

    private Boolean hasId;
    private User user;
    private Class previousPageClass;
    private Binder<User> binder = new Binder<>(User.class);

    //Form Elements
    private TextField username = new TextField();
    private PasswordField password = new PasswordField();
    private PasswordField retypePassword = new PasswordField();
    private TextField firstName = new TextField();
    private TextField lastName = new TextField();
    private TextField title = new TextField();
    private TextField personalCode = new TextField();
    private TextField fatherName = new TextField();
    private TextField birthPlace = new TextField();
    private TextField nationalCode = new TextField();
    private ComboBox<EnumCaptions.Gender> gender = new ComboBox();
    private ComboBox<EnumCaptions.UIUserStatusEnum> status = new ComboBox();
    private ComboBox<EnumCaptions.YesNoBooleanEnum> isExpirable = new ComboBox();
    private TextField daysOfExpiry = new TextField();
    private ComboBox<Role> roleComboBox = new ComboBox();
    private SelectedRolesContainer selectedRolesContainer;


    private FormLayout formLayout = new FormLayout();
    private Button save;
    private Button cancel;

    @Autowired
    private UserRepositoryImplementation userRepositoryImplementation;

    @Autowired
    private UserPwdPolicyImplementation userPwdPolicyImplementation;

    @Autowired
    private RoleRepositoryImplementation roleRepositoryImplementation;

    private List<UserPwdPolicy> policies ;


    ////////////////////////////////////////////////////////////

    public UserAddEditForm(UserRepositoryImplementation userRepositoryImplementation) {
        this.userRepositoryImplementation = userRepositoryImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_CREATE) || UserSessionUtility.checkUserHasPermission(Access.VDN_USER_EDIT))){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }
    }

    @Override
    public void afterNavigation(AfterNavigationEvent afterNavigationEvent) {
        SpringVaadinSession.getCurrent().setAttribute("UserVariable", null);
        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        try {
            this.previousPageClass = (Class)SpringVaadinSession.getCurrent().getAttribute("PreviousPage");

            this.user = (User)SpringVaadinSession.getCurrent().getAttribute("UserVariable");
            this.user.setNewUserRoles(
                    this.user.getUserRoles() != null && this.user.getUserRoles().size() > 0
                            ? new ArrayList<>(this.user.getUserRoles())
                            : new ArrayList<>()
            );

            this.policies = this.userPwdPolicyImplementation.findByType("2");
            this.selectedRolesContainer = new SelectedRolesContainer(this.user.getNewUserRoles());

            this.hasId = this.user.getId() != null ? true : false;

            super.onAttach(attachEvent);
            initAppBar();
            createMainInstructions();

        }catch(Exception e){
            Logger.error("Error in attaching view(UserAddEditForm.java): \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private AppBar initAppBar() {
        AppBar appBar = MainLayout.get().getAppBar();
        appBar.setNaviMode(AppBar.NaviMode.CONTEXTUAL);
        appBar.getContextIcon().addClickListener(e -> UI.getCurrent().navigate(this.previousPageClass));
        appBar.getContextIcon().addClassName("header_navigate");
        appBar.setTitle(this.hasId ? getTranslation("User.editUser") : getTranslation("User.addUser"));
        return appBar;
    }

    private void createMainInstructions(){
        setViewContent(createContent());
    }

    private Component createContent(){
        initiateFormFields();
        initiateBinder();
        initiateForm();
        return this.formLayout;
    }

    private void initiateFormFields(){
        username.setRequired(true);
        username.setRequiredIndicatorVisible(true);
        username.setEnabled(!hasId);
        username.setReadOnly(hasId);


        password.setRevealButtonVisible(true);
        password.setRequired(true);
        password.setPreventInvalidInput(true);
        password.setRequiredIndicatorVisible(true);
        password.setVisible(!hasId);

        // FIX: Add helper text to show password requirements
//        password.setHelperText(getTranslation("User.password.requirements"));


        retypePassword.setRevealButtonVisible(true);
        retypePassword.setRequired(true);
        retypePassword.setPreventInvalidInput(true);
        retypePassword.setRequiredIndicatorVisible(true);
        retypePassword.setVisible(!hasId);

        gender.setItems(EnumCaptions.Gender.listOfValues());
        gender.setItemLabelGenerator(item -> getTranslation(item.getName()));
        gender.setClearButtonVisible(true);

        status.setItems(EnumCaptions.UIUserStatusEnum.listOfValues());
        status.setItemLabelGenerator(item -> getTranslation(item.getName()));
        status.setClearButtonVisible(true);
        status.setVisible(hasId);


        isExpirable.setItems(EnumCaptions.YesNoBooleanEnum.listOfValues());
        isExpirable.setItemLabelGenerator(item -> getTranslation(item.getName()));
        isExpirable.setClearButtonVisible(true);
        isExpirable.addValueChangeListener(event -> {
            if(isExpirable.getValue().equals(EnumCaptions.YesNoBooleanEnum.YES.getKey())){
                daysOfExpiry.setEnabled(true);
            }
            else if(isExpirable.getValue().equals(EnumCaptions.YesNoBooleanEnum.NO.getKey())){
                daysOfExpiry.setEnabled(false);
            }
        });


        roleComboBox.setDataProvider(getRoleList());
        roleComboBox.setItemLabelGenerator(item -> item.getName() != null ? item.getName() : "NA");
        roleComboBox.setPageSize(10);
        roleComboBox.setClearButtonVisible(true);
        roleComboBox.setRequired(true);
        roleComboBox.setWidth("280px");
        roleComboBox.addValueChangeListener(event -> {
            this.selectedRolesContainer.updateUserRoles(event.getValue(), this.user);
        });
    }

    private void initiateBinder(){
        this.binder.forField(username)
                .withValidator(roleName -> roleName != null , getTranslation("User.error.usernameRequired"))
                .withValidator(roleName -> !userNameExists(roleName), getTranslation("User.error.usernameExists"))
                .bind(User::getUsername, User::setUsername);

        this.binder.forField(password)
                .withValidator(password -> !this.hasId && password != null ? !validatePassword(password, this.username.getValue()) : true, getTranslation("User.error.incorrectPassword"))
                .bind(User::getPassword, User::setPassword);

        this.binder.forField(retypePassword)
                .withValidator(retypePassword -> !this.hasId && retypePassword != null ? retypePassword.equals(this.password.getValue()) : true, getTranslation("User.error.passwordMismatch"))
                .bind(User::getRetypePassword, User::setRetypePassword);

        this.binder.forField(firstName)
                .withValidator(firstName -> firstName != null ,getTranslation("User.error.firstNameRequired"))
                .bind(User::getFirstName, User::setFirstName);

        this.binder.forField(lastName)
                .bind(User::getLastName, User::setLastName);

        this.binder.forField(title)
                .bind(User::getPrefix, User::setPrefix);

        this.binder.forField(personalCode)
                .bind(User::getPersonnelCode, User::setPersonnelCode);

        this.binder.forField(fatherName)
                .bind(User::getFatherName, User::setFatherName);

        this.binder.forField(birthPlace)
                .bind(User::getBirthPlace, User::setBirthPlace);

        this.binder.forField(nationalCode)
                .bind(User::getNationalCode, User::setNationalCode);

        this.binder.forField(gender)
                .bind(user1  -> EnumCaptions.Gender.valueOfKey(user1.getGender())
                        , (user1, gender) -> user1.setGender(gender != null ? gender.getKey() : "")
                );

        this.binder.forField(status)
                .bind(user1  -> EnumCaptions.UIUserStatusEnum.valueOfKey(user1.getStatus())
                        , (user1, status) -> user1.setStatus(hasId && status != null ? status.getKey() : EnumCaptions.UIUserStatusEnum.ENABLED.getKey())
                );

        this.binder.forField(isExpirable)
                .bind(user1  -> EnumCaptions.YesNoBooleanEnum.valueOfKey(user1.getMonitorExpirable())
                        , (user1, isExpirable) -> user1.setMonitorExpirable(isExpirable != null ? isExpirable.getKey() : null)
                );

        this.binder.forField(daysOfExpiry)
                .withValidator(daysOfExpiry ->  validateDaysOfExpiry() , getTranslation("User.error.expiryDays"))
                .withValidator(daysOfExpiry ->  daysOfExpiry.matches("^[0-9]*$") , getTranslation("User.error.expiryDays"))
                .bind(User::getExpiryDays, User::setExpiryDays);

        this.binder.forField(roleComboBox)
                .withValidator(roleComboBox -> this.user.getUserRoles() != null && this.user.getUserRoles().size() == 0 ? roleComboBox != null : true , getTranslation("User.error.roleSelection"))
                .bind(User::getRole, User::setRole);

        this.binder.readBean(this.user);
    }

    private void initiateForm(){
        this.formLayout.addClassNames(LumoStyles.Padding.Bottom.L,
                LumoStyles.Padding.Horizontal.L, LumoStyles.Padding.Top.S);
        this.formLayout.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("600px", 3,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP),
                new FormLayout.ResponsiveStep("1024px", 3,
                        FormLayout.ResponsiveStep.LabelsPosition.TOP));

        this.formLayout.addFormItem(username, getTranslation("User.username"));
        if(!hasId){
            this.formLayout.addFormItem(password, getTranslation("User.password"));
            this.formLayout.addFormItem(retypePassword, getTranslation("User.password.retype"));
            this.user.setStatus(EnumCaptions.UIUserStatusEnum.ENABLED.getKey());
        }

        if(hasId){
            this.formLayout.addFormItem(status, getTranslation("User.status"));
        }

        this.formLayout.addFormItem(firstName, getTranslation("User.firstName"));
        this.formLayout.addFormItem(lastName, getTranslation("User.lastName"));
        this.formLayout.addFormItem(title, getTranslation("User.prefix"));
        this.formLayout.addFormItem(personalCode, getTranslation("User.personnelCode"));
        this.formLayout.addFormItem(fatherName, getTranslation("User.fatherName"));
        this.formLayout.addFormItem(birthPlace, getTranslation("User.birthPlace"));
        this.formLayout.addFormItem(nationalCode, getTranslation("User.nationalCode"));
        this.formLayout.addFormItem(gender, getTranslation("User.gender"));
        this.formLayout.addFormItem(isExpirable, getTranslation("User.isExpirable"));
        this.formLayout.addFormItem(daysOfExpiry, getTranslation("User.expiryDays"));
        this.formLayout.addFormItem(roleComboBox, getTranslation("User.roles"));
        this.formLayout.add(selectedRolesContainer);

        save = UIUtils.createPrimaryButton(getTranslation("main.Save"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        // Added by hiba for disabling multiple clicks
        //   cancel.setEnabled(false);
        save.setDisableOnClick(true);




        save.addClickListener(e -> {
            try {
                if (this.binder.isValid()) {
                    // ... (success logic remains the same) ...

                    this.binder.writeBean(this.user);

                    if(hasId || this.user.getId()!= null) {
                        updateObjectUser(this.user);
                    }else{
                        insertObjectUser(this.user);
                    }

                    // Note: Successful save ke baad, UI navigate ho jayega,
                    // isliye button enable karne ki zaroorat nahi.
                }
                else {
                    // Validation fail hone par button ko dobara enable karein
                    save.setEnabled(true); // <--- FIX 1

                    BinderValidationStatus<User> validate = this.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));

                    Logger.info("Validation Error: " + errorText + "\n");
                }
//
            }catch(Exception ex){
                // Exception aane par button ko dobara enable karein
                save.setEnabled(true); // <--- FIX 2

                this.binder.readBean(this.user);
                presentUnsucessfulNotification(ex);
                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
            }
        });
        cancel.addClickListener(e -> {
            Logger.info("The reset button is pressed \n");
//            this.binder.readBean(this.user);
            if(hasId) {
                this.selectedRolesContainer.setNewUserRoles(this.user.getUserRoles() != null ? this.user.getUserRoles() : new ArrayList<UserRoles>());
            }
            else {
                this.selectedRolesContainer.setNewUserRoles(new ArrayList<UserRoles>());
            }
            this.selectedRolesContainer.makeListItems();
            this.binder.readBean(this.user);
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        this.formLayout.add(actions,3);
        UIUtils.setBackgroundColor("white", this);
    }


    private void updateObjectUser(User user){
        try {
            this.userRepositoryImplementation.saveWithUserRoles(user);
            Logger.info("Save/Update Successful with username: " + this.user.getUsername() + "\n");
            Logger.info("The Following details are saved username: " +textGenerator(username.getValue()) +
                    " firstname: "+textGenerator(firstName.getValue())+
                    " lastname: "+ textGenerator(lastName.getValue())+ " title: " +textGenerator(title.getValue())+ " personalcode: " + textGenerator(personalCode.getValue())+
                    " fathername: " + textGenerator(fatherName.getValue())+ " birthplace: "+ textGenerator(birthPlace.getValue())+
                    " nationalcode: " + textGenerator(nationalCode.getValue())+ " gender: " + gender.getValue() + " isexpirable: " + isExpirable.getValue()+
                    " daysofexpiry: " + textGenerator(daysOfExpiry.getValue())+ " role: " + roleComboBox.getValue() + "\n");
            presentSuccessfulNotification();
            UI.getCurrent().navigate(this.previousPageClass);
            secLog(UserAction.EDIT, user );
        }catch(Exception e){
            this.Logger.error("Error upgrade: \n" + ExceptionUtils.getStackTrace(e));
            presentUnsucessfulNotification(e);
        }
    }

    private void insertObjectUser(User user){
        try {
            if (!this.hasId && !user.getPassword().equals(user.getRetypePassword())) {
                presentUnsucessfulNotification("User.error.passwordMismatch");
                return;
            }
            UserService.changeUserPassword(user, user.getPassword());

            user.setCreatorUser((User) SpringVaadinSession.getCurrent().getAttribute("User"));
            user.setStatus(EnumCaptions.UIUserStatusEnum.ENABLED.getKey());
            user.setCreatedDateTime(LocalDateTime.now());
            this.userRepositoryImplementation.saveWithUserRoles(user);
            Logger.info("Save/Update Successful with username: " + this.user.getUsername() + "\n");
            Logger.info("The Following details are saved username: " +textGenerator(username.getValue()) + " firstname: "+textGenerator(firstName.getValue())+
                    " lastname: "+ textGenerator(lastName.getValue())+ " title: " +textGenerator(title.getValue())+ " personalcode: " + textGenerator(personalCode.getValue())+
                    " fathernae: " + textGenerator(fatherName.getValue())+ " birthplace: "+ textGenerator(birthPlace.getValue())+
                    " nationalcode: " + textGenerator(nationalCode.getValue())+ " gender: " + gender.getValue() + " isexpirable: " + isExpirable.getValue()+
                    " daysofexpiry: " + textGenerator(daysOfExpiry.getValue())+ " role: " + roleComboBox.getValue() + " \n");
            presentSuccessfulNotification();
            UI.getCurrent().navigate(this.previousPageClass);
            secLog(UserAction.CREATE, user );
        }catch(Exception e){
            this.Logger.error("Error upgrade: \n" + ExceptionUtils.getStackTrace(e));
            presentUnsucessfulNotification(e);
        }
    }

    private Boolean validatePassword(String password, String username){
        Boolean err = false;
        for (UserPwdPolicy policy : policies) {
            if ("P_LEN".equals(policy.getPolicyCode()) && password.length() < Integer.parseInt(policy.getValue())) {
                err = true;
                presentUnsucessfulNotification("User.error.passwordLength");
                break;
            } else if ("P_UNAME".equals(policy.getPolicyCode()) && password.toLowerCase().contains(username.toLowerCase())) {
                err = true;
                presentUnsucessfulNotification("User.error.passwordContainsUsername");
                break;
            } else if ("P_PATT".equals(policy.getPolicyCode()) && !Pattern.matches(policy.getValue(), password)) {
                err = true;
                presentUnsucessfulNotification("User.error.passwordPattern");
                break;
            }
        }
        if(err) {return null;}
        return err;
    }

    private Boolean validateDaysOfExpiry(){
        EnumCaptions.YesNoBooleanEnum temp = this.isExpirable.getValue();

        if(this.isExpirable.getValue().equals(EnumCaptions.YesNoBooleanEnum.YES)
                && (this.daysOfExpiry.getValue() != null && !this.daysOfExpiry.getValue().equals("")) ){
            return true;
        }

        else if(this.isExpirable.getValue().equals(EnumCaptions.YesNoBooleanEnum.NO)){
            return true;
        }

        return false;
    }

    private Boolean userNameExists(String productID){
        if(!hasId && this.userRepositoryImplementation.countDistinctByUsername(productID) > 0){
            return true;
        }
        return false;
    }

    private DataProvider getRoleList(){
        return (new RoleDataProvider(this.roleRepositoryImplementation)).getDataProvider();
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

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }


    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }
}