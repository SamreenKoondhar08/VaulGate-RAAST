package com.gmail.moeez.spring.ui.views.UserManagement.Users;

import com.beust.jcommander.internal.Lists;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.Models.User.UserStatus;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BinderValidationStatus;
import com.vaadin.flow.data.binder.BindingValidationStatus;
import com.vaadin.flow.data.provider.ConfigurableFilterDataProvider;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.SortDirection;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UsersSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(UsersSearchForm.class);
    private SecurityLogImplementation securityLogImplementation;
    private UserRepositoryImplementation userRepositoryImplementation;

    private ConfigurableFilterDataProvider<User,Void, UsersFilter> dp;
    private UsersFilter filter = new UsersFilter();
    private MZGrid mzGrid;

    //Form Elements
    private TextField firstName = new TextField();
    private TextField lastName = new TextField();
    private TextField username = new TextField();
    private ComboBox<EnumCaptions.YesNoBooleanEnum> logged = new ComboBox();
    private ComboBox<EnumCaptions.UIUserStatusEnum> status = new ComboBox();

    private Button save;
    private Button cancel;

    public UsersSearchForm(SecurityLogImplementation securityLogImplementation, UserRepositoryImplementation userRepositoryImplementation) {
        this.mzGrid = new MZGrid();
        this.securityLogImplementation = securityLogImplementation;
        this.userRepositoryImplementation = userRepositoryImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){
        firstName.setPlaceholder(getTranslation("User.firstName"));
        firstName.setRequiredIndicatorVisible(true);
        firstName.setValueChangeMode(ValueChangeMode.EAGER);
        firstName.addValueChangeListener(event ->{
            this.filter.setFirstName(event.getValue());
            cancel.setEnabled(true);
        });

        lastName.setPlaceholder(getTranslation("User.lastName"));
        lastName.setRequiredIndicatorVisible(true);
        lastName.setValueChangeMode(ValueChangeMode.EAGER);
        lastName.addValueChangeListener(event ->{
            this.filter.setLastName(event.getValue());
            cancel.setEnabled(true);

        });

        username.setPlaceholder(getTranslation("User.username"));
        username.setRequiredIndicatorVisible(true);
        username.setValueChangeMode(ValueChangeMode.EAGER);
        username.addValueChangeListener(event ->{
            this.filter.setUsername(event.getValue());
            cancel.setEnabled(true);

        });

        logged.setPlaceholder(getTranslation("User.logged"));
        logged.setRequiredIndicatorVisible(true);

        logged.setItems(EnumCaptions.YesNoBooleanEnum.listOfValues());
        logged.setItemLabelGenerator(item -> getTranslation(EnumCaptions.YesNoBooleanEnum.valueOfKey(item.getKey()).getName()));
        logged.addValueChangeListener(event ->{
            this.filter.setLogged(event.getValue());
            cancel.setEnabled(true);

        });

        status.setPlaceholder(getTranslation("User.status"));
        status.setRequiredIndicatorVisible(true);
//        status.setItems(Lists.newArrayList(UserStatus.ENABLED, UserStatus.DISABLED, UserStatus.SECURITY_BLOCKED, UserStatus.ADMIN_BLOCKED,  UserStatus.EXPIRED));
        status.setItems(EnumCaptions.UIUserStatusEnum.listOfValues());
        status.setItemLabelGenerator(item -> getTranslation(EnumCaptions.UIUserStatusEnum.valueOfKey(item.getKey()).getName()));
        status.addValueChangeListener(event ->{
            this.filter.setStatus(event.getValue());
            cancel.setEnabled(true);

        });
    }

    private void initiateBinder(){
        this.filter.binder.forField(firstName)
//                .withValidator(new StringLengthValidator("Enter appropriate Report ID (min:6, max:6)", 6, 6));
        .bind(UsersFilter::getFirstName, UsersFilter::setFirstName);

        this.filter.binder.forField(lastName)
                .bind(UsersFilter::getLastName, UsersFilter::setLastName);

        this.filter.binder.forField(username)
                .bind(UsersFilter::getUsername, UsersFilter::setUsername);

        this.filter.binder.forField(logged)
//                .bind(usersFilter -> EnumCaptions.YesNoBooleanEnum.valueOfKey(usersFilter.getLogged()), (usersFilter, yesNoBooleanEnum) -> usersFilter.setLogged(yesNoBooleanEnum.getKey()));
                .bind(UsersFilter::getLogged, UsersFilter::setLogged);

        this.filter.binder.forField(status)
                .bind(UsersFilter::getStatus, UsersFilter::setStatus);
    }

    private void initiateForm(){
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));

        this.add(firstName, 1);
        this.add(lastName, 1);
        this.add(username, 1);
        this.add(logged, 1);
        this.add(status, 1);
        this.addClassName("custom-form");

        save = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        save.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        // Added by hiba for disabling multiple clicks
        cancel.setEnabled(false);
        save.setDisableOnClick(true);
        save.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true;})", cancel);

        ////



        save.addClickListener(e -> {
            try {
//////      Added by Hiba 10 Nov 2022 for logs

                if(firstName.isEmpty() && lastName.isEmpty() && username.isEmpty() && logged.isEmpty() && status.isEmpty())
                {
                    Logger.info("The UserSearchForm page started and  search via wild search \n");
                }

                else {
                    Logger.info("The UserSearchForm page started and search via  : Firstname: " +textGenerator(firstName.getValue()) +"  Lastname : " + textGenerator(lastName.getValue()) +
                                " username: " + textGenerator(username.getValue()) + " logged: " +logged.getValue()+ " Status: " +status.getValue()+ "\n");

                    }

                if (this.filter.binder.isValid()) {

                        if (this.dp != null) {
                            this.dp.setFilter(this.filter);
                            this.mzGrid.getGrid().getDataProvider().refreshAll();
                        } else {
                            this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                            this.mzGrid.getGrid().addSortListener(event -> {
                                this.dp.refreshAll();
                            });
                        }

                        secLog(UserAction.SEARCH, this.filter);
                    } else {
                        BinderValidationStatus<UsersFilter> validate = this.filter.binder.validate();
                        String errorText = validate.getFieldValidationStatuses()
                                .stream().filter(BindingValidationStatus::isError)
                                .map(BindingValidationStatus::getMessage)
                                .map(Optional::get).distinct()
                                .collect(Collectors.joining(", "));
                    }
//
                Thread.sleep(3000);
                }catch(Exception ex){
                    this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
                }

                // Added by hiba for disabling multiple clicks
            finally{
                save.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);

                }


             ////

        });
//
        cancel.addClickListener(e -> {
//////      Added by Hiba 10 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
////
            this.filter.binder.readBean(null);

            if(this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(save, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions,4);
    }


    private ConfigurableFilterDataProvider<User,Void, UsersFilter> getGridDataProvider(){
        DataProvider<User, UsersFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<UsersFilter> filter = query.getFilter();

                            List<User> walletGeneralLedgerList =
                                    this.userRepositoryImplementation.findUserByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getFirstName()).orElse(null),
                                            filter.map(f -> f.getLastName()).orElse(null),
                                            filter.map(f -> f.getUsername()).orElse(null),
                                            filter.map(f -> f.getLogged() != null ?  f.getLogged().getKey() : null).orElse(null),
                                            filter.map(f -> f.getStatus() != null ?  f.getStatus().getKey() : null).orElse(null)
                                    );

                            this.mzGrid.updateGrid(walletGeneralLedgerList);
                            return walletGeneralLedgerList.stream();
                        },

                        query -> {
                            Optional<UsersFilter> filter = query.getFilter();
                            return this.userRepositoryImplementation.countUserByFilterCriteria(
                                    filter.map(f -> f.getFirstName()).orElse(null),
                                    filter.map(f -> f.getLastName()).orElse(null),
                                    filter.map(f -> f.getUsername()).orElse(null),
                                    filter.map(f -> f.getLogged() != null ?  f.getLogged().getKey() : null).orElse(null),
                                    filter.map(f -> f.getStatus() != null ?  f.getStatus().getKey() : null).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.filter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }

/// ////// For Bulk Export
    public String getFirstNameValue() {
        return firstName.getValue();
    }

    public String getLastNameValue() {
        return lastName.getValue();
    }

    public String getUsernameValue() {
        return username.getValue();
    }

    public Boolean getLoggedValue() {
        EnumCaptions.YesNoBooleanEnum value = logged.getValue();
        if (value == null) {
            return null;
        }
        return value.getKey().equals("T");
    }

    public String getStatusValue() {
        return status.getValue() != null ? status.getValue().getKey() : null;
    }
/// //end //

}
