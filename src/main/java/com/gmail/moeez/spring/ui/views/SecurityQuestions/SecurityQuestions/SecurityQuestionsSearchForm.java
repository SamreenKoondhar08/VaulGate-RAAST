package com.gmail.moeez.spring.ui.views.SecurityQuestions.SecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.SecurityQuestions;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityQuestions.SecurityQuestionsImplementation;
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

/**
 * Created by Dawood on 4/2/2020.
 */
public class SecurityQuestionsSearchForm extends FormLayout {
    private MyLogger Logger = MyLogger.getLogger(SecurityQuestionsSearchForm.class);

    private SecurityQuestionsFilter securityQuestionsFilter = new SecurityQuestionsFilter();
    private ConfigurableFilterDataProvider<SecurityQuestions, Void, SecurityQuestionsFilter> dp;

    private MZGrid mzGrid;
    private Integer PageSize = 10;

    private SecurityQuestionsImplementation securityQuestionsImplementation;


    //Form Elements
    private TextField question = new TextField();
    private TextField frQuestion = new TextField();

    private Button search;
    private Button cancel;


    public SecurityQuestionsSearchForm(SecurityQuestionsImplementation securityQuestionsImplementation, ConfigurableFilterDataProvider<SecurityQuestions, Void, SecurityQuestionsFilter> dp) {
        this.mzGrid = new MZGrid();
        this.securityQuestionsImplementation = securityQuestionsImplementation;
        this.dp = dp;

        initiateFormFields();
        initiateBinder();
        initiateForm();

    }

    private void initiateFormFields() {
        question.setClearButtonVisible(true);
        question.setPlaceholder(getTranslation("SecurityQuestions.question"));
        question.setValueChangeMode(ValueChangeMode.EAGER);
        question.addValueChangeListener(event -> {
            this.securityQuestionsFilter.setQuestion(event.getValue());
            cancel.setEnabled(true);
        });

        frQuestion.setClearButtonVisible(true);
        frQuestion.setPlaceholder(getTranslation("SecurityQuestions.frQuestion"));
        frQuestion.setValueChangeMode(ValueChangeMode.EAGER);
        frQuestion.addValueChangeListener(event -> {
            this.securityQuestionsFilter.setFrQuestion(event.getValue());
            cancel.setEnabled(true);
        });

    }

    private void initiateBinder() {
        this.securityQuestionsFilter.getBinder().forField(question)
                .bind(SecurityQuestionsFilter::getQuestion, SecurityQuestionsFilter::setQuestion);

        this.securityQuestionsFilter.getBinder().forField(frQuestion)
                .bind(SecurityQuestionsFilter::getFrQuestion, SecurityQuestionsFilter::setFrQuestion);
    }

    private void initiateForm() {
        this.addClassNames(LumoStyles.Padding.Bottom.XS,
                LumoStyles.Padding.Horizontal.M, LumoStyles.Padding.Top.XS);
        this.setResponsiveSteps(
                new ResponsiveStep("0", 1,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("600px", 4,
                        ResponsiveStep.LabelsPosition.TOP),
                new ResponsiveStep("1024px", 4,
                        ResponsiveStep.LabelsPosition.TOP));

        this.add(question, 2);
        this.add(frQuestion, 2);

        this.addClassName("custom-form");

        search = UIUtils.createPrimaryButton(getTranslation("main.Search"));
        search.addClassName("custom-primary-button");
        cancel = UIUtils.createPrimaryButton(getTranslation("main.Reset"));
        cancel.addClassName("custom-secondary-button");
        // Added by hiba for disabling multiple clicks
        cancel.setEnabled(false);
        search.setDisableOnClick(true);
        search.getElement().executeJs(
                "this.addEventListener('click', function() {$0.disabled = true; })", cancel);
        ////
////
        search.addClickListener(e -> {
            try {
//////      Added by Hiba 10 Nov 2022 for logs
                if(question.isEmpty() && frQuestion.isEmpty() )
                {
                    Logger.info("The SecurityQuestionsSearchForm page started and search via wild search \n");
                }

                else
                {
                    Logger.info("The SecurityQuestionsSearchForm page started and search via: Question in English: "  +textGenerator(question.getValue())+ " Question in French : "+textGenerator(frQuestion.getValue())+ "\n");

                }

//////
                if(this.securityQuestionsFilter.binder.isValid()) {
                    if (this.dp != null) {
                        this.dp.setFilter(this.securityQuestionsFilter);
                        this.mzGrid.getGrid().getDataProvider().refreshAll();
                    } else {
                        this.mzGrid.setDataProviderAndUpdateGrid(getGridDataProvider());
                        this.mzGrid.getGrid().addSortListener(event -> {
                            this.dp.refreshAll();
                        });
                    }
                    secLog(UserAction.SEARCH,securityQuestionsFilter);
                } else {
                    BinderValidationStatus<SecurityQuestionsFilter> validate = this.securityQuestionsFilter.binder.validate();
                    String errorText = validate.getFieldValidationStatuses()
                            .stream().filter(BindingValidationStatus::isError)
                            .map(BindingValidationStatus::getMessage)
                            .map(Optional::get).distinct()
                            .collect(Collectors.joining(", "));
                }
                Thread.sleep(3000);

//
            } catch (Exception ex) {
                this.Logger.error("Error search: \n" + ExceptionUtils.getStackTrace(ex));
            }
            // Added by hiba for disabling multiple clicks
            finally{
                search.setEnabled(true);
                cancel.getElement().executeJs("this.disabled = false");
                cancel.setEnabled(true);


            }
            ////




        });
//
        cancel.addClickListener(e -> {
            //////      Added by Hiba 10 Nov 2022 for logs
            Logger.info("The reset button is pressed \n");
            ///////
            this.securityQuestionsFilter.binder.readBean(null);
            if (this.mzGrid != null) {
                this.mzGrid.getMZGridWithHeader().setVisible(false);
                cancel.setEnabled(false);
                this.mzGrid.getNoRecordsBox().setVisible(false);
            }
        });

        // Button bar
        HorizontalLayout actions = new HorizontalLayout();
        actions.add(search, cancel);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        this.add(actions, 4);
    }

    private ConfigurableFilterDataProvider<SecurityQuestions, Void, SecurityQuestionsFilter> getGridDataProvider() {
        DataProvider<SecurityQuestions, SecurityQuestionsFilter> dataProvider =

                DataProvider.fromFilteringCallbacks(
                        query -> {
                            Optional<SecurityQuestionsFilter> filter = query.getFilter();
                            List<SecurityQuestions> smsConfigList =
                                    this.securityQuestionsImplementation.findByFilterCriteria(
                                            query.getOffset(),
                                            query.getLimit(),
                                            query.getSortOrders().stream().map(sortOrder -> new GridSortFields(sortOrder.getSorted(), sortOrder.getDirection().equals(SortDirection.DESCENDING))).collect(Collectors.toList()),
                                            filter.map(f -> f.getQuestion() != null ? f.getQuestion() : null).orElse(null),
                                            filter.map(f -> f.getFrQuestion() != null ? f.getFrQuestion() : null).orElse(null)
                                    );
                            this.mzGrid.updateGrid(smsConfigList);
                            return smsConfigList.stream();
                        },

                        query -> {
                            Optional<SecurityQuestionsFilter> filter = query.getFilter();
                            return this.securityQuestionsImplementation.countAll(
                                    filter.map(f -> f.getQuestion() != null ? f.getQuestion() : null).orElse(null),
                                    filter.map(f -> f.getFrQuestion() != null ? f.getFrQuestion() : null).orElse(null)
                            );
                        });


        this.dp = dataProvider.withConfigurableFilter();
        this.dp.setFilter(this.securityQuestionsFilter);
        return this.dp;

    }

    public MZGrid getMzGrid() {
        return mzGrid;
    }

    public void setMzGrid(MZGrid mzGrid) {
        this.mzGrid = mzGrid;
    }

    public ConfigurableFilterDataProvider<SecurityQuestions, Void,SecurityQuestionsFilter> getDp() {
        return dp;
    }

    public void setDp(ConfigurableFilterDataProvider<SecurityQuestions, Void, SecurityQuestionsFilter> dp) {
        this.dp = dp;
    }

    private void secLog(UserAction action, Object object){
        ((SecurityLogImplementation) SpringVaadinSession.getCurrent().getAttribute("SecurityLogImplementation")).secLog(action, object, getClass().getSimpleName());
    }
    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "null";
    }
}
