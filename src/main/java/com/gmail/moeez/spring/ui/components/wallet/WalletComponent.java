package com.gmail.moeez.spring.ui.components.wallet;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Horizontal;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.IconSize;
import com.gmail.moeez.spring.ui.util.TextColor;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;

@CssImport("./styles/components/wallet-component.css")
public class WalletComponent extends FlexBoxLayout {

    private String walletType;
    private String walletBalance;
    private String walletStatus;
    private String CLASS_NAME = "wallet-component";

    public Label walletStatusField;
    public Label walletBalanceField;



    public WalletComponent(String walletType, String walletBalance, String walletStatus) {
        this.walletType = walletType;
        this.walletBalance = walletBalance;
        this.walletStatus = walletStatus;

        add(createContent());
    }

    private Component createContent() {

        FlexBoxLayout content = new FlexBoxLayout(
                createHeader(VaadinIcon.WALLET, this.walletType),
                createInfoBody()
        );
        content.setFlexDirection(FlexDirection.COLUMN);
//        content.setFlexWrap(FlexWrap.WRAP);
        content.setMargin(Horizontal.RESPONSIVE_M, Vertical.RESPONSIVE_M);
        content.addClassName(CLASS_NAME);
//        content.setMaxWidth("300px");
//        content.setPadding(Vertical.S, Horizontal.S);
//        content.setPadding(Vertical.S);


//        content.setMaxWidth("200px");
//        content.setMaxHeight("150px");

        content.setWidth("205px");
        content.setHeight("180px");

        return content;

    }

    private FlexBoxLayout createHeader(VaadinIcon icon, String title) {

        FlexBoxLayout header = new FlexBoxLayout(
                UIUtils.createIcon(IconSize.S, TextColor.TERTIARY, icon),
                UIUtils.createH5Label(title));
        header.addClassName(CLASS_NAME + "-header");
//        header.setFlexDirection(FlexDirection.ROW);
        header.setWidthFull();

        return header;
    }

    public FlexBoxLayout createInfoBody() {

        this.walletStatusField = new Label();
        this.walletStatusField.setText("Status: " + getTranslation(EnumCaptions.WalletStatusEnum.valueOfKey(this.walletStatus).getName()));
        this.walletStatusField.setClassName(CLASS_NAME+"-status-field");

        this.walletBalanceField = new Label();
//        this.walletBalanceField.setText("Balance: " + UIUtils.formatAmount(this.walletBalance));
        this.walletBalanceField.setText("Balance: " + (this.walletBalance != null ? UIUtils.formatAmount(this.walletBalance) : ""));
        this.walletBalanceField.setClassName(CLASS_NAME+"-balance-field");

        FlexBoxLayout bodyFlexLayout = new FlexBoxLayout(this.walletStatusField, this.walletBalanceField);
        bodyFlexLayout.setFlexDirection(FlexDirection.COLUMN);
        bodyFlexLayout.addClassName(CLASS_NAME + "-body");
//        bodyFlexLayout.setMargin(Vertical.RESPONSIVE_M);

//        bodyFlexLayout.setPadding(Vertical.XS, Horizontal.S);
        bodyFlexLayout.setPadding(Horizontal.S);

        bodyFlexLayout.setWidth("190px");
        bodyFlexLayout.setHeight("100px");

//        bodyFlexLayout.setFlexDirection(FlexDirection.COLUMN);

        return bodyFlexLayout;
        }

    public String getWalletType() {
        return walletType;
    }

    public void setWalletType(String walletType) {
        this.walletType = walletType;
    }

    public String getWalletBalance() {
        return walletBalance;
    }

    public void setWalletBalance(String walletBalance) {
        this.walletBalance = (  (walletBalance != null && !walletBalance.equals("")) ? UIUtils.formatAmount(walletBalance) : "" );
    }

    public String getWalletStatus() {
        return walletStatus;
    }

    public void setWalletStatus(String walletStatus) {
        this.walletStatus = walletStatus;
    }

    public String appendWalletStatus(String walletStatus) {
        return "Status: " + getTranslation(EnumCaptions.WalletStatusEnum.valueOfKey(walletStatus).getName());
    }

    public String appendWalletBalance(String walletBalance) {
        return "Balance: " + ( (walletBalance != null && !walletBalance.equals("")) ? UIUtils.formatAmount(walletBalance) : "");
    }
}
