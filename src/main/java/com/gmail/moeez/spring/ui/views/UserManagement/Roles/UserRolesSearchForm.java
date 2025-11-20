package com.gmail.moeez.spring.ui.views.UserManagement.Roles;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.MZGrid;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.util.LumoStyles;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.vaadin.flow.component.button.Button;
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

public class UserRolesSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(UserRolesSearchForm.class);
    private RoleRepositoryImplementation roleRepositoryImplementation;

    private ConfigurableFilterDataProvider<Role,Void, UserRolesFilter> dp;
    private UserRolesFilter filter = new UserRolesFilter();
    private MZGrid mzGrid;


    //Form Elements
    private TextField name = new TextField();
//    private ComboBox<ChannelUI> channelUIComboBox = new ComboBox();

    private Button save;
    private Button cancel;

    public UserRolesSearchForm(RoleRepositoryImplementation roleRepositoryImplementation) {
        this.mzGrid = new MZGrid();
        this.roleRepositoryImplementation = roleRepositoryImplementation;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields(){
        name.setPlaceholder(getTranslation("Role.roleName"));
        name.setRequiredIndicatorVisible(true);
        name.setValueChangeMode(ValueChangeMode.EAGER);


        name.addValueChangeListener(event ->{
            this.filter.setName(event.getValue());
            cancel.setEnabled(true);
        });
    }

    private void initiateBinder(){
        this.filter.binder.forField(name)
//                .withValidator(new StringLengthValidator(
//                        "Enter appropriate Report ID (min:6, max:6)", 6, 6));
        .bind(UserRolesFilter::getName, UserRolesFilter::setName);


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

        this.add(name, 1);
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

                if(name.isEmpty() )
                {
                    Logger.info("The UserRoleSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The UserRoleSearchForm page started and search via : name :" +name.getValue()   +"\n");
                }
                if (this.filter.binder.isValid()) {

                    if(this.dp != null){
                        this.dp.setFilter(this.filter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    }else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }

                    secLog(UserAction.SEARCH, this.filter);
                }
                else {
                    BinderValidationStatus<UserRolesFilter> validate = this.filter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }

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
/////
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


    private ConfigurableFilterDataProvider<Role,Void, UserRolesFilter> getGridDataProvider(){
        DataProvider<Role, UserRolesFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<UserRolesFilter> filter = query.getFilter();

                            List<Role> walletGeneralLedgerList =
                                    this.roleRepositoryImplementation.findRoleByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder->new GridSortFields(sortOrder.getSorted(),sortOrder.getDirection().equals(SortDirection.ASCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getName()).orElse(null)
                                    );

                            this.mzGrid.updateGrid(walletGeneralLedgerList);
                            return walletGeneralLedgerList.stream();
                        },

                        query -> {
                            Optional<UserRolesFilter> filter = query.getFilter();

                            return this.roleRepositoryImplementation.countFindRoleByFilterCriteria(
                                    filter.map(f -> f.getName()).orElse(null)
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


    /// /bulk export part

    public String getRoleNameValue() {
        return name.getValue();
    }

}
