package com.gmail.moeez.spring.ui.components.DialogBasic;
/// Added by hiba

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
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.LocalDateTime;

@Route("dialog-basic-maker")
public class DialogBasicMaker extends Div {
//    private MyLogger Logger = MyLogger.getLogger(DialogBasicMaker.class);
//    private Notification notification = new Notification();
//    private CMSAgentReleasedCommissionImplementation cmsAgentReleasedCommissionImplementation;
//    private UserRepositoryImplementation userRepositoryImplementation;
//    private PaginatedGrid<CMSAgentReleasedCommissionWallet> grid;
//    private AgentReleasedCommissionWalletHistoryImplementation agentReleasedCommissionWalletHistoryImplementation;
//
//    public int amount,makerAmount;
//    private Button button;
//    public DialogBasicMaker(CMSAgentReleasedCommissionWallet entity, CMSAgentReleasedCommissionImplementation cmsAgentReleasedCommissionImplementation, PaginatedGrid<CMSAgentReleasedCommissionWallet> grid,AgentReleasedCommissionWalletHistoryImplementation agentReleasedCommissionWalletHistoryImplementation,Button button) {
//
//        this.cmsAgentReleasedCommissionImplementation = cmsAgentReleasedCommissionImplementation;
//        this.grid = grid;
//        this.agentReleasedCommissionWalletHistoryImplementation=agentReleasedCommissionWalletHistoryImplementation;
//        this.button=button;
//        Dialog dialog = new Dialog();
//        dialog.getElement().setAttribute("aria-label", "Maker Amount");
//
//        VerticalLayout dialogLayout = createDialogLayout(dialog, entity, grid);
//        dialog.add(dialogLayout);
//
//        dialog.setCloseOnEsc(true);
//        dialog.setCloseOnOutsideClick(false);
//        dialog.setMinWidth("300px");
//
//        dialog.open();
//    }
//
//    private VerticalLayout createDialogLayout(Dialog dialog, CMSAgentReleasedCommissionWallet entity, PaginatedGrid<CMSAgentReleasedCommissionWallet> grid) {
//        H2 headline = new H2("Maker Amount");
//        headline.getStyle().set("margin", "var(--lumo-space-m) 0 0 0")
//                .set("font-size", "1.5em").set("font-weight", "bold");
//
////        TextField Maker_Amount = new TextField();
////        Maker_Amount.setLabel("Maker Amount");
////        Maker_Amount.setPlaceholder("Maker Amount");
//
//        TextField Maker_Amount = new TextField("Amount*", entity.getAvailableBalance() != null ? UIUtils.formatAmount(entity.getAvailableBalance()) : "NA","Amount");
//
//
//
//        Label error = new Label("Enter value as x.xx");
//        error.setVisible(false);
//
//        error.getStyle().set("font-weight", "light");
//        error.getStyle().set("color","red");
//
//        TextArea comments = new TextArea();
//        comments.setLabel("Comments");
//        comments.setMaxLength(250);
//        comments.setValueChangeMode(ValueChangeMode.EAGER);
//        comments.setPlaceholder("Comments");
//        comments.setPrefixComponent(new Icon(VaadinIcon.TEXT_INPUT));
//
//
//        VerticalLayout fieldLayout = new VerticalLayout(Maker_Amount,error,comments);
//        fieldLayout.setSpacing(false);
//        fieldLayout.setPadding(false);
//        fieldLayout.setAlignItems(FlexComponent.Alignment.STRETCH);
//
//
//
//        Button save = UIUtils.createPrimaryButton(getTranslation("main.save"));
//        save.addClassName("custom-primary-button");
//
//        Button cancel = UIUtils.createPrimaryButton(getTranslation("main.cancel"));
//        cancel.addClassName("custom-secondary-button");
//
//
//
//        save.addClickListener(e -> {
//            try {
//                Logger.info("The save button is pressed ");
//                error.setVisible(false);
//                if (Maker_Amount.isEmpty()){
//                    error.setVisible(true);
//                    Logger.info("The amount is wrong...");
//                }
//
//                else if (checkamount(Maker_Amount.getValue())==0 ||!Maker_Amount.getValue().contains(".") ){
//                    error.setVisible(true);
//                    Logger.info("The amount is wrong...");
//
//                }
//
//
//
////                Logger.info("The entity "+entity.getAvailableBalance());
////                int amount = Integer.parseInt( entity.getAvailableBalance());
////                Logger.info("Available Balance " + amount);
////                int  makerAmount= Integer.parseInt( Maker_Amount.getValue());
////                Logger.info("Maker Amount " + makerAmount);
//                else  if(Integer.parseInt(checkamount(Maker_Amount.getValue()).toString()) > Integer.parseInt( entity.getAvailableBalance())){
//                    Logger.info("The entity "+entity.getAvailableBalance());
//                int amount = Integer.parseInt( entity.getAvailableBalance());
//                Logger.info("Available Balance " + amount);
//                int  makerAmount= Integer.parseInt(checkamount(Maker_Amount.getValue()).toString());
//                Logger.info("Maker Amount " + makerAmount);
//
//                      Logger.info("You have input greater amount than available balance");
//
//                      presentUnsucessfulNotification("main.message");
//
//                }
//
//
//
//
//                  else{
//
//
//
//                      entity.setMaker("1");
//                      entity.setMaker_amount(checkamount(Maker_Amount.getValue()).toString());
//                      entity.setComments(comments.getValue());
//                      this.cmsAgentReleasedCommissionImplementation.savemaker(entity);
//                      Logger.info("The amount saved ..");
//                      AgentReleasedCommissionWalletHistory historyentity= new AgentReleasedCommissionWalletHistory();
//                      historyentity.setMakerusername( ((User) SpringVaadinSession.getCurrent().getAttribute("User")).getUsername());
//                      historyentity.setMakedate(LocalDateTime.now());
//                      historyentity.setAgentid(entity.getCmsCustomer().getCustomerId());
//                      historyentity.setAgentwallet(entity.getAccountNumber());
//                      historyentity.setAgentmobilenumber(entity.getCmsCustomer().getMobileNumber());
//                      historyentity.setCurrency(entity.getCurrency());
//                      historyentity.setMakerreason(comments.getValue());
//                      historyentity.setMaker_amount(checkamount(Maker_Amount.getValue()).toString());
//                      this.agentReleasedCommissionWalletHistoryImplementation.save(historyentity);
//                      Logger.info("The History Added...");
//
//
//                      dialog.close();
//                  }
//
//                  button.setEnabled(true);
//
//            }catch(Exception ex){
//                this.Logger.error("Error save/Update: \n" + ExceptionUtils.getStackTrace(ex));
//            }
//
//            finally {
//                grid.refreshPaginator();
//            }
//        });
//
//        cancel.addClickListener(e ->{
//            dialog.close();
//            button.setEnabled(true);
//        });
//
//        HorizontalLayout buttonLayout = new HorizontalLayout(save, cancel);
//        buttonLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
//
//        VerticalLayout dialogLayout = new VerticalLayout(headline, fieldLayout, buttonLayout);
//        dialogLayout.setPadding(false);
//        dialogLayout.setAlignItems(FlexComponent.Alignment.STRETCH);
//        dialogLayout.getStyle().set("width", "300px").set("max-width", "100%");
//
//        return dialogLayout;
//    }
//
//    private void presentUnsucessfulNotification(Exception message){
//       // Notification notification = new Notification();
//        notification.setPosition(Notification.Position.BOTTOM_END);
//        notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
//        notification.setDuration(10000);
//        notification.setText("Error: " + message.getCause());
//        notification.setOpened(true);
//    }
//
//    private void presentUnsucessfulNotification(String message){
//       // Notification notification = new Notification();
//        notification.setPosition(Notification.Position.BOTTOM_END);
//        notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
//        notification.setDuration(10000);
//        notification.setText("Error: " + getTranslation(message));
//        notification.setOpened(true);
//    }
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

}
