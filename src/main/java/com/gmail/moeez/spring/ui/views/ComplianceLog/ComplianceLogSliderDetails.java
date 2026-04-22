package com.gmail.moeez.spring.ui.views.ComplianceLog;


import com.gmail.moeez.spring.Backend.Models.ComplianceLog;
import com.gmail.moeez.spring.Backend.Models.User.UserAction;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.SecurityLogImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.router.Route;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

@CssImport("./styles/components/details-drawer.css")
public class ComplianceLogSliderDetails extends Div {
    private Notification notification = new Notification();
    protected MyLogger Logger = MyLogger.getLogger(ComplianceLogSliderDetails.class);


    public ComplianceLogSliderDetails(ComplianceLog complianceLog) {
        try {
            add(createDivSection(complianceLog));
        }catch(Exception e){
            Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(ComplianceLog complianceLog){
        Div div = new Div();
//		div.addClassName("wrap_elements");

        CustomListItem txnRefNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getTxnRefNumber()),  getTranslation("ComplianceLog.txnRefNumber"));
        txnRefNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        txnRefNumber.getContent().setSpacing(Bottom.XS);
        txnRefNumber.getContent().setFlexWrap(FlexWrap.WRAP);
//		div.add(txnRefNumber);





        CustomListItem rrn = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getRrn()),  getTranslation("ComplianceLog.rrn"));
        rrn.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        rrn.getContent().setSpacing(Bottom.XS);
        div.add(rrn);

        CustomListItem serviceNameItem = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_USER),
                textGenerator(complianceLog.getServiceName()), getTranslation("ComplianceLog.serviceName"));
        serviceNameItem.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        serviceNameItem.getContent().setSpacing(Bottom.XS);
        serviceNameItem.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(serviceNameItem);

        CustomListItem origDataElement = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getOrigDataElement()),  getTranslation("ComplianceLog.origDataElement"));
        origDataElement.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        origDataElement.getContent().setSpacing(Bottom.XS);
        div.add(origDataElement);

        CustomListItem stan = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getStan() != null ? textGenerator(complianceLog.getStan()) : "NA",  getTranslation("ComplianceLog.stan"));
        stan.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        stan.getContent().setSpacing(Bottom.XS);
        div.add(stan);

        CustomListItem channel = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getChannel() != null
                        ? complianceLog.getChannel().getChannelName()
                        : "NA"
                , getTranslation("ComplianceLog.channel")
        );
        channel.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        channel.getContent().setSpacing(Bottom.XS);
        div.add(channel);

        CustomListItem apiName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(complianceLog.getApiName()),  getTranslation("ComplianceLog.apiName"));
        apiName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        apiName.getContent().setSpacing(Bottom.XS);
        div.add(apiName);

        CustomListItem billerName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(complianceLog.getBillerName()),  getTranslation("ComplianceLog.biller"));
        billerName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        billerName.getContent().setSpacing(Bottom.XS);
        div.add(billerName);

        CustomListItem tranDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getTranDateTime() != null ?
//						UIUtils.formatStringDate(complianceLog.getTranDateTime()).toString()
//						UIUtils.getLocalDateTimeFromPlainDateFormat(complianceLog.getTranDateTime()).format(DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en")))
                        UIUtils.getLocalDateTimeString(complianceLog.getTranDateTime())
                        : "NA"
                , getTranslation("ComplianceLog.tranDateTime"));
        tranDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        tranDateTime.getContent().setSpacing(Bottom.XS);
        div.add(tranDateTime);

        CustomListItem tranCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                complianceLog.getTranCurrency() != null ? checkIfUSDOrCDF(complianceLog.getTranCurrency()) : "NA",  getTranslation("ComplianceLog.TranCurrency"));
        tranCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        tranCurrency.getContent().setSpacing(Bottom.XS);
        div.add(tranCurrency);

        CustomListItem amountTran = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                complianceLog.getAmountTran() != null ? UIUtils.formatAmount(complianceLog.getAmountTran()) : "NA",  getTranslation("ComplianceLog.amountTran"));
        amountTran.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        amountTran.getContent().setSpacing(Bottom.XS);
        div.add(amountTran);

        CustomListItem respCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getRespCode() != null ? complianceLog.getRespCode().toString() : "NA",  getTranslation("ComplianceLog.respCode"));
        respCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        respCode.getContent().setSpacing(Bottom.XS);
        div.add(respCode);

        CustomListItem GPSLatitude = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getWebServiceSecurityParameters() != null
                        ? complianceLog.getWebServiceSecurityParameters().getGPSLatitude()
                        : "NA"
                , getTranslation("WebServiceSecurityParameters.GPSLatitude"));
        GPSLatitude.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        GPSLatitude.getContent().setSpacing(Bottom.XS);
        div.add(GPSLatitude);

        CustomListItem GPSLongtitude = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getWebServiceSecurityParameters() != null
                        ? complianceLog.getWebServiceSecurityParameters().getGPSLongtitude()
                        : "NA"
                , getTranslation("WebServiceSecurityParameters.GPSLongtitude"));
        GPSLongtitude.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        GPSLongtitude.getContent().setSpacing(Bottom.XS);
        div.add(GPSLongtitude);


        CustomListItem serviceName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(complianceLog.getServiceName()),  getTranslation("ComplianceLog.serviceName"));
        serviceName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        serviceName.getContent().setSpacing(Bottom.XS);
        div.add(serviceName);

        CustomListItem bankCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBankCode()),  getTranslation("ComplianceLog.bankCode"));
        bankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        bankCode.getContent().setSpacing(Bottom.XS);
        div.add(bankCode);

        CustomListItem bankName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBankName()),  getTranslation("ComplianceLog.bankName"));
        bankName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        bankName.getContent().setSpacing(Bottom.XS);
        div.add(bankName);

        CustomListItem tranAuthID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getTranAuthID()),  getTranslation("ComplianceLog.tranAuthID"));
        tranAuthID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        tranAuthID.getContent().setSpacing(Bottom.XS);
        div.add(tranAuthID);

        CustomListItem accountNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(complianceLog.getAccountNumber()),  getTranslation("ComplianceLog.accountNumber"));
        accountNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accountNumber.getContent().setSpacing(Bottom.XS);
        div.add(accountNumber);

        CustomListItem mobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(complianceLog.getMobileNumber()),  getTranslation("ComplianceLog.mobileNumber"));
        mobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        mobileNumber.getContent().setSpacing(Bottom.XS);
        div.add(mobileNumber);

        CustomListItem destMobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
                textGenerator(complianceLog.getDestMobileNumber()),  getTranslation("ComplianceLog.destMobileNumber"));
        destMobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destMobileNumber.getContent().setSpacing(Bottom.XS);
        div.add(destMobileNumber);

        CustomListItem cnic = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getCnic()),  getTranslation("ComplianceLog.cnic"));
        cnic.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        cnic.getContent().setSpacing(Bottom.XS);
        div.add(cnic);

        CustomListItem srcAccount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getSrcAccount()), getTranslation("ComplianceLog.srcAccount"));
        srcAccount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcAccount.getContent().setSpacing(Bottom.XS);
        div.add(srcAccount);

        CustomListItem srcAccountCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getSrcAccountCode()),  getTranslation("ComplianceLog.srcAccountCode"));
        srcAccountCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcAccountCode.getContent().setSpacing(Bottom.XS);
        div.add(srcAccountCode);

        CustomListItem srcAccCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getSrcAccCurrency()),  getTranslation("ComplianceLog.srcAccCurrency"));
        srcAccCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcAccCurrency.getContent().setSpacing(Bottom.XS);
        div.add(srcAccCurrency);

        CustomListItem destAccount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDestAccount()),  getTranslation("ComplianceLog.destAccount"));
        destAccount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destAccount.getContent().setSpacing(Bottom.XS);
        div.add(destAccount);

        CustomListItem destAccCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDestAccCurrency()),  getTranslation("ComplianceLog.destAccCurrency"));
        destAccCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destAccCurrency.getContent().setSpacing(Bottom.XS);
        div.add(destAccCurrency);

        CustomListItem motherName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getMotherName()),  getTranslation("ComplianceLog.motherName"));
        motherName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        motherName.getContent().setSpacing(Bottom.XS);
        div.add(motherName);

        CustomListItem dOB = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getdOB()),  getTranslation("ComplianceLog.dOB"));
        dOB.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        dOB.getContent().setSpacing(Bottom.XS);
        div.add(dOB);

        CustomListItem walletCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getWalletCurrency()),  getTranslation("ComplianceLog.walletCurrency"));
        walletCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        walletCurrency.getContent().setSpacing(Bottom.XS);
        div.add(walletCurrency);

        CustomListItem srcSettleAcc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getSrcSettleAcc()),  getTranslation("ComplianceLog.srcSettleAcc"));
        srcSettleAcc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcSettleAcc.getContent().setSpacing(Bottom.XS);
        div.add(srcSettleAcc);

        CustomListItem destSettleAcc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDestSettleAcc()),  getTranslation("ComplianceLog.destSettleAcc"));
        destSettleAcc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destSettleAcc.getContent().setSpacing(Bottom.XS);
        div.add(destSettleAcc);

        CustomListItem accCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAccCurrency()),  getTranslation("ComplianceLog.accCurrency"));
        accCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accCurrency.getContent().setSpacing(Bottom.XS);
        div.add(accCurrency);

        CustomListItem walletAcc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getWalletAcc()),  getTranslation("ComplianceLog.walletAcc"));
        walletAcc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        walletAcc.getContent().setSpacing(Bottom.XS);
        div.add(walletAcc);

        CustomListItem placeOB = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getPlaceOB()),  getTranslation("ComplianceLog.placeOB"));
        placeOB.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        placeOB.getContent().setSpacing(Bottom.XS);
        div.add(placeOB);

        CustomListItem province = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getProvince()),  getTranslation("ComplianceLog.province"));
        province.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        province.getContent().setSpacing(Bottom.XS);
        div.add(province);

        CustomListItem telecomSP = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getTelecomSP()),  getTranslation("ComplianceLog.telecomSP"));
        telecomSP.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        telecomSP.getContent().setSpacing(Bottom.XS);
        div.add(telecomSP);

        CustomListItem fatherName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getFatherName()),  getTranslation("ComplianceLog.fatherName"));
        fatherName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        fatherName.getContent().setSpacing(Bottom.XS);
        div.add(fatherName);

        CustomListItem destBankCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDestBankCode()),  getTranslation("ComplianceLog.destBankCode"));
        destBankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destBankCode.getContent().setSpacing(Bottom.XS);
        div.add(destBankCode);

        CustomListItem srcAmountCharge = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getSrcAmountCharge() != null
                        ? UIUtils.formatAmount(complianceLog.getSrcAmountCharge())
                        : "NA"
                , getTranslation("ComplianceLog.srcAmountCharge"));
        srcAmountCharge.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcAmountCharge.getContent().setSpacing(Bottom.XS);
        div.add(srcAmountCharge);

        CustomListItem destAmountCharge = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getDestAmountCharge() != null
                        ? UIUtils.formatAmount(complianceLog.getDestAmountCharge())
                        : "NA"
                , getTranslation("ComplianceLog.destAmountCharge"));
        destAmountCharge.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destAmountCharge.getContent().setSpacing(Bottom.XS);
        div.add(destAmountCharge);

        CustomListItem accCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAccCode()),  getTranslation("ComplianceLog.accCode"));
        accCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accCode.getContent().setSpacing(Bottom.XS);
        div.add(accCode);

        CustomListItem atmID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAtmID()),  getTranslation("ComplianceLog.atmID"));
        atmID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        atmID.getContent().setSpacing(Bottom.XS);
        div.add(atmID);

        CustomListItem custName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getCustName()),  getTranslation("ComplianceLog.custName"));
        custName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        custName.getContent().setSpacing(Bottom.XS);
        div.add(custName);

        CustomListItem fileRefNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getRefNum()),  getTranslation("ComplianceLog.fileRefNumber"));
        fileRefNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        fileRefNumber.getContent().setSpacing(Bottom.XS);
        fileRefNumber.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(fileRefNumber);

        CustomListItem coreBankCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getCoreBankCode()),  getTranslation("ComplianceLog.coreBankCode"));
        coreBankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        coreBankCode.getContent().setSpacing(Bottom.XS);
        div.add(coreBankCode);

        CustomListItem coreAccount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getCoreAccount()),  getTranslation("ComplianceLog.coreAccount"));
        coreAccount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        coreAccount.getContent().setSpacing(Bottom.XS);
        div.add(coreAccount);

        CustomListItem coreAccCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getCoreAccCurrency()),  getTranslation("ComplianceLog.coreAccCurrency"));
        coreAccCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        coreAccCurrency.getContent().setSpacing(Bottom.XS);
        div.add(coreAccCurrency);

        CustomListItem enableFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getEnableFlag()),  getTranslation("ComplianceLog.enableFlag"));
        enableFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        enableFlag.getContent().setSpacing(Bottom.XS);
        div.add(enableFlag);

        CustomListItem merchantID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getMerchantID()),  getTranslation("ComplianceLog.merchantID"));
        merchantID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        merchantID.getContent().setSpacing(Bottom.XS);
        div.add(merchantID);

        CustomListItem dailyLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDailyLimit()),  getTranslation("ComplianceLog.dailyLimit"));
        dailyLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        dailyLimit.getContent().setSpacing(Bottom.XS);
        div.add(dailyLimit);

        CustomListItem monthlyLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getMonthlyLimit()),  getTranslation("ComplianceLog.monthlyLimit"));
        monthlyLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        monthlyLimit.getContent().setSpacing(Bottom.XS);
        div.add(monthlyLimit);

        CustomListItem yearlyLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getYearlyLimit()),  getTranslation("ComplianceLog.yearlyLimit"));
        yearlyLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        yearlyLimit.getContent().setSpacing(Bottom.XS);
        div.add(yearlyLimit);

        CustomListItem status = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getStatus()),  getTranslation("ComplianceLog.status"));
        status.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        status.getContent().setSpacing(Bottom.XS);
        div.add(status);

        CustomListItem allowed = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAllowed()),  getTranslation("ComplianceLog.allowed"));
        allowed.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        allowed.getContent().setSpacing(Bottom.XS);
        div.add(allowed);

        CustomListItem deleteType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDeleteType()),  getTranslation("ComplianceLog.deleteType"));
        deleteType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        deleteType.getContent().setSpacing(Bottom.XS);
        div.add(deleteType);

        CustomListItem comments = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getComments()),  getTranslation("ComplianceLog.comments"));
        comments.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        comments.getContent().setSpacing(Bottom.XS);
        div.add(comments);

//     CustomListItem accID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//           textGenerator(complianceLog.getAccID()),  getTranslation("ComplianceLog.accID"));
//     accID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//     accID.getContent().setSpacing(Bottom.XS);
//     accID.getContent().setFlexWrap(FlexWrap.WRAP);
//     div.add(accID);

        CustomListItem accAlias = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAccAlias()),  getTranslation("ComplianceLog.accAlias"));
        accAlias.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accAlias.getContent().setSpacing(Bottom.XS);
        div.add(accAlias);

        CustomListItem isPrimary = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getIsPrimary()),  getTranslation("ComplianceLog.isPrimary"));
        isPrimary.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isPrimary.getContent().setSpacing(Bottom.XS);
        div.add(isPrimary);

        CustomListItem availLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAvailLimit()),  getTranslation("ComplianceLog.availLimit"));
        availLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        availLimit.getContent().setSpacing(Bottom.XS);
        div.add(availLimit);

        CustomListItem availLimitFreq = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAvailLimitFreq()),  getTranslation("ComplianceLog.availLimitFreq"));
        availLimitFreq.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        availLimitFreq.getContent().setSpacing(Bottom.XS);
        div.add(availLimitFreq);

        CustomListItem accLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAccLimit()),  getTranslation("ComplianceLog.accLimit"));
        accLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accLimit.getContent().setSpacing(Bottom.XS);
        div.add(accLimit);

        CustomListItem accBalance = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAccBalance()),  getTranslation("ComplianceLog.accBalance"));
        accBalance.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accBalance.getContent().setSpacing(Bottom.XS);
        div.add(accBalance);

        CustomListItem state = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getState()),  getTranslation("ComplianceLog.state"));
        state.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        state.getContent().setSpacing(Bottom.XS);
        div.add(state);

        CustomListItem address = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAddress()),  getTranslation("ComplianceLog.address"));
        address.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        address.getContent().setSpacing(Bottom.XS);
        div.add(address);

        CustomListItem city = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getCity()),  getTranslation("ComplianceLog.city"));
        city.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        city.getContent().setSpacing(Bottom.XS);
        div.add(city);

        CustomListItem country = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getCountry()),  getTranslation("ComplianceLog.country"));
        country.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        country.getContent().setSpacing(Bottom.XS);
        div.add(country);

        CustomListItem advanceFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAdvanceFlag()),  getTranslation("ComplianceLog.advanceFlag"));
        advanceFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        advanceFlag.getContent().setSpacing(Bottom.XS);
        div.add(advanceFlag);

        CustomListItem secondaryNum = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getSecondaryNum()),  getTranslation("ComplianceLog.secondaryNum"));
        secondaryNum.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        secondaryNum.getContent().setSpacing(Bottom.XS);
        div.add(secondaryNum);

        CustomListItem activationTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getActivationTime()),  getTranslation("ComplianceLog.activationTime"));
        activationTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        activationTime.getContent().setSpacing(Bottom.XS);
        div.add(activationTime);

        CustomListItem requestTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getRequestTime()),  getTranslation("ComplianceLog.requestTime"));
        requestTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        requestTime.getContent().setSpacing(Bottom.XS);
        div.add(requestTime);

        CustomListItem inOutFilter = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getInOutFilter()),  getTranslation("ComplianceLog.inOutFilter"));
        inOutFilter.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        inOutFilter.getContent().setSpacing(Bottom.XS);
        div.add(inOutFilter);

        CustomListItem typeFilter = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getTypeFilter()),  getTranslation("ComplianceLog.typeFilter"));
        typeFilter.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        typeFilter.getContent().setSpacing(Bottom.XS);
        div.add(typeFilter);

        CustomListItem searchText = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getSearchText()),  getTranslation("ComplianceLog.searchText"));
        searchText.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        searchText.getContent().setSpacing(Bottom.XS);
        div.add(searchText);

//     CustomListItem gpsLatitude = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//           textGenerator(complianceLog.getGpsLatitude()),  getTranslation("ComplianceLog.gpsLatitude"));
//     gpsLatitude.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//     gpsLatitude.getContent().setSpacing(Bottom.XS);
//     div.add(gpsLatitude);
//
//     CustomListItem gpsLongtitude = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//           textGenerator(complianceLog.getGpsLongtitude()),  getTranslation("ComplianceLog.gpsLongtitude"));
//     gpsLongtitude.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//     gpsLongtitude.getContent().setSpacing(Bottom.XS);
//     div.add(gpsLongtitude);

        CustomListItem merchantName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getMerchantName()),  getTranslation("ComplianceLog.merchantName"));
        merchantName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        merchantName.getContent().setSpacing(Bottom.XS);
        div.add(merchantName);

        CustomListItem mercCatID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getMercCatID()),  getTranslation("ComplianceLog.mercCatID"));
        mercCatID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        mercCatID.getContent().setSpacing(Bottom.XS);
        div.add(mercCatID);

        CustomListItem trustedFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getTrustedFlag()),  getTranslation("ComplianceLog.trustedFlag"));
        trustedFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        trustedFlag.getContent().setSpacing(Bottom.XS);
        div.add(trustedFlag);

        CustomListItem phoneNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getPhoneNumber()),  getTranslation("ComplianceLog.phoneNumber"));
        phoneNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        phoneNumber.getContent().setSpacing(Bottom.XS);
        div.add(phoneNumber);

        CustomListItem tranLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getTranLimit() != null
                        ? UIUtils.formatAmount(complianceLog.getTranLimit()) : "NA"
                ,  getTranslation("ComplianceLog.tranLimit")
        );
        tranLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        tranLimit.getContent().setSpacing(Bottom.XS);
        div.add(tranLimit);

        CustomListItem catName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getCatName()),  getTranslation("ComplianceLog.catName"));
        catName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        catName.getContent().setSpacing(Bottom.XS);
        div.add(catName);

        CustomListItem merchantState = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getMerchantState()),  getTranslation("ComplianceLog.merchantState"));
        merchantState.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        merchantState.getContent().setSpacing(Bottom.XS);
        div.add(merchantState);

        CustomListItem merchantEnabled = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getMerchantEnabled()),  getTranslation("ComplianceLog.merchantEnabled"));
        merchantEnabled.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        merchantEnabled.getContent().setSpacing(Bottom.XS);
        div.add(merchantEnabled);

        CustomListItem merchantBlocked = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getMerchantBlocked()),  getTranslation("ComplianceLog.merchantBlocked"));
        merchantBlocked.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        merchantBlocked.getContent().setSpacing(Bottom.XS);
        div.add(merchantBlocked);

        CustomListItem minAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getMinAmount() != null
                        ? UIUtils.formatAmount(complianceLog.getMinAmount()) : "NA"
                ,  getTranslation("ComplianceLog.minAmount")
        );
        minAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        minAmount.getContent().setSpacing(Bottom.XS);
        div.add(minAmount);

        CustomListItem maxAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getMaxAmount() != null
                        ? UIUtils.formatAmount(complianceLog.getMaxAmount()) : "NA"
                ,  getTranslation("ComplianceLog.maxAmount")
        );
        maxAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        maxAmount.getContent().setSpacing(Bottom.XS);
        div.add(maxAmount);

        CustomListItem srcChargeType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getSrcChargeType()),  getTranslation("ComplianceLog.srcChargeType"));
        srcChargeType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcChargeType.getContent().setSpacing(Bottom.XS);
        div.add(srcChargeType);

        CustomListItem destCharge = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getDestCharge() != null
                        ? UIUtils.formatAmount(complianceLog.getDestCharge()) : "NA"
                ,  getTranslation("ComplianceLog.destCharge")
        );
        destCharge.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destCharge.getContent().setSpacing(Bottom.XS);
        div.add(destCharge);

        CustomListItem consumerNum = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getConsumerNum()),  getTranslation("ComplianceLog.consumerNum"));
        consumerNum.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        consumerNum.getContent().setSpacing(Bottom.XS);
        div.add(consumerNum);

        CustomListItem utilCompanyID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getUtilCompanyID()),  getTranslation("ComplianceLog.utilCompanyID"));
        utilCompanyID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        utilCompanyID.getContent().setSpacing(Bottom.XS);
        div.add(utilCompanyID);

        CustomListItem consumerDetail = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getConsumerDetail()),  getTranslation("ComplianceLog.consumerDetail"));
        consumerDetail.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        consumerDetail.getContent().setSpacing(Bottom.XS);
        div.add(consumerDetail);

        CustomListItem billStatus = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBillStatus()),  getTranslation("ComplianceLog.billStatus"));
        billStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        billStatus.getContent().setSpacing(Bottom.XS);
        div.add(billStatus);

        CustomListItem dueDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDueDate()),  getTranslation("ComplianceLog.dueDate"));
        dueDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        dueDate.getContent().setSpacing(Bottom.XS);
        div.add(dueDate);

        CustomListItem amtWithinDueDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAmtWithinDueDate()),  getTranslation("ComplianceLog.amtWithinDueDate"));
        amtWithinDueDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        amtWithinDueDate.getContent().setSpacing(Bottom.XS);
        div.add(amtWithinDueDate);

        CustomListItem amtAfterDueDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAmtAfterDueDate()),  getTranslation("ComplianceLog.amtAfterDueDate"));
        amtAfterDueDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        amtAfterDueDate.getContent().setSpacing(Bottom.XS);
        div.add(amtAfterDueDate);

        CustomListItem billingMonth = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBillingMonth()),  getTranslation("ComplianceLog.billingMonth"));
        billingMonth.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        billingMonth.getContent().setSpacing(Bottom.XS);
        div.add(billingMonth);

        CustomListItem datePaid = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                complianceLog.getDatePaid() != null
//                 ? UIUtils.formatStringDate(complianceLog.getDatePaid())
//                 ? UIUtils.getLocalDateTimeFromPlainDateFormat(complianceLog.getDatePaid()).format(DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en")))
                        ? UIUtils.getLocalDateTimeString(complianceLog.getDatePaid())
                        : "NA"
                ,  getTranslation("ComplianceLog.datePaid"));
        datePaid.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        datePaid.getContent().setSpacing(Bottom.XS);
        div.add(datePaid);

        CustomListItem amtPaid = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAmtPaid()),  getTranslation("ComplianceLog.amtPaid"));
        amtPaid.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        amtPaid.getContent().setSpacing(Bottom.XS);
        div.add(amtPaid);

        CustomListItem destUserName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDestUserName()),  getTranslation("ComplianceLog.destUserName"));
        destUserName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destUserName.getContent().setSpacing(Bottom.XS);
        div.add(destUserName);

        CustomListItem agentID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getAgentID()),  getTranslation("ComplianceLog.agentID"));
        agentID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        agentID.getContent().setSpacing(Bottom.XS);
        div.add(agentID);


        CustomListItem externalId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBillerTxnId()),  getTranslation("ComplianceLog.externalId"));
        externalId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        externalId.getContent().setSpacing(Bottom.XS);
        div.add(externalId);

        CustomListItem externalRespCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBillerRespCode()),  getTranslation("ComplianceLog.externalRespCode"));
        externalRespCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        externalRespCode.getContent().setSpacing(Bottom.XS);
        div.add(externalRespCode);

        CustomListItem externalRespCodeDesc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBillerRespCodeDesc()),  getTranslation("ComplianceLog.externalRespCodeDesc"));
        externalRespCodeDesc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        externalRespCodeDesc.getContent().setSpacing(Bottom.XS);
        div.add(externalRespCodeDesc);

//     CustomListItem refNum = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//           textGenerator(complianceLog.getRefNum()),  getTranslation("ComplianceLog.refNum"));
//     refNum.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//     refNum.getContent().setSpacing(Bottom.XS);
//     div.add(refNum);

        CustomListItem invoiceID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getInvoiceID()),  getTranslation("ComplianceLog.invoiceID"));
        invoiceID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        invoiceID.getContent().setSpacing(Bottom.XS);
        div.add(invoiceID);

        CustomListItem verifiedFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getVerifiedFlag()),  getTranslation("ComplianceLog.verifiedFlag"));
        verifiedFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        verifiedFlag.getContent().setSpacing(Bottom.XS);
        div.add(verifiedFlag);

        CustomListItem startDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//           textGenerator(complianceLog.getStartDate())
                complianceLog.getStartDate() != null ? UIUtils.getLocalDateTimeString(complianceLog.getStartDate()): "NA"
                ,  getTranslation("ComplianceLog.startDate"));
        startDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        startDate.getContent().setSpacing(Bottom.XS);
        div.add(startDate);

        CustomListItem endDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//           textGenerator(complianceLog.getEndDate())
                complianceLog.getEndDate() != null ? UIUtils.getLocalDateTimeString(complianceLog.getEndDate()): "NA"
                ,  getTranslation("ComplianceLog.endDate"));
        endDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        endDate.getContent().setSpacing(Bottom.XS);
        div.add(endDate);

        CustomListItem blockedFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBlockedFlag()),  getTranslation("ComplianceLog.blockedFlag"));
        blockedFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        blockedFlag.getContent().setSpacing(Bottom.XS);
        div.add(blockedFlag);

        CustomListItem bankFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBankFlag()),  getTranslation("ComplianceLog.bankFlag"));
        bankFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        bankFlag.getContent().setSpacing(Bottom.XS);
        div.add(bankFlag);

        CustomListItem creationDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//           textGenerator(complianceLog.getCreationDate())
                complianceLog.getCreationDate() != null ? UIUtils.getLocalDateTimeString(complianceLog.getCreationDate()): "NA"
                ,getTranslation("ComplianceLog.creationDate"));
        creationDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        creationDate.getContent().setSpacing(Bottom.XS);
        div.add(creationDate);

        CustomListItem parentID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getParentID()),  getTranslation("ComplianceLog.parentID"));
        parentID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        parentID.getContent().setSpacing(Bottom.XS);
        div.add(parentID);

        CustomListItem depositAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getDepositAmount()),  getTranslation("ComplianceLog.depositAmount"));
        depositAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        depositAmount.getContent().setSpacing(Bottom.XS);
        div.add(depositAmount);

        CustomListItem bankmnemonic = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
                textGenerator(complianceLog.getBankmnemonic()),  getTranslation("ComplianceLog.bankmnemonic"));
        bankmnemonic.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        bankmnemonic.getContent().setSpacing(Bottom.XS);
//     div.add(bankmnemonic);


        // -------------- New Columns Added by Samreen Koondhar on 7/10/2025 Start (for ComplianceLog) ---------------

/// SRC_AMT
        CustomListItem srcAmt = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.DOLLAR),
                textGenerator(complianceLog.getSrcAmt() != null ? UIUtils.formatAmount(complianceLog.getSrcAmt()) : "NA"), getTranslation("ComplianceLog.srcAmt"));
        srcAmt.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcAmt.getContent().setSpacing(Bottom.XS);
        div.add(srcAmt);

// SRC_CURRENCY
        CustomListItem srcCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY),
                textGenerator(complianceLog.getSrcCurrency() != null ? complianceLog.getSrcCurrency() : "NA"), getTranslation("ComplianceLog.srcCurrency"));
        srcCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcCurrency.getContent().setSpacing(Bottom.XS);
        div.add(srcCurrency);

// RAAST_REQUEST_ID
        CustomListItem raastRequestId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INFO_CIRCLE),
                textGenerator(complianceLog.getRaastRequestId() != null ? complianceLog.getRaastRequestId() : "NA"), getTranslation("ComplianceLog.raastRequestId"));
        raastRequestId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastRequestId.getContent().setSpacing(Bottom.XS);
        div.add(raastRequestId);

// RAAST_RECORD_ID
        CustomListItem raastRecordId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INFO_CIRCLE),
                textGenerator(complianceLog.getRaastRecordId() != null ? complianceLog.getRaastRecordId() : "NA"), getTranslation("ComplianceLog.raastRecordId"));
        raastRecordId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastRecordId.getContent().setSpacing(Bottom.XS);
        div.add(raastRecordId);

// RAAST_MSG_ID
        CustomListItem raastMsgId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INFO_CIRCLE),
                textGenerator(complianceLog.getRaastMsgId() != null ? complianceLog.getRaastMsgId() : "NA"), getTranslation("ComplianceLog.raastMsgId"));
        raastMsgId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastMsgId.getContent().setSpacing(Bottom.XS);
        div.add(raastMsgId);

// RAAST_ID
        CustomListItem raastId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INFO_CIRCLE),
                textGenerator(complianceLog.getRaastId() != null ? complianceLog.getRaastId() : "NA"), getTranslation("ComplianceLog.raastId"));
        raastId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastId.getContent().setSpacing(Bottom.XS);
        div.add(raastId);

// IS_PAYMENT_POSTED
        CustomListItem isPaymentPosted = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CHECK),
                textGenerator(complianceLog.getIsPaymentPosted() != null && complianceLog.getIsPaymentPosted() == 1 ? "Yes" : "No"), getTranslation("ComplianceLog.isPaymentPosted"));
        isPaymentPosted.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isPaymentPosted.getContent().setSpacing(Bottom.XS);
        div.add(isPaymentPosted);

// IS_PAYMENT_STATUS_RECEIVED
        CustomListItem isPaymentStatusReceived = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CHECK_SQUARE_O),
                textGenerator(complianceLog.getIsPaymentStatusReceived() != null && complianceLog.getIsPaymentStatusReceived() == 1 ? "Yes" : "No"), getTranslation("ComplianceLog.isPaymentStatusReceived"));
        isPaymentStatusReceived.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isPaymentStatusReceived.getContent().setSpacing(Bottom.XS);
        div.add(isPaymentStatusReceived);

// IS_PAYMENT_ACCEPTED
        CustomListItem isPaymentAccepted = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CHECK_CIRCLE),
                textGenerator(complianceLog.getIsPaymentAccepted() != null && complianceLog.getIsPaymentAccepted() == 1 ? "Yes" : "No"), getTranslation("ComplianceLog.isPaymentAccepted"));
        isPaymentAccepted.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isPaymentAccepted.getContent().setSpacing(Bottom.XS);
        div.add(isPaymentAccepted);

// IS_PAYMENT_RECEIVED
        CustomListItem isPaymentReceived = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CHECK_SQUARE),
                textGenerator(complianceLog.getIsPaymentReceived() != null && complianceLog.getIsPaymentReceived() == 1 ? "Yes" : "No"), getTranslation("ComplianceLog.isPaymentReceived"));
        isPaymentReceived.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isPaymentReceived.getContent().setSpacing(Bottom.XS);
        div.add(isPaymentReceived);

// IS_PAYMENT_STATUS_SENT
        CustomListItem isPaymentStatusSent = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.PAPERPLANE),
                textGenerator(complianceLog.getIsPaymentStatusSent() != null && complianceLog.getIsPaymentStatusSent() == 1 ? "Yes" : "No"), getTranslation("ComplianceLog.isPaymentStatusSent"));
        isPaymentStatusSent.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isPaymentStatusSent.getContent().setSpacing(Bottom.XS);
        div.add(isPaymentStatusSent);

// PAYMENT_CREDIT_DATE_TIME
        String paymentCreditDateTimeValue = "NA";
        if (complianceLog.getPaymentCreditDateTime() != null) {
            paymentCreditDateTimeValue = java.time.format.DateTimeFormatter.ofPattern("MMM dd, YYYY HH:mm:ss")
                    .withLocale(new Locale("en"))
                    .format(complianceLog.getPaymentCreditDateTime().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime());
        }
        CustomListItem paymentCreditDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR_CLOCK),
                textGenerator(paymentCreditDateTimeValue), getTranslation("ComplianceLog.paymentCreditDateTime"));
        paymentCreditDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        paymentCreditDateTime.getContent().setSpacing(Bottom.XS);
        div.add(paymentCreditDateTime);

// SRC_ACCOUNT_TITLE
        CustomListItem srcAccountTitle = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
                textGenerator(complianceLog.getSrcAccountTitle() != null ? complianceLog.getSrcAccountTitle() : "NA"), getTranslation("ComplianceLog.srcAccountTitle"));
        srcAccountTitle.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcAccountTitle.getContent().setSpacing(Bottom.XS);
        div.add(srcAccountTitle);

// SRC_BANK_CODE
        CustomListItem srcBankCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY),
                textGenerator(complianceLog.getSrcBankCode() != null ? complianceLog.getSrcBankCode() : "NA"), getTranslation("ComplianceLog.srcBankCode"));
        srcBankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        srcBankCode.getContent().setSpacing(Bottom.XS);
        div.add(srcBankCode);

// SERVICER
        CustomListItem servicer = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TOOLS),
                textGenerator(complianceLog.getServicer() != null ? complianceLog.getServicer() : "NA"), getTranslation("ComplianceLog.servicer"));
        servicer.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        servicer.getContent().setSpacing(Bottom.XS);
        div.add(servicer);

// ALIAS_STATUS
        CustomListItem aliasStatus = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TAG),
                textGenerator(complianceLog.getAliasStatus() != null ? complianceLog.getAliasStatus() : "NA"), getTranslation("ComplianceLog.aliasStatus"));
        aliasStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        aliasStatus.getContent().setSpacing(Bottom.XS);
        div.add(aliasStatus);

// ALIAS_EXPIRY
        CustomListItem aliasExpiry = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR_O),
                textGenerator(complianceLog.getAliasExpiry() != null ? complianceLog.getAliasExpiry() : "NA"), getTranslation("ComplianceLog.aliasExpiry"));
        aliasExpiry.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        aliasExpiry.getContent().setSpacing(Bottom.XS);
        div.add(aliasExpiry);

// ALIAS_START_DATE
        CustomListItem aliasStartDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR_USER),
                textGenerator(complianceLog.getAliasStartDate() != null ? complianceLog.getAliasStartDate() : "NA"), getTranslation("ComplianceLog.aliasStartDate"));
        aliasStartDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        aliasStartDate.getContent().setSpacing(Bottom.XS);
        div.add(aliasStartDate);

// ALIAS_VALUE
        CustomListItem aliasValue = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.HASH),
                textGenerator(complianceLog.getAliasValue() != null ? complianceLog.getAliasValue() : "NA"), getTranslation("ComplianceLog.aliasValue"));
        aliasValue.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        aliasValue.getContent().setSpacing(Bottom.XS);
        div.add(aliasValue);

// ALIAS_TYPE
        CustomListItem aliasType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.ALIGN_LEFT),
                textGenerator(complianceLog.getAliasType() != null ? complianceLog.getAliasType() : "NA"), getTranslation("ComplianceLog.aliasType"));
        aliasType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        aliasType.getContent().setSpacing(Bottom.XS);
        div.add(aliasType);

// USER_DOC_VALUE
        CustomListItem userDocValue = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.FILE_TEXT_O),
                textGenerator(complianceLog.getUserDocValue() != null ? complianceLog.getUserDocValue() : "NA"), getTranslation("ComplianceLog.userDocValue"));
        userDocValue.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        userDocValue.getContent().setSpacing(Bottom.XS);
        div.add(userDocValue);

// USER_DOC_TYPE
        CustomListItem userDocType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.FILE_O),
                textGenerator(complianceLog.getUserDocType() != null ? complianceLog.getUserDocType() : "NA"), getTranslation("ComplianceLog.userDocType"));
        userDocType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        userDocType.getContent().setSpacing(Bottom.XS);
        div.add(userDocType);

// ERROR_DESC
        CustomListItem errorDesc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.WARNING),
                textGenerator(complianceLog.getErrorDesc() != null ? complianceLog.getErrorDesc() : "NA"), getTranslation("ComplianceLog.errorDesc"));
        errorDesc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        errorDesc.getContent().setSpacing(Bottom.XS);
        div.add(errorDesc);

// ERROR_CODE
        CustomListItem errorCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.BUG),
                textGenerator(complianceLog.getErrorCode() != null ? complianceLog.getErrorCode() : "NA"), getTranslation("ComplianceLog.errorCode"));
        errorCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        errorCode.getContent().setSpacing(Bottom.XS);
        div.add(errorCode);

// ALIAS_RECORD_ID
        CustomListItem aliasRecordId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.DATABASE),
                textGenerator(complianceLog.getAliasRecordId() != null ? complianceLog.getAliasRecordId() : "NA"), getTranslation("ComplianceLog.aliasRecordId"));
        aliasRecordId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        aliasRecordId.getContent().setSpacing(Bottom.XS);
        div.add(aliasRecordId);

// ACCOUNT_RECORD_ID
        CustomListItem accountRecordId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.DATABASE),
                textGenerator(complianceLog.getAccountRecordId() != null ? complianceLog.getAccountRecordId() : "NA"), getTranslation("ComplianceLog.accountRecordId"));
        accountRecordId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        accountRecordId.getContent().setSpacing(Bottom.XS);
        div.add(accountRecordId);

// SETTLEMENT_DELAY_WALLET
        CustomListItem settlementDelayWallet = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CLOCK),
                textGenerator(complianceLog.getSettlementDelayWallet() != null ? complianceLog.getSettlementDelayWallet() : "NA"), getTranslation("ComplianceLog.settlementDelayWallet"));
        settlementDelayWallet.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        settlementDelayWallet.getContent().setSpacing(Bottom.XS);
        div.add(settlementDelayWallet);

// SRC_CHARGE_TYPE
        CustomListItem SrcChargeType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CREDIT_CARD),
                textGenerator(complianceLog.getSrcChargeType() != null ? complianceLog.getSrcChargeType() : "NA"), getTranslation("ComplianceLog.srcChargeType"));
        SrcChargeType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        SrcChargeType.getContent().setSpacing(Bottom.XS);
        div.add(SrcChargeType);

// SETTLEMENT_DELAY_BANK
        CustomListItem settlementDelayBank = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CLOCK),
                textGenerator(complianceLog.getSettlementDelayBank() != null ? complianceLog.getSettlementDelayBank() : "NA"), getTranslation("ComplianceLog.settlementDelayBank"));
        settlementDelayBank.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        settlementDelayBank.getContent().setSpacing(Bottom.XS);
        div.add(settlementDelayBank);

// MERCHANT_PREFIX
        CustomListItem merchantPrefix = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.SHOP),
                textGenerator(complianceLog.getMerchantPrefix() != null ? complianceLog.getMerchantPrefix() : "NA"), getTranslation("ComplianceLog.merchantPrefix"));
        merchantPrefix.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        merchantPrefix.getContent().setSpacing(Bottom.XS);
        div.add(merchantPrefix);

// IS_REGISTERED
        CustomListItem isRegistered = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER_CHECK),
                textGenerator(complianceLog.getIsRegistered() != null ? complianceLog.getIsRegistered() : "NA"), getTranslation("ComplianceLog.isRegistered"));
        isRegistered.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isRegistered.getContent().setSpacing(Bottom.XS);
        div.add(isRegistered);

// DEST_CHARGE_WLLT
        CustomListItem destChargeWllt = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.WALLET),
                textGenerator(complianceLog.getDestChargeWllt() != null ? complianceLog.getDestChargeWllt() : "NA"), getTranslation("ComplianceLog.destChargeWllt"));
        destChargeWllt.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destChargeWllt.getContent().setSpacing(Bottom.XS);
        div.add(destChargeWllt);

// DEST_CHARGE_TYPE_WLLT
        CustomListItem destChargeTypeWllt = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CREDIT_CARD),
                textGenerator(complianceLog.getDestChargeTypeWllt() != null ? complianceLog.getDestChargeTypeWllt() : "NA"), getTranslation("ComplianceLog.destChargeTypeWllt"));
        destChargeTypeWllt.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destChargeTypeWllt.getContent().setSpacing(Bottom.XS);
        div.add(destChargeTypeWllt);

// DEST_CHARGE_BANK
        CustomListItem destChargeBank = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY),
                textGenerator(complianceLog.getDestChargeBank() != null ? complianceLog.getDestChargeBank() : "NA"), getTranslation("ComplianceLog.destChargeBank"));
        destChargeBank.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destChargeBank.getContent().setSpacing(Bottom.XS);
        div.add(destChargeBank);

// DEST_CHARGE_TYPE_BANK
        CustomListItem destChargeTypeBank = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.COG_O),
                textGenerator(complianceLog.getDestChargeTypeBank() != null ? complianceLog.getDestChargeTypeBank() : "NA"), getTranslation("ComplianceLog.destChargeTypeBank"));
        destChargeTypeBank.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        destChargeTypeBank.getContent().setSpacing(Bottom.XS);
        div.add(destChargeTypeBank);

// CLOSURE_REASON
        CustomListItem closureReason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CLOSE),
                textGenerator(complianceLog.getClosureReason() != null ? complianceLog.getClosureReason() : "NA"), getTranslation("ComplianceLog.closureReason"));
        closureReason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        closureReason.getContent().setSpacing(Bottom.XS);
        div.add(closureReason);

// CLOSING_AUTHORIZER
        CustomListItem closingAuthorizer = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER_CLOCK),
                textGenerator(complianceLog.getClosingAuthorizer() != null ? complianceLog.getClosingAuthorizer() : "NA"), getTranslation("ComplianceLog.closingAuthorizer"));
        closingAuthorizer.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        closingAuthorizer.getContent().setSpacing(Bottom.XS);
        div.add(closingAuthorizer);

// CLOSURE_DATETIME
        CustomListItem closureDatetime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR),
                textGenerator(complianceLog.getClosureDatetime() != null ? complianceLog.getClosureDatetime() : "NA"), getTranslation("ComplianceLog.closureDatetime"));
        closureDatetime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        closureDatetime.getContent().setSpacing(Bottom.XS);
        div.add(closureDatetime);

// BUSINESS_NAME
        CustomListItem businessName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.BUILDING),
                textGenerator(complianceLog.getBusinessName() != null ? complianceLog.getBusinessName() : "NA"), getTranslation("ComplianceLog.businessName"));
        businessName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        businessName.getContent().setSpacing(Bottom.XS);
        div.add(businessName);

// BATCH_STATUS_FILTER
        CustomListItem batchStatusFilter = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.FILTER),
                textGenerator(complianceLog.getBatchStatusFilter() != null ? complianceLog.getBatchStatusFilter() : "NA"), getTranslation("ComplianceLog.batchStatusFilter"));
        batchStatusFilter.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        batchStatusFilter.getContent().setSpacing(Bottom.XS);
        div.add(batchStatusFilter);

// BANK_ID
        CustomListItem bankId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.HOME_O),
                textGenerator(complianceLog.getBankId() != null ? complianceLog.getBankId() : "NA"), getTranslation("ComplianceLog.bankId"));
        bankId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        bankId.getContent().setSpacing(Bottom.XS);
        div.add(bankId);

// RAAST_TRACE_REF_NO
        CustomListItem raastTraceRefNo = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.BARCODE),
                textGenerator(complianceLog.getRaastTraceRefNo() != null ? complianceLog.getRaastTraceRefNo() : "NA"), getTranslation("ComplianceLog.raastTraceRefNo"));
        raastTraceRefNo.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastTraceRefNo.getContent().setSpacing(Bottom.XS);
        div.add(raastTraceRefNo);

// RAAST_END_TO_END_ID
        CustomListItem raastEndToEndId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CONNECT_O),
                textGenerator(complianceLog.getRaastEndToEndId() != null ? complianceLog.getRaastEndToEndId() : "NA"), getTranslation("ComplianceLog.raastEndToEndId"));
        raastEndToEndId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastEndToEndId.getContent().setSpacing(Bottom.XS);
        div.add(raastEndToEndId);

// RAAST_RECON_MSG_ID
        CustomListItem raastReconMsgId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.ENVELOPE),
                textGenerator(complianceLog.getRaastReconMsgId() != null ? complianceLog.getRaastReconMsgId() : "NA"), getTranslation("ComplianceLog.raastReconMsgId"));
        raastReconMsgId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconMsgId.getContent().setSpacing(Bottom.XS);
        div.add(raastReconMsgId);

// RAAST_RECON_REPORT_ID
        CustomListItem raastReconReportId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CLIPBOARD_TEXT),
                textGenerator(complianceLog.getRaastReconReportId() != null ? complianceLog.getRaastReconReportId() : "NA"), getTranslation("ComplianceLog.raastReconReportId"));
        raastReconReportId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconReportId.getContent().setSpacing(Bottom.XS);
        div.add(raastReconReportId);

// RAAST_RECON_DEBIT_AMOUNT
        CustomListItem raastReconDebitAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.ARROW_DOWN),
                textGenerator(complianceLog.getRaastReconDebitAmount() != null ? UIUtils.formatAmount(complianceLog.getRaastReconDebitAmount()) : "NA"), getTranslation("ComplianceLog.raastReconDebitAmount"));
        raastReconDebitAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconDebitAmount.getContent().setSpacing(Bottom.XS);
        div.add(raastReconDebitAmount);

// RAAST_RECON_CREDIT_AMOUNT
        CustomListItem raastReconCreditAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.ARROW_UP),
                textGenerator(complianceLog.getRaastReconCreditAmount() != null ? UIUtils.formatAmount(complianceLog.getRaastReconCreditAmount()) : "NA"), getTranslation("ComplianceLog.raastReconCreditAmount"));
        raastReconCreditAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconCreditAmount.getContent().setSpacing(Bottom.XS);
        div.add(raastReconCreditAmount);

// RAAST_RECON_TOTAL_NET_ENTRIES
        CustomListItem raastReconTotalNetEntries = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.LIST_OL),
                textGenerator(complianceLog.getRaastReconTotalNetEntries() != null ? complianceLog.getRaastReconTotalNetEntries() : "NA"), getTranslation("ComplianceLog.raastReconTotalNetEntries"));
        raastReconTotalNetEntries.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconTotalNetEntries.getContent().setSpacing(Bottom.XS);
        div.add(raastReconTotalNetEntries);

// RAAST_RECON_TOTAL_NET_AMOUNT
        CustomListItem raastReconTotalNetAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.MONEY_WITHDRAW),
                textGenerator(complianceLog.getRaastReconTotalNetAmount() != null ? UIUtils.formatAmount(complianceLog.getRaastReconTotalNetAmount()) : "NA"), getTranslation("ComplianceLog.raastReconTotalNetAmount"));
        raastReconTotalNetAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconTotalNetAmount.getContent().setSpacing(Bottom.XS);
        div.add(raastReconTotalNetAmount);

// RAAST_RECON_TOTAL_NET_INDICATOR
        CustomListItem raastReconTotalNetIndicator = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.LINE_CHART),
                textGenerator(complianceLog.getRaastReconTotalNetIndicator() != null ? complianceLog.getRaastReconTotalNetIndicator() : "NA"), getTranslation("ComplianceLog.raastReconTotalNetIndicator"));
        raastReconTotalNetIndicator.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconTotalNetIndicator.getContent().setSpacing(Bottom.XS);
        div.add(raastReconTotalNetIndicator);

// RAAST_RECON_TOTAL_CREDIT_NET_ENTRIES
        CustomListItem raastReconTotalCreditNetEntries = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.PLUS_SQUARE_O),
                textGenerator(complianceLog.getRaastReconTotalCreditNetEntries() != null ? complianceLog.getRaastReconTotalCreditNetEntries() : "NA"), getTranslation("ComplianceLog.raastReconTotalCreditNetEntries"));
        raastReconTotalCreditNetEntries.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconTotalCreditNetEntries.getContent().setSpacing(Bottom.XS);
        div.add(raastReconTotalCreditNetEntries);

// RAAST_RECON_TOTAL_CREDIT_NET_AMOUNT
        CustomListItem raastReconTotalCreditNetAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.DOLLAR),
                textGenerator(complianceLog.getRaastReconTotalCreditNetAmount() != null ? UIUtils.formatAmount(complianceLog.getRaastReconTotalCreditNetAmount()) : "NA"), getTranslation("ComplianceLog.raastReconTotalCreditNetAmount"));
        raastReconTotalCreditNetAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconTotalCreditNetAmount.getContent().setSpacing(Bottom.XS);
        div.add(raastReconTotalCreditNetAmount);

// RAAST_RECON_TOTAL_DEBIT_NET_ENTRIES
        CustomListItem raastReconTotalDebitNetEntries = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.MINUS),
                textGenerator(complianceLog.getRaastReconTotalDebitNetEntries() != null ? complianceLog.getRaastReconTotalDebitNetEntries() : "NA"), getTranslation("ComplianceLog.raastReconTotalDebitNetEntries"));
        raastReconTotalDebitNetEntries.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        raastReconTotalDebitNetEntries.getContent().setSpacing(Bottom.XS);
        div.add(raastReconTotalDebitNetEntries);

// -------------- New Columns Added by Samreen Koondhar on 7/10/2025 End (for ComplianceLog) ---------------



        // --- New Custom List Items Added by Samreen Koondhar on 03/11/2025---

        // IS_ALIAS_REGISTERED
        CustomListItem isAliasRegistered = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TAG),
                textGenerator(complianceLog.getIsAliasRegistered() != null ? complianceLog.getIsAliasRegistered() : "NA"), getTranslation("ComplianceLog.isAliasRegistered"));
        isAliasRegistered.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isAliasRegistered.getContent().setSpacing(Bottom.XS);
        div.add(isAliasRegistered);

// IS_ALIAS_DEFAULT
        CustomListItem isAliasDefault = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.ASTERISK),
                textGenerator(complianceLog.getIsAliasDefault() != null ? complianceLog.getIsAliasDefault() : "NA"), getTranslation("ComplianceLog.isAliasDefault"));
        isAliasDefault.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isAliasDefault.getContent().setSpacing(Bottom.XS);
        div.add(isAliasDefault);

// BENEFICIARY_ID
        CustomListItem beneficiaryId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER),
                textGenerator(complianceLog.getBeneficiaryId() != null ? complianceLog.getBeneficiaryId() : "NA"), getTranslation("ComplianceLog.beneficiaryId"));
        beneficiaryId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        beneficiaryId.getContent().setSpacing(Bottom.XS);
        div.add(beneficiaryId);

// BENE_BANK_CODE
        CustomListItem beneBankCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.BUILDING),
                textGenerator(complianceLog.getBeneBankCode() != null ? complianceLog.getBeneBankCode() : "NA"), getTranslation("ComplianceLog.beneBankCode"));
        beneBankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        beneBankCode.getContent().setSpacing(Bottom.XS);
        div.add(beneBankCode);

// BENE_ACCT_TITLE
        CustomListItem beneAcctTitle = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.EDIT),
                textGenerator(complianceLog.getBeneAcctTitle() != null ? complianceLog.getBeneAcctTitle() : "NA"), getTranslation("ComplianceLog.beneAcctTitle"));
        beneAcctTitle.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        beneAcctTitle.getContent().setSpacing(Bottom.XS);
        div.add(beneAcctTitle);

// IS_BENEFICIARY_ALIAS
        CustomListItem isBeneficiaryAlias = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.EXCHANGE),
                textGenerator(complianceLog.getIsBeneficiaryAlias() != null ? complianceLog.getIsBeneficiaryAlias() : "NA"), getTranslation("ComplianceLog.isBeneficiaryAlias"));
        isBeneficiaryAlias.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isBeneficiaryAlias.getContent().setSpacing(Bottom.XS);
        div.add(isBeneficiaryAlias);

// PAYMENT_PURPOSE
        CustomListItem paymentPurpose = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.NOTEBOOK),
                textGenerator(complianceLog.getPaymentPurpose() != null ? complianceLog.getPaymentPurpose() : "NA"), getTranslation("ComplianceLog.paymentPurpose"));
        paymentPurpose.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        paymentPurpose.getContent().setSpacing(Bottom.XS);
        div.add(paymentPurpose);

// CHANNEL_ID
        CustomListItem channelId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CONNECT),
                textGenerator(complianceLog.getChannelId() != null ? complianceLog.getChannelId() : "NA"), getTranslation("ComplianceLog.channelId"));
        channelId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        channelId.getContent().setSpacing(Bottom.XS);
        div.add(channelId);

// IS_REVERSAL_INITIATED
        CustomListItem isReversalInitiated = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.REPLY),
                textGenerator(complianceLog.getIsReversalInitiated() != null ? complianceLog.getIsReversalInitiated() : "NA"), getTranslation("ComplianceLog.isReversalInitiated"));
        isReversalInitiated.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isReversalInitiated.getContent().setSpacing(Bottom.XS);
        div.add(isReversalInitiated);

// IS_REVERSAL_SUCCESS
        CustomListItem isReversalSuccess = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CHECK),
                textGenerator(complianceLog.getIsReversalSuccess() != null ? complianceLog.getIsReversalSuccess() : "NA"), getTranslation("ComplianceLog.isReversalSuccess"));
        isReversalSuccess.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isReversalSuccess.getContent().setSpacing(Bottom.XS);
        div.add(isReversalSuccess);

// REVERSAL_REASON
        CustomListItem reversalReason = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.QUESTION_CIRCLE),
                textGenerator(complianceLog.getReversalReason() != null ? complianceLog.getReversalReason() : "NA"), getTranslation("ComplianceLog.reversalReason"));
        reversalReason.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        reversalReason.getContent().setSpacing(Bottom.XS);
        div.add(reversalReason);

// IS_MERCHANT_TXN
        CustomListItem isMerchantTxn = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CART),
                textGenerator(complianceLog.getIsMerchantTxn() != null ? complianceLog.getIsMerchantTxn() : "NA"), getTranslation("ComplianceLog.isMerchantTxn"));
        isMerchantTxn.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        isMerchantTxn.getContent().setSpacing(Bottom.XS);
        div.add(isMerchantTxn);

// RULE_ID
        CustomListItem ruleId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.COG),
                textGenerator(complianceLog.getRuleId() != null ? complianceLog.getRuleId().toString() : "NA"), getTranslation("ComplianceLog.ruleId"));
        ruleId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        ruleId.getContent().setSpacing(Bottom.XS);
        div.add(ruleId);

// BENE_BANK_ACCT_NO
        CustomListItem beneBankAcctNo = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CREDIT_CARD),
                textGenerator(complianceLog.getBeneBankAcctNo() != null ? complianceLog.getBeneBankAcctNo() : "NA"), getTranslation("ComplianceLog.beneBankAcctNo"));
        beneBankAcctNo.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        beneBankAcctNo.getContent().setSpacing(Bottom.XS);
        div.add(beneBankAcctNo);

// PURPOSE_OF_TXN
        CustomListItem purposeOfTxn = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.WALLET),
                textGenerator(complianceLog.getPurposeOfTxn() != null ? complianceLog.getPurposeOfTxn() : "NA"), getTranslation("ComplianceLog.purposeOfTxn"));
        purposeOfTxn.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        purposeOfTxn.getContent().setSpacing(Bottom.XS);
        div.add(purposeOfTxn);

// MAP_ID
        CustomListItem mapId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.MAP_MARKER),
                textGenerator(complianceLog.getMapId() != null ? complianceLog.getMapId() : "NA"), getTranslation("ComplianceLog.mapId"));
        mapId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        mapId.getContent().setSpacing(Bottom.XS);
        div.add(mapId);

        return div;
    }


    public String checkIfUSDOrCDF(String currency){
        if(currency.equals("976") || currency.equals("840")){
            return getTranslation(EnumCaptions.CurrencyEnum.valueOfKey(currency).getName());
        }
        return currency;
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("")) ? text : "NA";
    }
}