package com.gmail.moeez.spring.ui.views.UserManagement.Roles;


import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel.RoleAddEditComponent;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawerHeader;
import com.gmail.moeez.spring.ui.components.navigation.bar.AppBar;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.gmail.moeez.spring.ui.util.css.Overflow;
import com.gmail.moeez.spring.ui.views.Home;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.gmail.moeez.spring.ui.views.SplitViewFrame;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.KeyNotifier;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;

//import org.vaadin.klaudeta.PaginatedGrid;

@Route(value="userrolesform", layout = MainLayout.class)
public class UserRolesForm extends SplitViewFrame implements BeforeEnterObserver, KeyNotifier {
    protected MyLogger Logger = MyLogger.getLogger(UserRolesForm.class);
    private DetailsDrawer detailsDrawer;
    private DetailsDrawerHeader detailsDrawerHeader;
    private Role role;
    private Class previousPageClass;


    @Autowired
    private RoleRepositoryImplementation roleRepositoryImplementation;


    public UserRolesForm(RoleRepositoryImplementation roleRepositoryImplementation) {
        this.roleRepositoryImplementation = roleRepositoryImplementation;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        if(!(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_CREATE) || UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_EDIT))){
            beforeEnterEvent.forwardTo(Home.class);
            Notification.show(getTranslation("main.Permissiondenied"), 30000,Notification.Position.BOTTOM_END);
        }

//        SpringVaadinSession.getCurrent().setAttribute("PreviousPage", null);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        try {
            this.previousPageClass = (Class)SpringVaadinSession.getCurrent().getAttribute("PreviousPage");
            this.role = (Role)SpringVaadinSession.getCurrent().getAttribute("Role");

            super.onAttach(attachEvent);
            initAppBar();

            createMainInstructions();

        }catch(Exception e){
            Logger.error("Error in attaching view: \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private AppBar initAppBar() {
        AppBar appBar = MainLayout.get().getAppBar();
        appBar.setNaviMode(AppBar.NaviMode.CONTEXTUAL);
        appBar.getContextIcon().addClickListener(e -> UI.getCurrent().navigate(this.previousPageClass));
        appBar.getContextIcon().addClassName("header_navigate");
        appBar.setTitle(getTranslation("Role.editRole"));
        return appBar;
    }


    private void createMainInstructions(){
        setViewContent(createContent());
//        setViewDetails(createDetailsDrawer());
    }

    private DetailsDrawer createDetailsDrawer() {
        detailsDrawer = new DetailsDrawer(DetailsDrawer.Position.RIGHT);
        detailsDrawerHeader = new DetailsDrawerHeader(getTranslation("TransactionLog.Details"));
        detailsDrawerHeader.addCloseListener(buttonClickEvent -> {
            detailsDrawer.hide();
        } );

        detailsDrawer.setHeader(detailsDrawerHeader);
        detailsDrawer.setFlexWrap(FlexWrap.WRAP);
        detailsDrawer.setOverflow(Overflow.AUTO);
        return detailsDrawer;
    };

//    private void showDetails(CMSCustomer cmsCustomer) {
//        if(cmsCustomer != null) {
////        Make detail drawer object
//            detailsDrawer.setContent(new CMSCustomerSliderDetails(cmsCustomer));
//            detailsDrawer.show();
//        }
//    }

    private Component createContent(){
        return new RoleAddEditComponent(this.roleRepositoryImplementation, this.role,null);
    }

}