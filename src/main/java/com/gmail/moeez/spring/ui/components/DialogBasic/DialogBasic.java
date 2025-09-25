// Code Added by Affan on 21-NOV-22 for RC API

package com.gmail.moeez.spring.ui.components.DialogBasic;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceDeleteMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceLogRepository;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.DeviceDeleteRepositoryImplementation;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.DeviceDeleteRepositoryImplementation;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.grid.Grid;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.MWCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.DeviceBindLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.MZGrid.PaginatedGrid;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;
import java.util.List;

@Route("dialog-basic")
public class DialogBasic extends Div {
    private MyLogger Logger = MyLogger.getLogger(DialogBasic.class);
    private Notification notification = new Notification();
    private MWCustomerImplementation mwCustomerImplementation;
    private DeviceBindLogImplementation deviceBindLogImplementation;
    private DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation;
    private DeviceDeleteMakerCheckerHistory isInChecker;
    private MWCustDeviceLog mwCustDeviceLog;
    private MWCustDeviceLogRepository mwCustDeviceLogRepository;
    private UserRepositoryImplementation userRepositoryImplementation;
    private PaginatedGrid<MWCustomerSearchEntity> grid;
    private DeviceDeleteMakerCheckerHistory deviceDeleteMakerCheckerHistory;
    private List<MWCustDeviceBindLog> myList;
    private Button closeDialog = UIUtils.createTertiaryInlineButton(VaadinIcon.CLOSE);
    private Button button;


    public DialogBasic(MWCustomerSearchEntity entity, MWCustomerImplementation mwCustomerImplementation, PaginatedGrid<MWCustomerSearchEntity> grid, DeviceBindLogImplementation deviceBindLogImplementation , DeviceDeleteRepositoryImplementation deviceDeleteRepositoryImplementation, Button button, MWCustDeviceLogRepository mwCustDeviceLogRepository) {

        this.mwCustomerImplementation = mwCustomerImplementation;
        this.mwCustDeviceLogRepository = mwCustDeviceLogRepository;
        this.deviceBindLogImplementation=deviceBindLogImplementation;
        this.deviceDeleteRepositoryImplementation=deviceDeleteRepositoryImplementation;



        this.button=button;


        this.grid = grid;
        Dialog dialog = new Dialog();
//        dialog.setCloseOnEsc(true);
//        dialog.setCloseOnOutsideClick(true);


        dialog.getElement().setAttribute("aria-label", "Delete Devices");

        VerticalLayout dialogLayout = createDialogLayout(dialog, entity,grid);
        dialogLayout.setHorizontalComponentAlignment(FlexComponent.Alignment.START, this.closeDialog);

        dialog.add(dialogLayout);
        dialog.setCloseOnEsc(true);
        dialog.setCloseOnOutsideClick(false);
        dialog.setMinWidth("300px");

        UIUtils.setTextColor("rgb(192, 38, 33)", this.closeDialog);
        UIUtils.setBorderRadius(BorderRadius.M, this.closeDialog);
        this.closeDialog.setHeight("2px");
        this.closeDialog.setWidth("2px");
        this.closeDialog.getStyle().set("margin","5px");
        this.closeDialog.addClickListener(event -> {
            dialog.close();
        });


        dialog.open();
    }

    private VerticalLayout createDialogLayout(Dialog dialog, MWCustomerSearchEntity entity,PaginatedGrid<MWCustomerSearchEntity> grid) {
        H2 headline = new H2("Delete Devices");
        headline.getStyle().set("margin", "var(--lumo-space-m) 0 0 0")
                .set("font-size", "1.5em").set("font-weight", "bold");
//        this.myList = this.deviceBindLogImplementation.getDeviceLogsByMobileNumber(entity.getMobileNumber());
        System.out.println("listtttt" + this.myList);

        // Retrieve the list
        List<MWCustDeviceBindLog> myList = getMyList(entity);
        System.out.println("myList : " + myList);

        for (MWCustDeviceBindLog log : myList) {
            Logger.info("MWCustDeviceBindLog entry: " + log.toString());
        }
//        System.out.println("listtttt" + this.myList);
        Grid<MWCustDeviceBindLog> logGrid = new Grid<>();
        logGrid.addColumn(MWCustDeviceBindLog::getId).setHeader("ID");

        logGrid.addColumn(log -> log.getDeviceId().getDeviceId()).setHeader("Device ID");
        logGrid.addColumn(log -> log.getDeviceId().getDeviceModel()).setHeader("Model");
        logGrid.addColumn(MWCustDeviceBindLog::getStatus).setHeader("Status");
        logGrid.addColumn(new ComponentRenderer<>(log -> showDeleteIcon(dialog, log))).setHeader("Delete");
//        logGrid.addColumn(new ComponentRenderer<>(this::showDeleteIcon)).setHeader("Delete");
//        Grid.Column myDeviceBind = this.grid.addColumn(new ComponentRenderer<>(this::showDeviceIcon));

        logGrid.setItems(myList);
        Button cancelButton = new Button("Cancel");
        cancelButton.addClassName("custom-secondary-button");

        cancelButton.addClickListener(e->{
            dialog.close();
            button.setEnabled(true);

        });
        // Add the grid to the layout
//        add(grid);
//1

        VerticalLayout dialogLayout = new VerticalLayout(headline,logGrid,cancelButton);
        dialogLayout.setPadding(false);
        dialogLayout.setAlignItems(FlexComponent.Alignment.STRETCH);
        dialogLayout.getStyle().set("width", "600px").set("max-width", "100%").set("height","100%");

        return dialogLayout;
    }

    private Component showDeleteIcon(Dialog dialog,MWCustDeviceBindLog entity){

        Button button = UIUtils.createTertiaryInlineButton(VaadinIcon.MINUS_CIRCLE_O);
        UIUtils.setTextColor("var(--default-primary-color)", button);

        button.addClickListener(event -> {

//            delete(entity);
            Logger.info("before: "+this.isInChecker + entity.getCustomerId().getId().toString() +entity.getDeviceId().getId() );
//            this.mwCustDeviceLogRepository(entity.getDeviceId().getId());
            this.mwCustDeviceLog=this.deviceDeleteRepositoryImplementation.findByDevice(entity.getDeviceId().getId());
            Logger.info("id: "+this.mwCustDeviceLog.getId());
            this.isInChecker = this.deviceDeleteRepositoryImplementation.findByDeviceId(entity.getCustomerId().getId().toString(),this.mwCustDeviceLog);
            Logger.info("after: " +this.isInChecker + entity.getId().toString() +entity.getDeviceId() );
            DeviceDeleteMakerCheckerHistory history = new DeviceDeleteMakerCheckerHistory();
            history.setMaker_id("1");
            history.setMake_time(LocalDateTime.now());
            history.setMobileNo(entity.getCustomerId().getMobileNumber());
            history.setDeviceId(entity.getDeviceId());
            history.setMakerusername(((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
            history.setCustomerID(entity.getCustomerId().getId().toString());

            if (this.isInChecker == null){
                this.deviceDeleteRepositoryImplementation.save(history);
                presentSuccessfulNotification("Delete request sent successfully "  + "\n");

            }
            else {
                presentSuccessfulNotification("Already in checker"  + "\n");

            }

//            this.deviceBindLogImplementation.deletebyId(entity);

//            presentSuccessfulNotification();
//            Logger.info("Delete Successful with id: " + entity.getId());
//            Logger.info("The My Devices Started \n");
            dialog.close();

//                MWCustomerImplementation mwCustomerImplementation, DeviceBindLogImplementation deviceBindLogImplementation


        });
        return button;

    }

    private List<MWCustDeviceBindLog> getMyList(MWCustomerSearchEntity entity) {
        // Retrieve the list from your implementation
        // For example:
        System.out.println("no: of devices "+ deviceBindLogImplementation.countDevice(entity));

        Logger.info("entity "+entity.getMobileNumber());
        return deviceBindLogImplementation.getDeviceLogsByMobileNumber(entity);
    }

    private void presentSuccessfulNotification(String message){
        Notification notification = new Notification();
        notification.setPosition(Notification.Position.BOTTOM_START);
        notification.addThemeVariants(NotificationVariant.LUMO_CONTRAST);
        notification.setDuration(10000);
        notification.setText((message));
        notification.setOpened(true);
    }

//
//    private Integer checkamount(String amount) {
//        if (amount.contains(".")) {
//            amount = amount.replace(".", "");
//
//
//            if (amount.contains(",")) {
//                amount = amount.replace(",", "");
//            }
//
//
//        }
//        Logger.info("The amount in checkamount " +Integer.parseInt(amount));
//        return Integer.parseInt(amount);
//    }
//
//    private void presentUnsucessfulNotification(String message){
//        // Notification notification = new Notification();
//        notification.setPosition(Notification.Position.BOTTOM_END);
//        notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
//        notification.setDuration(10000);
//        notification.setText("Error: " + getTranslation(message));
//        notification.setOpened(true);
//    }
}
