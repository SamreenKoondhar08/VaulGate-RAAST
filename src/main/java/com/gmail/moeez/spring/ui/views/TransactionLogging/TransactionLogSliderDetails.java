package com.gmail.moeez.spring.ui.views.TransactionLogging;


import com.gmail.moeez.spring.Backend.Models.TransactionLog;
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
public class TransactionLogSliderDetails extends Div {
	private Notification notification = new Notification();
	protected MyLogger Logger = MyLogger.getLogger(TransactionLogSliderDetails.class);


	public TransactionLogSliderDetails(TransactionLog transactionLog) {
		try {
			add(createDivSection(transactionLog));
		}catch(Exception e){
			Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
		}
	}

	private Div createDivSection(TransactionLog transactionLog){
		Div div = new Div();
//		div.addClassName("wrap_elements");

		CustomListItem txnRefNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getTxnRefNumber()),  getTranslation("TransactionLog.txnRefNumber"));
		txnRefNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		txnRefNumber.getContent().setSpacing(Bottom.XS);
		txnRefNumber.getContent().setFlexWrap(FlexWrap.WRAP);
//		div.add(txnRefNumber);

		CustomListItem rrn = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getRrn()),  getTranslation("TransactionLog.rrn"));
		rrn.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		rrn.getContent().setSpacing(Bottom.XS);
		div.add(rrn);

		CustomListItem origDataElement = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getOrigDataElement()),  getTranslation("TransactionLog.origDataElement"));
		origDataElement.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		origDataElement.getContent().setSpacing(Bottom.XS);
		div.add(origDataElement);

		CustomListItem stan = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getStan() != null ? textGenerator(transactionLog.getStan()) : "NA",  getTranslation("TransactionLog.stan"));
		stan.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		stan.getContent().setSpacing(Bottom.XS);
		div.add(stan);

		CustomListItem channel = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getChannel() != null
						? transactionLog.getChannel().getChannelName()
						: "NA"
				, getTranslation("TransactionLog.channel")
		);
		channel.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		channel.getContent().setSpacing(Bottom.XS);
		div.add(channel);

		CustomListItem apiName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(transactionLog.getApiName()),  getTranslation("TransactionLog.apiName"));
		apiName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		apiName.getContent().setSpacing(Bottom.XS);
		div.add(apiName);

		CustomListItem billerName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(transactionLog.getBillerName()),  getTranslation("TransactionLog.biller"));
		billerName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		billerName.getContent().setSpacing(Bottom.XS);
		div.add(billerName);

		CustomListItem tranDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getTranDateTime() != null ?
//						UIUtils.formatStringDate(transactionLog.getTranDateTime()).toString()
//						UIUtils.getLocalDateTimeFromPlainDateFormat(transactionLog.getTranDateTime()).format(DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en")))
						UIUtils.getLocalDateTimeString(transactionLog.getTranDateTime())
						: "NA"
				, getTranslation("TransactionLog.tranDateTime"));
		tranDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		tranDateTime.getContent().setSpacing(Bottom.XS);
		div.add(tranDateTime);

		CustomListItem tranCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				transactionLog.getTranCurrency() != null ? checkIfUSDOrCDF(transactionLog.getTranCurrency()) : "NA",  getTranslation("TransactionLog.TranCurrency"));
		tranCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		tranCurrency.getContent().setSpacing(Bottom.XS);
		div.add(tranCurrency);

		CustomListItem amountTran = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				transactionLog.getAmountTran() != null ? UIUtils.formatAmount(transactionLog.getAmountTran()) : "NA",  getTranslation("TransactionLog.amountTran"));
		amountTran.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		amountTran.getContent().setSpacing(Bottom.XS);
		div.add(amountTran);

		CustomListItem respCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getRespCode() != null ? transactionLog.getRespCode().toString() : "NA",  getTranslation("TransactionLog.respCode"));
		respCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		respCode.getContent().setSpacing(Bottom.XS);
		div.add(respCode);

		CustomListItem GPSLatitude = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getWebServiceSecurityParameters() != null
						? transactionLog.getWebServiceSecurityParameters().getGPSLatitude()
						: "NA"
				, getTranslation("WebServiceSecurityParameters.GPSLatitude"));
		GPSLatitude.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		GPSLatitude.getContent().setSpacing(Bottom.XS);
		div.add(GPSLatitude);

		CustomListItem GPSLongtitude = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getWebServiceSecurityParameters() != null
						? transactionLog.getWebServiceSecurityParameters().getGPSLongtitude()
						: "NA"
				, getTranslation("WebServiceSecurityParameters.GPSLongtitude"));
		GPSLongtitude.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		GPSLongtitude.getContent().setSpacing(Bottom.XS);
		div.add(GPSLongtitude);


		CustomListItem serviceName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(transactionLog.getServiceName()),  getTranslation("TransactionLog.serviceName"));
		serviceName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		serviceName.getContent().setSpacing(Bottom.XS);
		div.add(serviceName);

		CustomListItem bankCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBankCode()),  getTranslation("TransactionLog.bankCode"));
		bankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		bankCode.getContent().setSpacing(Bottom.XS);
		div.add(bankCode);

		CustomListItem bankName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBankName()),  getTranslation("TransactionLog.bankName"));
		bankName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		bankName.getContent().setSpacing(Bottom.XS);
		div.add(bankName);

		CustomListItem tranAuthID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getTranAuthID()),  getTranslation("TransactionLog.tranAuthID"));
		tranAuthID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		tranAuthID.getContent().setSpacing(Bottom.XS);
		div.add(tranAuthID);

		CustomListItem accountNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(transactionLog.getAccountNumber()),  getTranslation("TransactionLog.accountNumber"));
		accountNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accountNumber.getContent().setSpacing(Bottom.XS);
		div.add(accountNumber);

		CustomListItem mobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(transactionLog.getMobileNumber()),  getTranslation("TransactionLog.mobileNumber"));
		mobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		mobileNumber.getContent().setSpacing(Bottom.XS);
		div.add(mobileNumber);

		CustomListItem destMobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(transactionLog.getDestMobileNumber()),  getTranslation("TransactionLog.destMobileNumber"));
		destMobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destMobileNumber.getContent().setSpacing(Bottom.XS);
		div.add(destMobileNumber);

		CustomListItem cnic = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getCnic()),  getTranslation("TransactionLog.cnic"));
		cnic.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		cnic.getContent().setSpacing(Bottom.XS);
		div.add(cnic);

		CustomListItem srcAccount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getSrcAccount()), getTranslation("TransactionLog.srcAccount"));
		srcAccount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		srcAccount.getContent().setSpacing(Bottom.XS);
		div.add(srcAccount);

		CustomListItem srcAccountCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getSrcAccountCode()),  getTranslation("TransactionLog.srcAccountCode"));
		srcAccountCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		srcAccountCode.getContent().setSpacing(Bottom.XS);
		div.add(srcAccountCode);

		CustomListItem srcAccCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getSrcAccCurrency()),  getTranslation("TransactionLog.srcAccCurrency"));
		srcAccCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		srcAccCurrency.getContent().setSpacing(Bottom.XS);
		div.add(srcAccCurrency);

		CustomListItem destAccount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDestAccount()),  getTranslation("TransactionLog.destAccount"));
		destAccount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destAccount.getContent().setSpacing(Bottom.XS);
		div.add(destAccount);

		CustomListItem destAccCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDestAccCurrency()),  getTranslation("TransactionLog.destAccCurrency"));
		destAccCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destAccCurrency.getContent().setSpacing(Bottom.XS);
		div.add(destAccCurrency);

		CustomListItem motherName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getMotherName()),  getTranslation("TransactionLog.motherName"));
		motherName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		motherName.getContent().setSpacing(Bottom.XS);
		div.add(motherName);

		CustomListItem dOB = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getdOB()),  getTranslation("TransactionLog.dOB"));
		dOB.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		dOB.getContent().setSpacing(Bottom.XS);
		div.add(dOB);

		CustomListItem walletCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getWalletCurrency()),  getTranslation("TransactionLog.walletCurrency"));
		walletCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		walletCurrency.getContent().setSpacing(Bottom.XS);
		div.add(walletCurrency);

		CustomListItem srcSettleAcc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getSrcSettleAcc()),  getTranslation("TransactionLog.srcSettleAcc"));
		srcSettleAcc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		srcSettleAcc.getContent().setSpacing(Bottom.XS);
		div.add(srcSettleAcc);

		CustomListItem destSettleAcc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDestSettleAcc()),  getTranslation("TransactionLog.destSettleAcc"));
		destSettleAcc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destSettleAcc.getContent().setSpacing(Bottom.XS);
		div.add(destSettleAcc);

		CustomListItem accCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAccCurrency()),  getTranslation("TransactionLog.accCurrency"));
		accCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accCurrency.getContent().setSpacing(Bottom.XS);
		div.add(accCurrency);

		CustomListItem walletAcc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getWalletAcc()),  getTranslation("TransactionLog.walletAcc"));
		walletAcc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		walletAcc.getContent().setSpacing(Bottom.XS);
		div.add(walletAcc);

		CustomListItem placeOB = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getPlaceOB()),  getTranslation("TransactionLog.placeOB"));
		placeOB.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		placeOB.getContent().setSpacing(Bottom.XS);
		div.add(placeOB);

		CustomListItem province = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getProvince()),  getTranslation("TransactionLog.province"));
		province.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		province.getContent().setSpacing(Bottom.XS);
		div.add(province);

		CustomListItem telecomSP = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getTelecomSP()),  getTranslation("TransactionLog.telecomSP"));
		telecomSP.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		telecomSP.getContent().setSpacing(Bottom.XS);
		div.add(telecomSP);

		CustomListItem fatherName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getFatherName()),  getTranslation("TransactionLog.fatherName"));
		fatherName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		fatherName.getContent().setSpacing(Bottom.XS);
		div.add(fatherName);

		CustomListItem destBankCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDestBankCode()),  getTranslation("TransactionLog.destBankCode"));
		destBankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destBankCode.getContent().setSpacing(Bottom.XS);
		div.add(destBankCode);

		CustomListItem srcAmountCharge = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getSrcAmountCharge() != null
						? UIUtils.formatAmount(transactionLog.getSrcAmountCharge())
						: "NA"
				, getTranslation("TransactionLog.srcAmountCharge"));
		srcAmountCharge.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		srcAmountCharge.getContent().setSpacing(Bottom.XS);
		div.add(srcAmountCharge);

		CustomListItem destAmountCharge = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getDestAmountCharge() != null
						? UIUtils.formatAmount(transactionLog.getDestAmountCharge())
						: "NA"
				, getTranslation("TransactionLog.destAmountCharge"));
		destAmountCharge.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destAmountCharge.getContent().setSpacing(Bottom.XS);
		div.add(destAmountCharge);

		CustomListItem accCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAccCode()),  getTranslation("TransactionLog.accCode"));
		accCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accCode.getContent().setSpacing(Bottom.XS);
		div.add(accCode);

		CustomListItem atmID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAtmID()),  getTranslation("TransactionLog.atmID"));
		atmID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		atmID.getContent().setSpacing(Bottom.XS);
		div.add(atmID);

		CustomListItem custName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getCustName()),  getTranslation("TransactionLog.custName"));
		custName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		custName.getContent().setSpacing(Bottom.XS);
		div.add(custName);

		CustomListItem fileRefNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getRefNum()),  getTranslation("TransactionLog.fileRefNumber"));
		fileRefNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		fileRefNumber.getContent().setSpacing(Bottom.XS);
		fileRefNumber.getContent().setFlexWrap(FlexWrap.WRAP);
		div.add(fileRefNumber);

		CustomListItem coreBankCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getCoreBankCode()),  getTranslation("TransactionLog.coreBankCode"));
		coreBankCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		coreBankCode.getContent().setSpacing(Bottom.XS);
		div.add(coreBankCode);

		CustomListItem coreAccount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getCoreAccount()),  getTranslation("TransactionLog.coreAccount"));
		coreAccount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		coreAccount.getContent().setSpacing(Bottom.XS);
		div.add(coreAccount);

		CustomListItem coreAccCurrency = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getCoreAccCurrency()),  getTranslation("TransactionLog.coreAccCurrency"));
		coreAccCurrency.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		coreAccCurrency.getContent().setSpacing(Bottom.XS);
		div.add(coreAccCurrency);

		CustomListItem enableFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getEnableFlag()),  getTranslation("TransactionLog.enableFlag"));
		enableFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		enableFlag.getContent().setSpacing(Bottom.XS);
		div.add(enableFlag);

		CustomListItem merchantID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getMerchantID()),  getTranslation("TransactionLog.merchantID"));
		merchantID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		merchantID.getContent().setSpacing(Bottom.XS);
		div.add(merchantID);

		CustomListItem dailyLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDailyLimit()),  getTranslation("TransactionLog.dailyLimit"));
		dailyLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		dailyLimit.getContent().setSpacing(Bottom.XS);
		div.add(dailyLimit);

		CustomListItem monthlyLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getMonthlyLimit()),  getTranslation("TransactionLog.monthlyLimit"));
		monthlyLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		monthlyLimit.getContent().setSpacing(Bottom.XS);
		div.add(monthlyLimit);

		CustomListItem yearlyLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getYearlyLimit()),  getTranslation("TransactionLog.yearlyLimit"));
		yearlyLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		yearlyLimit.getContent().setSpacing(Bottom.XS);
		div.add(yearlyLimit);

		CustomListItem status = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getStatus()),  getTranslation("TransactionLog.status"));
		status.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		status.getContent().setSpacing(Bottom.XS);
		div.add(status);

		CustomListItem allowed = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAllowed()),  getTranslation("TransactionLog.allowed"));
		allowed.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		allowed.getContent().setSpacing(Bottom.XS);
		div.add(allowed);

		CustomListItem deleteType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDeleteType()),  getTranslation("TransactionLog.deleteType"));
		deleteType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		deleteType.getContent().setSpacing(Bottom.XS);
		div.add(deleteType);

		CustomListItem comments = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getComments()),  getTranslation("TransactionLog.comments"));
		comments.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		comments.getContent().setSpacing(Bottom.XS);
		div.add(comments);

//		CustomListItem accID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				textGenerator(transactionLog.getAccID()),  getTranslation("TransactionLog.accID"));
//		accID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		accID.getContent().setSpacing(Bottom.XS);
//		accID.getContent().setFlexWrap(FlexWrap.WRAP);
//		div.add(accID);

		CustomListItem accAlias = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAccAlias()),  getTranslation("TransactionLog.accAlias"));
		accAlias.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accAlias.getContent().setSpacing(Bottom.XS);
		div.add(accAlias);

		CustomListItem isPrimary = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getIsPrimary()),  getTranslation("TransactionLog.isPrimary"));
		isPrimary.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		isPrimary.getContent().setSpacing(Bottom.XS);
		div.add(isPrimary);

		CustomListItem availLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAvailLimit()),  getTranslation("TransactionLog.availLimit"));
		availLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		availLimit.getContent().setSpacing(Bottom.XS);
		div.add(availLimit);

		CustomListItem availLimitFreq = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAvailLimitFreq()),  getTranslation("TransactionLog.availLimitFreq"));
		availLimitFreq.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		availLimitFreq.getContent().setSpacing(Bottom.XS);
		div.add(availLimitFreq);

		CustomListItem accLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAccLimit()),  getTranslation("TransactionLog.accLimit"));
		accLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accLimit.getContent().setSpacing(Bottom.XS);
		div.add(accLimit);

		CustomListItem accBalance = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAccBalance()),  getTranslation("TransactionLog.accBalance"));
		accBalance.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		accBalance.getContent().setSpacing(Bottom.XS);
		div.add(accBalance);

		CustomListItem state = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getState()),  getTranslation("TransactionLog.state"));
		state.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		state.getContent().setSpacing(Bottom.XS);
		div.add(state);

		CustomListItem address = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAddress()),  getTranslation("TransactionLog.address"));
		address.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		address.getContent().setSpacing(Bottom.XS);
		div.add(address);

		CustomListItem city = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getCity()),  getTranslation("TransactionLog.city"));
		city.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		city.getContent().setSpacing(Bottom.XS);
		div.add(city);

		CustomListItem country = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getCountry()),  getTranslation("TransactionLog.country"));
		country.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		country.getContent().setSpacing(Bottom.XS);
		div.add(country);

		CustomListItem advanceFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAdvanceFlag()),  getTranslation("TransactionLog.advanceFlag"));
		advanceFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		advanceFlag.getContent().setSpacing(Bottom.XS);
		div.add(advanceFlag);

		CustomListItem secondaryNum = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getSecondaryNum()),  getTranslation("TransactionLog.secondaryNum"));
		secondaryNum.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		secondaryNum.getContent().setSpacing(Bottom.XS);
		div.add(secondaryNum);

		CustomListItem activationTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getActivationTime()),  getTranslation("TransactionLog.activationTime"));
		activationTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		activationTime.getContent().setSpacing(Bottom.XS);
		div.add(activationTime);

		CustomListItem requestTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getRequestTime()),  getTranslation("TransactionLog.requestTime"));
		requestTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		requestTime.getContent().setSpacing(Bottom.XS);
		div.add(requestTime);

		CustomListItem inOutFilter = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getInOutFilter()),  getTranslation("TransactionLog.inOutFilter"));
		inOutFilter.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		inOutFilter.getContent().setSpacing(Bottom.XS);
		div.add(inOutFilter);

		CustomListItem typeFilter = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getTypeFilter()),  getTranslation("TransactionLog.typeFilter"));
		typeFilter.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		typeFilter.getContent().setSpacing(Bottom.XS);
		div.add(typeFilter);

		CustomListItem searchText = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getSearchText()),  getTranslation("TransactionLog.searchText"));
		searchText.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		searchText.getContent().setSpacing(Bottom.XS);
		div.add(searchText);

//		CustomListItem gpsLatitude = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				textGenerator(transactionLog.getGpsLatitude()),  getTranslation("TransactionLog.gpsLatitude"));
//		gpsLatitude.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		gpsLatitude.getContent().setSpacing(Bottom.XS);
//		div.add(gpsLatitude);
//
//		CustomListItem gpsLongtitude = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				textGenerator(transactionLog.getGpsLongtitude()),  getTranslation("TransactionLog.gpsLongtitude"));
//		gpsLongtitude.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		gpsLongtitude.getContent().setSpacing(Bottom.XS);
//		div.add(gpsLongtitude);

		CustomListItem merchantName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getMerchantName()),  getTranslation("TransactionLog.merchantName"));
		merchantName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		merchantName.getContent().setSpacing(Bottom.XS);
		div.add(merchantName);

		CustomListItem mercCatID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getMercCatID()),  getTranslation("TransactionLog.mercCatID"));
		mercCatID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		mercCatID.getContent().setSpacing(Bottom.XS);
		div.add(mercCatID);

		CustomListItem trustedFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getTrustedFlag()),  getTranslation("TransactionLog.trustedFlag"));
		trustedFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		trustedFlag.getContent().setSpacing(Bottom.XS);
		div.add(trustedFlag);

		CustomListItem phoneNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getPhoneNumber()),  getTranslation("TransactionLog.phoneNumber"));
		phoneNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		phoneNumber.getContent().setSpacing(Bottom.XS);
		div.add(phoneNumber);

		CustomListItem tranLimit = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getTranLimit() != null
						? UIUtils.formatAmount(transactionLog.getTranLimit()) : "NA"
				,  getTranslation("TransactionLog.tranLimit")
		);
		tranLimit.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		tranLimit.getContent().setSpacing(Bottom.XS);
		div.add(tranLimit);

		CustomListItem catName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getCatName()),  getTranslation("TransactionLog.catName"));
		catName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		catName.getContent().setSpacing(Bottom.XS);
		div.add(catName);

		CustomListItem merchantState = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getMerchantState()),  getTranslation("TransactionLog.merchantState"));
		merchantState.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		merchantState.getContent().setSpacing(Bottom.XS);
		div.add(merchantState);

		CustomListItem merchantEnabled = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getMerchantEnabled()),  getTranslation("TransactionLog.merchantEnabled"));
		merchantEnabled.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		merchantEnabled.getContent().setSpacing(Bottom.XS);
		div.add(merchantEnabled);

		CustomListItem merchantBlocked = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getMerchantBlocked()),  getTranslation("TransactionLog.merchantBlocked"));
		merchantBlocked.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		merchantBlocked.getContent().setSpacing(Bottom.XS);
		div.add(merchantBlocked);

		CustomListItem minAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getMinAmount() != null
						? UIUtils.formatAmount(transactionLog.getMinAmount()) : "NA"
				,  getTranslation("TransactionLog.minAmount")
		);
		minAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		minAmount.getContent().setSpacing(Bottom.XS);
		div.add(minAmount);

		CustomListItem maxAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getMaxAmount() != null
						? UIUtils.formatAmount(transactionLog.getMaxAmount()) : "NA"
				,  getTranslation("TransactionLog.maxAmount")
		);
		maxAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		maxAmount.getContent().setSpacing(Bottom.XS);
		div.add(maxAmount);

		CustomListItem srcChargeType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getSrcChargeType()),  getTranslation("TransactionLog.srcChargeType"));
		srcChargeType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		srcChargeType.getContent().setSpacing(Bottom.XS);
		div.add(srcChargeType);

		CustomListItem destCharge = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getDestCharge() != null
						? UIUtils.formatAmount(transactionLog.getDestCharge()) : "NA"
				,  getTranslation("TransactionLog.destCharge")
		);
		destCharge.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destCharge.getContent().setSpacing(Bottom.XS);
		div.add(destCharge);

		CustomListItem consumerNum = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getConsumerNum()),  getTranslation("TransactionLog.consumerNum"));
		consumerNum.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		consumerNum.getContent().setSpacing(Bottom.XS);
		div.add(consumerNum);

		CustomListItem utilCompanyID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getUtilCompanyID()),  getTranslation("TransactionLog.utilCompanyID"));
		utilCompanyID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		utilCompanyID.getContent().setSpacing(Bottom.XS);
		div.add(utilCompanyID);

		CustomListItem consumerDetail = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getConsumerDetail()),  getTranslation("TransactionLog.consumerDetail"));
		consumerDetail.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		consumerDetail.getContent().setSpacing(Bottom.XS);
		div.add(consumerDetail);

		CustomListItem billStatus = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBillStatus()),  getTranslation("TransactionLog.billStatus"));
		billStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		billStatus.getContent().setSpacing(Bottom.XS);
		div.add(billStatus);

		CustomListItem dueDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDueDate()),  getTranslation("TransactionLog.dueDate"));
		dueDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		dueDate.getContent().setSpacing(Bottom.XS);
		div.add(dueDate);

		CustomListItem amtWithinDueDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAmtWithinDueDate()),  getTranslation("TransactionLog.amtWithinDueDate"));
		amtWithinDueDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		amtWithinDueDate.getContent().setSpacing(Bottom.XS);
		div.add(amtWithinDueDate);

		CustomListItem amtAfterDueDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAmtAfterDueDate()),  getTranslation("TransactionLog.amtAfterDueDate"));
		amtAfterDueDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		amtAfterDueDate.getContent().setSpacing(Bottom.XS);
		div.add(amtAfterDueDate);

		CustomListItem billingMonth = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBillingMonth()),  getTranslation("TransactionLog.billingMonth"));
		billingMonth.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		billingMonth.getContent().setSpacing(Bottom.XS);
		div.add(billingMonth);

		CustomListItem datePaid = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				transactionLog.getDatePaid() != null
//						? UIUtils.formatStringDate(transactionLog.getDatePaid())
//						? UIUtils.getLocalDateTimeFromPlainDateFormat(transactionLog.getDatePaid()).format(DateTimeFormatter.ofPattern("HH:mm:ss MMM dd, YYYY").withLocale(new Locale("en")))
						? UIUtils.getLocalDateTimeString(transactionLog.getDatePaid())
						: "NA"
				,  getTranslation("TransactionLog.datePaid"));
		datePaid.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		datePaid.getContent().setSpacing(Bottom.XS);
		div.add(datePaid);

		CustomListItem amtPaid = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAmtPaid()),  getTranslation("TransactionLog.amtPaid"));
		amtPaid.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		amtPaid.getContent().setSpacing(Bottom.XS);
		div.add(amtPaid);

		CustomListItem destUserName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDestUserName()),  getTranslation("TransactionLog.destUserName"));
		destUserName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		destUserName.getContent().setSpacing(Bottom.XS);
		div.add(destUserName);

		CustomListItem agentID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getAgentID()),  getTranslation("TransactionLog.agentID"));
		agentID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		agentID.getContent().setSpacing(Bottom.XS);
		div.add(agentID);


		CustomListItem externalId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBillerTxnId()),  getTranslation("TransactionLog.externalId"));
		externalId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		externalId.getContent().setSpacing(Bottom.XS);
		div.add(externalId);

		CustomListItem externalRespCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBillerRespCode()),  getTranslation("TransactionLog.externalRespCode"));
		externalRespCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		externalRespCode.getContent().setSpacing(Bottom.XS);
		div.add(externalRespCode);

		CustomListItem externalRespCodeDesc = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBillerRespCodeDesc()),  getTranslation("TransactionLog.externalRespCodeDesc"));
		externalRespCodeDesc.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		externalRespCodeDesc.getContent().setSpacing(Bottom.XS);
		div.add(externalRespCodeDesc);

//		CustomListItem refNum = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				textGenerator(transactionLog.getRefNum()),  getTranslation("TransactionLog.refNum"));
//		refNum.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		refNum.getContent().setSpacing(Bottom.XS);
//		div.add(refNum);

		CustomListItem invoiceID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getInvoiceID()),  getTranslation("TransactionLog.invoiceID"));
		invoiceID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		invoiceID.getContent().setSpacing(Bottom.XS);
		div.add(invoiceID);

		CustomListItem verifiedFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getVerifiedFlag()),  getTranslation("TransactionLog.verifiedFlag"));
		verifiedFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		verifiedFlag.getContent().setSpacing(Bottom.XS);
		div.add(verifiedFlag);

		CustomListItem startDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				textGenerator(transactionLog.getStartDate())
				transactionLog.getStartDate() != null ? UIUtils.getLocalDateTimeString(transactionLog.getStartDate()): "NA"
				,  getTranslation("TransactionLog.startDate"));
		startDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		startDate.getContent().setSpacing(Bottom.XS);
		div.add(startDate);

		CustomListItem endDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				textGenerator(transactionLog.getEndDate())
				transactionLog.getEndDate() != null ? UIUtils.getLocalDateTimeString(transactionLog.getEndDate()): "NA"
				,  getTranslation("TransactionLog.endDate"));
		endDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		endDate.getContent().setSpacing(Bottom.XS);
		div.add(endDate);

		CustomListItem blockedFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBlockedFlag()),  getTranslation("TransactionLog.blockedFlag"));
		blockedFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		blockedFlag.getContent().setSpacing(Bottom.XS);
		div.add(blockedFlag);

		CustomListItem bankFlag = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBankFlag()),  getTranslation("TransactionLog.bankFlag"));
		bankFlag.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		bankFlag.getContent().setSpacing(Bottom.XS);
		div.add(bankFlag);

		CustomListItem creationDate = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				textGenerator(transactionLog.getCreationDate())
				transactionLog.getCreationDate() != null ? UIUtils.getLocalDateTimeString(transactionLog.getCreationDate()): "NA"
				,getTranslation("TransactionLog.creationDate"));
		creationDate.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		creationDate.getContent().setSpacing(Bottom.XS);
		div.add(creationDate);

		CustomListItem parentID = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getParentID()),  getTranslation("TransactionLog.parentID"));
		parentID.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		parentID.getContent().setSpacing(Bottom.XS);
		div.add(parentID);

		CustomListItem depositAmount = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getDepositAmount()),  getTranslation("TransactionLog.depositAmount"));
		depositAmount.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		depositAmount.getContent().setSpacing(Bottom.XS);
		div.add(depositAmount);

		CustomListItem bankmnemonic = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(transactionLog.getBankmnemonic()),  getTranslation("TransactionLog.bankmnemonic"));
		bankmnemonic.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		bankmnemonic.getContent().setSpacing(Bottom.XS);
//		div.add(bankmnemonic);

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
