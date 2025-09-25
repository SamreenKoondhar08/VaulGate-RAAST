//package com.gmail.moeez.spring.ui.views;
//
//import com.gmail.moeez.spring.Backend.Models.graphModels.RecruitmentDashboardGraph;
//import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
//import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
//import com.gmail.moeez.spring.Backend.Models.AgentPortalWsEntity;
//import com.gmail.moeez.spring.Backend.Models.graphModels.CombinedDashboardGraph;
//import com.gmail.moeez.spring.Backend.Models.graphModels.TimePeriod;
//import com.gmail.moeez.spring.services.EnumCaptions;
//import com.gmail.moeez.spring.services.RequestHandler;
//import com.gmail.moeez.spring.ui.components.BugFixingSVG.BugFixingSVG;
//import com.gmail.moeez.spring.ui.components.DashboardSVG.IllicocashFirstSVG;
//import com.gmail.moeez.spring.ui.components.DashboardSVG.IllicocashSecondSVG;
//import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
//import com.gmail.moeez.spring.ui.components.graphs.charts_graphs.GradientRadialChart;
//import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
//import com.gmail.moeez.spring.ui.layout.size.*;
//import com.gmail.moeez.spring.ui.util.*;
//import com.gmail.moeez.spring.ui.util.css.BorderRadius;
//import com.gmail.moeez.spring.ui.util.css.BoxSizing;
//import com.gmail.moeez.spring.ui.util.css.FlexDirection;
//import com.gmail.moeez.spring.ui.util.css.FlexWrap;
//import com.vaadin.flow.component.AttachEvent;
//import com.vaadin.flow.component.Component;
//import com.vaadin.flow.component.UI;
//import com.vaadin.flow.component.button.Button;
//import com.vaadin.flow.component.html.H1;
//import com.vaadin.flow.component.html.H6;
//import com.vaadin.flow.component.html.Label;
//import com.vaadin.flow.component.icon.VaadinIcon;
//import com.vaadin.flow.component.notification.Notification;
//import com.vaadin.flow.component.orderedlayout.FlexComponent;
//import com.vaadin.flow.component.tabs.Tab;
//import com.vaadin.flow.router.*;
//import org.apache.commons.lang3.exception.ExceptionUtils;
//import org.springframework.beans.factory.annotation.Autowired;
////import org.slf4j.Logger;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.http.HttpServletRequest;
//import java.time.LocalDateTime;
//import java.time.ZoneId;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//
//@Route(value = "", layout = MainLayout.class)
//@ParentLayout(value = MainLayout.class)
//public class Home extends ViewFrame {        //		implements BeforeEnterObserver
//    private MyLogger Logger = MyLogger.getLogger(Home.class);
//    private LocalDateTime fromDate;
//    private LocalDateTime toDate;
//    private Double AgentRegistrations;
//    private Double ApplicationRegistrations;
//    private Double TotalRegistrations;
//
//    @Autowired
//    private CMSCustomerImplementation cmsCustomerImplementation;
//
//    private RecruitmentDashboardGraph combinedDashboardGraph;
//
//    public Home() {
//    }
//
//    @Override
//    protected void onAttach(AttachEvent attachEvent) {
//        UI.getCurrent().getPage().setTitle(getTranslation("main.HomePage"));
//
//        try {
//            super.onAttach(attachEvent);
////			this.combinedDashboardGraph = createDashboardData(TimePeriod.TimePeriodValues.TODAY.getKey());
////			this.combinedDashboardGraph = createDashboardGraphHardCodedValues(TimePeriod.TimePeriodValues.TODAY.getKey());
//
//
////			initAppBar();
//            setViewContent(createContent());
//        } catch (Exception e) {
//            Logger.error("Error in making view(Home) \n", ExceptionUtils.getStackTrace(e));
//        }
//    }
//
//    private void initAppBar() {
//        AppBar appBar = MainLayout.get().getAppBar();
//        for (TimePeriod.TimePeriodValues status : TimePeriod.TimePeriodValues.values()) {
//            appBar.addTab(getTranslation(status.getName()));
//        }
//        appBar.addTabSelectionListener(e -> {
//            filter();
//            super.getContent().remove();
//            setViewContent(createContent());
//        });
//
//        appBar.addClassName("app-bar__text_custom");
//        appBar.centerTabs();
//    }
//
////	private FlexBoxLayout createHeader(VaadinIcon icon, String title) {
////		FlexBoxLayout header = new FlexBoxLayout(
////				UIUtils.createIcon(IconSize.M, TextColor.TERTIARY, icon),
////				UIUtils.createH3Label(title));
////		header.setAlignItems(FlexComponent.Alignment.CENTER);
////		header.setMargin(Bottom.L, Horizontal.RESPONSIVE_L);
////		header.setSpacing(Right.L);
////		return header;
////	}
//
//    private FlexBoxLayout createHeader(String title) {
//        FlexBoxLayout header = new FlexBoxLayout(UIUtils.createH1Label(title));
//        header.setAlignItems(FlexComponent.Alignment.CENTER);
//        header.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
//        header.setPadding(Vertical.RESPONSIVE_L, Horizontal.RESPONSIVE_L);
//        header.setMargin(Vertical.RESPONSIVE_L, Horizontal.RESPONSIVE_L);
//        header.setSpacing(Right.L);
//
//        return header;
//    }
//
//
//    private Component createContent() {
//        FlexBoxLayout content = new FlexBoxLayout(
//                createHeader(getTranslation("main.ProjectName")),
//                createSVGImages()
//        );
//        content.setFlexDirection(FlexDirection.COLUMN);
//        content.setMargin(Horizontal.AUTO, Vertical.RESPONSIVE_L);
//        content.setMaxWidth("840px");
//        return content;
//    }
//
//    private Component createSVGImages() {
//        FlexBoxLayout content = new FlexBoxLayout();
//
//        content.add(new IllicocashFirstSVG());
//        content.add(new IllicocashSecondSVG());
//
//        content.setPadding(Vertical.RESPONSIVE_L, Horizontal.RESPONSIVE_L);
//        content.setMargin(Vertical.RESPONSIVE_L, Horizontal.RESPONSIVE_L);
//        content.setBoxSizing(BoxSizing.BORDER_BOX);
//        content.setBorderRadius(BorderRadius.M);
//        content.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
//        content.setAlignItems(FlexComponent.Alignment.CENTER);
//
//
//        return content;
//    }
//
//
////	private Component createContent() {
////
////		FlexBoxLayout content = new FlexBoxLayout(
////				createHeader(VaadinIcon.CALENDAR,getTranslation("HomePage.RegistrationSummary")),
////				createSuccesfulFailedGraphSection()
////		);
////		content.setFlexDirection(FlexDirection.COLUMN);
////		content.setMargin(Horizontal.AUTO, Vertical.RESPONSIVE_L);
////		content.setMaxWidth("840px");
////		return content;
////
////	}
//
//    private FlexBoxLayout createSuccesfulFailedGraphSection() {
//        List<String> successfulColors = new ArrayList<>();
//        List<String> failedColors = new ArrayList<>();
//        successfulColors.add(0, "#85ef47");
//        successfulColors.add(0, "#00bd56");
//        failedColors.add(0, "#7c0a02");
//        failedColors.add(0, "#b22222");
//        failedColors.add(0, "#e25822");
//
//
//        GradientRadialChart chart2 = new GradientRadialChart(this.combinedDashboardGraph.getAgent(), "Onboarding App", "100%", successfulColors);
//        UIUtils.setBorderRadius(BorderRadius.S, chart2);
//        chart2.setHeight("350px");
//        chart2.setWidth("350px");
//
//        Label numberOfAgentRecruitments = new Label(getTranslation("HomePage.NumberOfRegistrations") + " : " + this.combinedDashboardGraph.getNumberOfAgentRecruitment());
////        SuccessfulAmountUSD.addClassName("dashboard_successfulAmountUSD");
//        numberOfAgentRecruitments.addClassName(LumoStyles.Size.M);
//        numberOfAgentRecruitments.addClassName(LumoStyles.Heading.H4);
//
//        FlexBoxLayout successfulTransactionSection = new FlexBoxLayout(chart2, numberOfAgentRecruitments);
//        successfulTransactionSection.addClassName(BoxShadowBorders.BOTTOM);
//        successfulTransactionSection.setFlexDirection(FlexDirection.COLUMN);
//        successfulTransactionSection.setAlignItems(FlexComponent.Alignment.CENTER);
//        successfulTransactionSection.setFlexWrap(FlexWrap.WRAP);
//        successfulTransactionSection.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
//        successfulTransactionSection.setPadding(Vertical.S);
//
//
//        GradientRadialChart chart3 = new GradientRadialChart(this.combinedDashboardGraph.getApplication(), "Application", "100%", failedColors);
//        UIUtils.setBorderRadius(BorderRadius.S, chart3);
//        chart3.setHeight("350px");
//        chart3.setWidth("350px");
//
//        Label numberOfApplicationRecruitments = new Label(getTranslation("HomePage.NumberOfRegistrations") + " : " + this.combinedDashboardGraph.getNumberOfApplicationRegistrations());
//        numberOfApplicationRecruitments.addClassName(LumoStyles.Size.M);
//        numberOfApplicationRecruitments.addClassName(LumoStyles.Heading.H4);
//
//        FlexBoxLayout failedTransactionSection = new FlexBoxLayout(chart3, numberOfApplicationRecruitments);
//        failedTransactionSection.addClassName(BoxShadowBorders.BOTTOM);
//        failedTransactionSection.setFlexDirection(FlexDirection.COLUMN);
//        failedTransactionSection.setAlignItems(FlexComponent.Alignment.CENTER);
//        failedTransactionSection.setFlexWrap(FlexWrap.WRAP);
//        failedTransactionSection.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
//        failedTransactionSection.setPadding(Vertical.S);
//
//
//        FlexBoxLayout section = new FlexBoxLayout(successfulTransactionSection, failedTransactionSection);
//        section.addClassName(BoxShadowBorders.BOTTOM);
//        section.setAlignItems(FlexComponent.Alignment.CENTER);
//        section.setFlexWrap(FlexWrap.WRAP);
//        section.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
//        section.setBorderRadius(BorderRadius.M);
//        section.setSpacing(Right.L);
//
//
//        return section;
//    }
//
//    private void filter() {
//        Tab selectedTab = MainLayout.get().getAppBar().getSelectedTab();
//        if (selectedTab != null) {
//            this.combinedDashboardGraph = createDashboardData((selectedTab.getLabel().replaceAll(" ", "")).toUpperCase());
////			this.combinedDashboardGraph = createDashboardGraphHardCodedValues((selectedTab.getLabel().replaceAll(" ","")).toUpperCase());
//        }
//    }
//
//    public RecruitmentDashboardGraph createDashboardGraphHardCodedValues(String day) {
//        RecruitmentDashboardGraph recruitmentDashboardGraph = new RecruitmentDashboardGraph();
//        try {
//            if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.TODAY.getKey())) {
//                this.AgentRegistrations = new Double(0);
//                this.ApplicationRegistrations = new Double(20);
//                this.TotalRegistrations = new Double(20);
//
//                recruitmentDashboardGraph.setAgent(
//                        Double.isNaN((this.AgentRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.AgentRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfAgentRecruitment((this.AgentRegistrations != null ? this.AgentRegistrations.intValue() : 0) + "");
//
//                recruitmentDashboardGraph.setApplication(
//                        Double.isNaN((this.ApplicationRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.ApplicationRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfApplicationRegistrations((this.ApplicationRegistrations != null ? this.ApplicationRegistrations.intValue() : 0) + "");
//
//            }
//
//            if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.YESTERDAY.getKey())) {
//                this.AgentRegistrations = new Double(0);
//                this.ApplicationRegistrations = new Double(10);
//                this.TotalRegistrations = new Double(10);
//
//                recruitmentDashboardGraph.setAgent(
//                        Double.isNaN((this.AgentRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.AgentRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfAgentRecruitment((this.AgentRegistrations != null ? this.AgentRegistrations.intValue() : 0) + "");
//
//                recruitmentDashboardGraph.setApplication(
//                        Double.isNaN((this.ApplicationRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.ApplicationRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfApplicationRegistrations((this.ApplicationRegistrations != null ? this.ApplicationRegistrations.intValue() : 0) + "");
//
//            }
//
//            if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.LAST7DAYS.getKey())) {
//                this.AgentRegistrations = new Double(0);
//                this.ApplicationRegistrations = new Double(50);
//                this.TotalRegistrations = new Double(50);
//
//                recruitmentDashboardGraph.setAgent(
//                        Double.isNaN((this.AgentRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.AgentRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfAgentRecruitment((this.AgentRegistrations != null ? this.AgentRegistrations.intValue() : 0) + "");
//
//                recruitmentDashboardGraph.setApplication(
//                        Double.isNaN((this.ApplicationRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.ApplicationRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfApplicationRegistrations((this.ApplicationRegistrations != null ? this.ApplicationRegistrations.intValue() : 0) + "");
//
//            }
//
//            if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.LAST30DAYS.getKey())) {
//                this.AgentRegistrations = new Double(0);
//                this.ApplicationRegistrations = new Double(200);
//                this.TotalRegistrations = new Double(200);
//
//                recruitmentDashboardGraph.setAgent(
//                        Double.isNaN((this.AgentRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.AgentRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfAgentRecruitment((this.AgentRegistrations != null ? this.AgentRegistrations.intValue() : 0) + "");
//
//                recruitmentDashboardGraph.setApplication(
//                        Double.isNaN((this.ApplicationRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.ApplicationRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfApplicationRegistrations((this.ApplicationRegistrations != null ? this.ApplicationRegistrations.intValue() : 0) + "");
//
//            }
//
//            if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.THISYEAR.getKey())) {
//                this.AgentRegistrations = new Double(0);
//                this.ApplicationRegistrations = new Double(200);
//                this.TotalRegistrations = new Double(200);
//
//                recruitmentDashboardGraph.setAgent(
//                        Double.isNaN((this.AgentRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.AgentRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfAgentRecruitment((this.AgentRegistrations != null ? this.AgentRegistrations.intValue() : 0) + "");
//
//                recruitmentDashboardGraph.setApplication(
//                        Double.isNaN((this.ApplicationRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.ApplicationRegistrations / this.TotalRegistrations) * 100)
//                );
//                recruitmentDashboardGraph.setNumberOfApplicationRegistrations((this.ApplicationRegistrations != null ? this.ApplicationRegistrations.intValue() : 0) + "");
//            }
//
//
//        } catch (Exception e) {
//            Logger.error("Error in registration graphs: \n" + ExceptionUtils.getStackTrace(e));
//
//            recruitmentDashboardGraph.setAgent(new Double(0));
//            recruitmentDashboardGraph.setNumberOfAgentRecruitment("0");
//
//            recruitmentDashboardGraph.setApplication(new Double(30));
//            recruitmentDashboardGraph.setNumberOfAgentRecruitment("30");
//
//            return recruitmentDashboardGraph;
//        }
//        return recruitmentDashboardGraph;
//    }
//
//
//    public RecruitmentDashboardGraph createDashboardData(String day) {
//        RecruitmentDashboardGraph recruitmentDashboardGraph = new RecruitmentDashboardGraph();
//        try {
//            makeDates(day);
//            this.AgentRegistrations = new Double(getAgentRegistrations());
//            this.ApplicationRegistrations = new Double(getApplicationRegistrations());
//            this.TotalRegistrations = new Double(getTotalRegistrations());
//
//            recruitmentDashboardGraph.setAgent(
//                    Double.isNaN((this.AgentRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.AgentRegistrations / this.TotalRegistrations) * 100)
//            );
//            recruitmentDashboardGraph.setNumberOfAgentRecruitment((this.AgentRegistrations != null ? this.AgentRegistrations.intValue() : 0) + "");
//
//            recruitmentDashboardGraph.setApplication(
//                    Double.isNaN((this.ApplicationRegistrations / this.TotalRegistrations) * 100) ? 0.00 : ((this.ApplicationRegistrations / this.TotalRegistrations) * 100)
//            );
//            recruitmentDashboardGraph.setNumberOfApplicationRegistrations((this.ApplicationRegistrations != null ? this.ApplicationRegistrations.intValue() : 0) + "");
//
//        } catch (Exception e) {
//            Logger.error("Error in registration graphs: \n" + ExceptionUtils.getStackTrace(e));
//
//            recruitmentDashboardGraph.setAgent(new Double(0));
//            recruitmentDashboardGraph.setNumberOfAgentRecruitment("0");
//
//            recruitmentDashboardGraph.setApplication(new Double(0));
//            recruitmentDashboardGraph.setNumberOfAgentRecruitment("0");
//
//            return recruitmentDashboardGraph;
//        }
//        return recruitmentDashboardGraph;
//    }
//
//    public Integer getAgentRegistrations() {
//        return this.cmsCustomerImplementation.countAllRegistrationsByCreateDateAndRegistrationType(
//                this.fromDate, this.toDate,
////				Date.from(fromDate.atZone(ZoneId.systemDefault()).toInstant()),
////				Date.from(toDate.atZone(ZoneId.systemDefault()).toInstant()),
//                EnumCaptions.KYCRegistrationType.AGENT_REGISTRATION.getKey());
//    }
//
//    public Integer getApplicationRegistrations() {
//        return this.cmsCustomerImplementation.countAllRegistrationsByCreateDateAndRegistrationType(
//                this.fromDate, this.toDate,
////				Date.from(fromDate.atZone(ZoneId.systemDefault()).toInstant()),
////				Date.from(toDate.atZone(ZoneId.systemDefault()).toInstant()),
//                EnumCaptions.KYCRegistrationType.SELF_REGISTRATION.getKey());
//    }
//
//    public Integer getTotalRegistrations() {
//        return this.cmsCustomerImplementation.countAllByCreateDate(
//                this.fromDate, this.toDate
////				Date.from(fromDate.atZone(ZoneId.systemDefault()).toInstant()),
////				Date.from(toDate.atZone(ZoneId.systemDefault()).toInstant())
//        );
//    }
//
//    public void makeDates(String day) {
//        if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.TODAY.getKey())) {
//            this.fromDate = LocalDateTime.now();
//            this.toDate = LocalDateTime.now().plusDays(1);
//        }
//
//        if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.YESTERDAY.getKey())) {
//            this.fromDate = LocalDateTime.now().minusDays(1);
//            this.toDate = LocalDateTime.now();
//        }
//
//        if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.LAST7DAYS.getKey())) {
//            this.fromDate = LocalDateTime.now().minusWeeks(1);
//            this.toDate = LocalDateTime.now();
//        }
//
//        if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.LAST30DAYS.getKey())) {
//            this.fromDate = LocalDateTime.now().minusMonths(1);
//            this.toDate = LocalDateTime.now();
//        }
//
//        if (day.toUpperCase().contains(TimePeriod.TimePeriodValues.THISYEAR.getKey())) {
//            this.fromDate = LocalDateTime.now().minusYears(1);
//            this.toDate = LocalDateTime.now();
//        }
//    }
//
//}




package com.gmail.moeez.spring.ui.views;


import com.gmail.moeez.spring.Backend.Models.graphModels.RecruitmentDashboardGraph;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.components.graphs.charts_graphs.GradientRadialChart;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Right;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.*;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.router.*;
import com.vaadin.flow.shared.Registration;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Route(value = "", layout = MainLayout.class)
@ParentLayout(value = MainLayout.class)
public class Home extends ViewFrame { 		//		implements BeforeEnterObserver
    private MyLogger Logger = MyLogger.getLogger(Home.class);
    private Double AgentRegistrations;
    private Double TotalRegistrations;

    @Autowired
    private CMSCustomerImplementation cmsCustomerImplementation;

    @Autowired
    private MWCustomerImplementation mwCustomerImplementation;

    private Registration registration;
    private  Double value = 0.0;
    private RecruitmentDashboardGraph combinedDashboardGraph;
    public Home() {
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        UI.getCurrent().getPage().setTitle(getTranslation("main.HomePage"));

        try {

            Logger.info("Home Page started..");
            super.onAttach(attachEvent);

            if(registration==null) {
                this.combinedDashboardGraph = createDashboardData();
                setViewContent(createContent());

            }


            attachEvent.getUI().setPollInterval(10000);

            registration = attachEvent.getUI().addPollListener( Event -> {
                this.combinedDashboardGraph = createDashboardData();
                setValue(this.combinedDashboardGraph.getApplication());
                setViewContent(createContent());

            });





        }catch(Exception e){
            Logger.error("Error in making view(Home) \n", e.toString());
        }
    }



    private FlexBoxLayout createHeader(VaadinIcon icon, String title) {
        FlexBoxLayout header = new FlexBoxLayout(
                UIUtils.createIcon(IconSize.M, TextColor.TERTIARY, icon),
                UIUtils.createH3Label(title));
        header.setAlignItems(FlexComponent.Alignment.CENTER);
        header.setMargin(Bottom.L, Horizontal.RESPONSIVE_L);
        header.setSpacing(Right.L);
        return header;
    }

    private Component createContent() {

        FlexBoxLayout content = new FlexBoxLayout(
                createHeader(VaadinIcon.CALENDAR,getTranslation("HomePage.CustomerLogin")),
                createSuccesfulFailedGraphSection()
        );
        content.setFlexDirection(FlexDirection.COLUMN);
        content.setMargin(Horizontal.AUTO, Vertical.RESPONSIVE_L);
        content.setMaxWidth("840px");
        return content;

    }

    private FlexBoxLayout createSuccesfulFailedGraphSection() {

        List<String> successfulColors = new ArrayList<>();
        List<String> failedColors = new ArrayList<>();
        successfulColors.add(0, "#85ef47");
        successfulColors.add(0, "#00bd56");
        failedColors.add(0, "#7c0a02");
        failedColors.add(0, "#b22222");
        failedColors.add(0, "#e25822");


        GradientRadialChart chart2 = new GradientRadialChart(this.combinedDashboardGraph.getAgent(),"Customer Login", "100%", successfulColors);
        UIUtils.setBorderRadius(BorderRadius.S, chart2);
        chart2.setHeight("350px");
        chart2.setWidth("350px");

        Label numberOfAgentRecruitments=null;

        if(registration==null) {

            numberOfAgentRecruitments = new Label(getTranslation("HomePage.CustomerLogin") + " : " + this.combinedDashboardGraph.getApplication());
            numberOfAgentRecruitments.addClassName(LumoStyles.Size.M);
            numberOfAgentRecruitments.addClassName(LumoStyles.Heading.H4);

        }

        else if(registration!=null) {

            numberOfAgentRecruitments = new Label(getTranslation("HomePage.CustomerLogin") + " : " + this.getValue());
            numberOfAgentRecruitments.addClassName(LumoStyles.Size.M);
            numberOfAgentRecruitments.addClassName(LumoStyles.Heading.H4);

        }


        FlexBoxLayout successfulTransactionSection = new FlexBoxLayout(chart2, numberOfAgentRecruitments);
        successfulTransactionSection.addClassName(BoxShadowBorders.BOTTOM);
        successfulTransactionSection.setFlexDirection(FlexDirection.COLUMN);
        successfulTransactionSection.setAlignItems(FlexComponent.Alignment.CENTER);
        successfulTransactionSection.setFlexWrap(FlexWrap.WRAP);
        successfulTransactionSection.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        successfulTransactionSection.setPadding(Vertical.S);

        FlexBoxLayout section = new FlexBoxLayout(successfulTransactionSection);
        section.addClassName(BoxShadowBorders.BOTTOM);
        section.setAlignItems(FlexComponent.Alignment.CENTER);
        section.setFlexWrap(FlexWrap.WRAP);
        section.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        section.setBorderRadius(BorderRadius.M);
        section.setSpacing(Right.L);

        return section;


    }


    //////////////////////////////////////////////////////////////////////////////////////////////////////////



    public RecruitmentDashboardGraph createDashboardData(){

        RecruitmentDashboardGraph recruitmentDashboardGraph = new RecruitmentDashboardGraph();

        try {

            this.TotalRegistrations = new Double(getAgentRegistrations());
            recruitmentDashboardGraph.setApplication(this.TotalRegistrations);

            this.AgentRegistrations = new Double(100);
            recruitmentDashboardGraph.setAgent(this.AgentRegistrations);


        }catch(Exception e){
            Logger.error("Error in registration graphs: \n" + ExceptionUtils.getStackTrace(e));

            return recruitmentDashboardGraph;
        }
        return recruitmentDashboardGraph;
    }



    public Integer getAgentRegistrations(){
        return this.mwCustomerImplementation.countAllCustomerLogin();
    }


    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }
}







