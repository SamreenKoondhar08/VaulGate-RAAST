package com.gmail.moeez.spring.ui.views.DeviceBind;


import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS.CMSCustomerImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.MWCustomer.CustomerWizard;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
;

@CssImport("./styles/components/details-drawer.css")
public class DeviceBindSliderDetails extends Div {
	protected MyLogger Logger = MyLogger.getLogger(this.getClass());
//	Button viewAllDetailsButton;
//	public CMSCustomer Customer;



	@Autowired
	private CMSCustomerImplementation cmsCustomerImplementation;

	@Autowired
	private UserRepositoryImplementation userRepositoryImplementation;

	public DeviceBindSliderDetails(MWCustomerSearchEntity entity  ) {
		try {
			add(createDivSection(entity));
		}catch(Exception e){
			Logger.error("Error in attaching view : \n" + ExceptionUtils.getStackTrace(e));
		}
	}





	private Div createDivSection(MWCustomerSearchEntity entity){
		Div div = new Div();

//		CustomListItem customerId = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
//				textGenerator(entity.getCustomerId()),  getTranslation("MWCustomer.customerId"));
//		customerId.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		customerId.getContent().setSpacing(Bottom.XS);
//		div.add(customerId);


//		viewAllDetailsButton = UIUtils.createSmallButton(getTranslation("MWCustomer.Question"));
//		viewAllDetailsButton.addClickListener(e -> {
//            SpringVaadinSession.getCurrent().setAttribute("MWCustomer", entity );
//            SpringVaadinSession.getCurrent().setAttribute("PreviousPage", DeviceBindListView.class);
////			UI.getCurrent().navigate(CMSCustomerDetails.class);
//            UI.getCurrent().navigate(CustomerWizard.class);
//		});
//		viewAllDetailsButton.setWidth("250");
//		viewAllDetailsButton.addClassName("custom-primary-button");
//		viewAllDetailsButton.addClassName("list-item");
//		div.add(viewAllDetailsButton);

//		CustomListItem viewAllDetailsButtonBox = new CustomListItem("");
//		viewAllDetailsButtonBox.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//		viewAllDetailsButtonBox.getContent().setSpacing(Bottom.XS);
//		viewAllDetailsButtonBox.setPrefix(viewAllDetailsButton);
//		div.add(viewAllDetailsButtonBox);




		CustomListItem mobileNumber = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(entity.getMobileNumber()),  getTranslation("MWCustomer.mobileNumber"));
		mobileNumber.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		mobileNumber.getContent().setSpacing(Bottom.XS);
		div.add(mobileNumber);

		CustomListItem firstname = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(entity.getFirstname()),  getTranslation("MWCustomer.Firstname"));
		firstname.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		firstname.getContent().setSpacing(Bottom.XS);
		div.add(firstname);

		CustomListItem midName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(entity.getMidname()),  getTranslation("MWCustomer.midName"));
		midName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		midName.getContent().setSpacing(Bottom.XS);
		div.add(midName);

		CustomListItem lastname = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.INSTITUTION),
				textGenerator(entity.getLastname()),  getTranslation("MWCustomer.lastname"));
		lastname.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		lastname.getContent().setSpacing(Bottom.XS);
		div.add(lastname);

		CustomListItem cnic = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getCnic()),  getTranslation("MWCustomer.identification"));
		cnic.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		cnic.getContent().setSpacing(Bottom.XS);
		div.add(cnic);

		CustomListItem firstLogin = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				textGenerator(entity.getFirstLogin()),  getTranslation("MWCustomer.identification"));
		entity.getFirstLogin() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(entity.getFirstLogin().equals("1") ? true : false)).getName()) : "NA",  getTranslation("MWCustomer.firstLogin"));
		firstLogin.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		firstLogin.getContent().setSpacing(Bottom.XS);
		div.add(firstLogin);

		CustomListItem isMigrated = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getIsMigrated() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(entity.getIsMigrated().equals("1") ? true : false)).getName()) : "NA",  getTranslation("MWCustomer.isMigrated"));
		isMigrated.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		isMigrated.getContent().setSpacing(Bottom.XS);
		div.add(isMigrated);

		CustomListItem isMigrateActive = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getIsMigratedActive() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(entity.getIsMigratedActive().equals("1") ? true : false)).getName()) : "NA",  getTranslation("MWCustomer.isMigrateActive"));
		isMigrateActive.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		isMigrateActive.getContent().setSpacing(Bottom.XS);
		div.add(isMigrateActive);

		CustomListItem hasWallet = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getHasWallet() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(entity.getHasWallet().equals("1") ? true : false)).getName()) : "NA",  getTranslation("MWCustomer.hasWallet"));
		hasWallet.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		hasWallet.getContent().setSpacing(Bottom.XS);
		div.add(hasWallet);

		CustomListItem migrateBalanceEnabled = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getMigrateBalanceEnabled() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(String.valueOf(entity.getMigrateBalanceEnabled().equals("1") ? true : false)).getName()) : "NA",  getTranslation("MWCustomer.migrateBalanceEnabled"));
		migrateBalanceEnabled.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		migrateBalanceEnabled.getContent().setSpacing(Bottom.XS);
		div.add(migrateBalanceEnabled);

		CustomListItem bankNonBankClient = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				entity.getIsMigrated() != null ? getTranslation(EnumCaptions.YesNoEnum.valueOfKey(entity.getIsMigrated()).getName()) : "NA"
				makeCustomerType(entity)
				,  getTranslation("MWCustomer.customerType"));
		bankNonBankClient.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		bankNonBankClient.getContent().setSpacing(Bottom.XS);
		div.add(bankNonBankClient);

		CustomListItem status = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getStatus() != null ? getTranslation(EnumCaptions.CMSCustomerStatus.valueOfKey(entity.getStatus()).getName()) : "NA",  getTranslation("MWCustomer.status"));
		status.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		status.getContent().setSpacing(Bottom.XS);
		div.add(status);

		CustomListItem KYCStatus = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TROPHY),
				entity.getKYCStatus() != null ? entity.getKYCStatus().getName() : "",
				getTranslation("MWCustomer.KYCStatus"));
		KYCStatus.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		KYCStatus.getContent().setSpacing(Bottom.XS);
		div.add(KYCStatus);

		CustomListItem IdentificationType = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
//				entity.getIdentificationType() != null ? getTranslation(EnumCaptions.IdentificationTypeEnum.valueOfKey((entity.getIdentificationType().replaceAll(" ","")).toLowerCase()).getName()) : "",
				entity.getIdentificationType() != null ? entity.getIdentificationType() : "",
				getTranslation("MWCustomer.IdentificationType"));
		IdentificationType.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		IdentificationType.getContent().setSpacing(Bottom.XS);
		div.add(IdentificationType);

		CustomListItem Occupation = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.WORKPLACE),
				textGenerator(entity.getOccupation()),  getTranslation("MWCustomer.Occupation"));
		Occupation.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		Occupation.getContent().setSpacing(Bottom.XS);
		div.add(Occupation);

		CustomListItem DateofBirth = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.CALENDAR_CLOCK),
				entity.getDateofBirth() != null ? entity.getDateofBirth().toString() : "NA",  getTranslation("MWCustomer.DateofBirth"));
		DateofBirth.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		DateofBirth.getContent().setSpacing(Bottom.XS);
		div.add(DateofBirth);


		return div;
	}

	public String makeCustomerType(MWCustomerSearchEntity entity){
		if(entity.getIsMigrated() != null && entity.getMigrateBalanceEnabled() != null) {
			if (entity.getIsMigrated().equals("1")
					&& entity.getIsMigratedActive().equals("0")
					&& entity.getHasWallet().equals("1")
					&& entity.getMigrateBalanceEnabled().equals("0")
			) {
//				return getTranslation("MWCustomer.bankClientLoggedIn");
				return getTranslation(EnumCaptions.CustomerType.bankClientLoggedIn.getName());
			}
			else if (entity.getIsMigrated().equals("1")
					&& entity.getIsMigratedActive().equals("1")
					&& entity.getHasWallet().equals("0")
					&& entity.getMigrateBalanceEnabled().equals("0")
			) {
//				return getTranslation("MWCustomer.bankClientNotLoggedIn");
				return getTranslation(EnumCaptions.CustomerType.bankClientNotLoggedIn.getName());
			}
			else if (entity.getIsMigrated().equals("1")
					&& entity.getIsMigratedActive().equals("0")
					&& entity.getHasWallet().equals("1")
					&& entity.getMigrateBalanceEnabled().equals("1")
			) {
//				return getTranslation("MWCustomer.nonBankClientLoggedIn");
				return getTranslation(EnumCaptions.CustomerType.nonBankClientLoggedIn.getName());
			}
			else if (entity.getIsMigrated().equals("1")
					&& entity.getIsMigratedActive().equals("1")
					&& entity.getHasWallet().equals("0")
					&& entity.getMigrateBalanceEnabled().equals("1")
			) {
//				return getTranslation("MWCustomer.nonBankClientNotLoggedIn");
				return getTranslation(EnumCaptions.CustomerType.nonBankClientNotLoggedIn.getName());
			}
			else if (entity.getIsMigrated().equals("0")
//					&& entity.getIsMigratedActive().equals("0")
					&& entity.getHasWallet().equals("1")
//					&& entity.getMigrateBalanceEnabled().equals("0")
			) {
//				return getTranslation("MWCustomer.signUpCustomer");
				return getTranslation(EnumCaptions.CustomerType.signUpCustomer.getName());
			}
			else {
				return "NA";
			}
		}else{
			return "NA";
		}
	}

	public String textGenerator(String text){
		return (text != null && !text.equals("") )? text : "NA";
	}

//    public Button getViewAllDetailsButton() {
//        return viewAllDetailsButton;
//    }
//
//    public void setViewAllDetailsButton(Button viewAllDetailsButton) {
//        this.viewAllDetailsButton = viewAllDetailsButton;
//    }
}
