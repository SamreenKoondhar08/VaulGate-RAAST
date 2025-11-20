package com.gmail.moeez.spring.ui.views.UserManagement.Users;


import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Models.User.UserRoles;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserPwdPolicyImplementation;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.UserRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.AccessService;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.components.ExpelUserComponent.ExpelUserComponent;
import com.gmail.moeez.spring.ui.components.detailsdrawer.DetailsDrawer;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.views.UserManagement.Roles.UserRolePermissionsExcelReport;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@CssImport("./styles/components/details-drawer.css")
public class UsersSliderDetails extends Div {
	private MyLogger Logger = MyLogger.getLogger(UsersSliderDetails.class);
	private UserRepositoryImplementation userRepositoryImplementation;
	private UserPwdPolicyImplementation userPwdPolicyImplementation;
    private DataProvider dataProvider;
    private DetailsDrawer detailsDrawer;
	//region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
	/*Added to show the user permission*/
	private User user;
	//endregion

	public UsersSliderDetails(User entity, UserRepositoryImplementation userRepositoryImplementation, UserPwdPolicyImplementation userPwdPolicyImplementation, DataProvider dataProvider, DetailsDrawer detailsDrawer) {
		try {
            Logger.info("Users Slider Details started for entity:" + entity.getUsername() + "\n");

            this.userPwdPolicyImplementation = userPwdPolicyImplementation;
			this.userRepositoryImplementation = userRepositoryImplementation;
            this.dataProvider = dataProvider;
            this.detailsDrawer = detailsDrawer;
			//region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
			/*Added to show the user permission*/
			this.user = entity;
			//endregion

			add(createDivSection(entity));
		}catch(Exception e){
			Logger.error("Error in attaching view(UsersSliderDetails) : \n" + ExceptionUtils.getStackTrace(e));
		}
	}


	private Div createDivSection(User entity){
		Div div = new Div();

		Button EditButton = UIUtils.createSmallButton(getTranslation("main.Edit"));
		EditButton.setDisableOnClick(true);
		EditButton.addClickListener(e -> {
			Logger.info("The Edit button is pressed \n");
			entity.setAllAllowedPermissions(getAllowedPermissions(entity));

			if(UserService.isRoot(entity)){
                /**
                 * If entity is root privilege than check if the logged in user has root privileges
                 */
				if(UserService.isRoot((User)SpringVaadinSession.getCurrent().getAttribute("User"))){
					SpringVaadinSession.getCurrent().setAttribute("UserVariable", entity);
					SpringVaadinSession.getCurrent().setAttribute("PreviousPage", UsersListView.class);
					UI.getCurrent().navigate(UserAddEditForm.class);
				}else{
					presentUnsucessfulNotification("User.rootUserEditAllow.message");
				}
			}else{
				SpringVaadinSession.getCurrent().setAttribute("UserVariable", entity);
				SpringVaadinSession.getCurrent().setAttribute("PreviousPage", UsersListView.class);
				UI.getCurrent().navigate(UserAddEditForm.class);
			}



			EditButton.setEnabled(true);


		});
		EditButton.setWidth("250");
		EditButton.addClassName("custom-primary-button");
		EditButton.addClassName("list-item");
		EditButton.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_CREATE) || UserSessionUtility.checkUserHasPermission(Access.VDN_USER_EDIT) || UserService.isRoot((User)SpringVaadinSession.getCurrent().getAttribute("User")));

		CustomListItem EditButtonBox = new CustomListItem("");
		EditButtonBox.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		EditButtonBox.getContent().setSpacing(Bottom.XS);
		EditButtonBox.setPrefix(EditButton);
		div.add(EditButtonBox);


		/**
		 * Password Update Button Block
		 */
		Button PasswordUpdateButton = UIUtils.createSmallButton(getTranslation("User.changePassword"));
		PasswordUpdateButton.setDisableOnClick(true);
		PasswordUpdateButton.addClickListener(e -> {
			Logger.info("The change password Button is pressed \n");
			entity.setAllAllowedPermissions(getAllowedPermissions(entity));

			if(UserService.isRoot(entity) ){
			    /**
                 * If entity is root privilege than check if the logged in user has root privileges
                 */
				if(UserService.isRoot((User)SpringVaadinSession.getCurrent().getAttribute("User"))){
					ChangePasswordDialog changePasswordDialog = new ChangePasswordDialog(entity, this.userRepositoryImplementation, this. userPwdPolicyImplementation);
					changePasswordDialog.setOpened(true);
				}else{
					presentUnsucessfulNotification("User.rootUserEditAllow.message");
				}
			}else{
                ChangePasswordDialog changePasswordDialog = new ChangePasswordDialog(entity, this.userRepositoryImplementation, this. userPwdPolicyImplementation);
                changePasswordDialog.setOpened(true);
			}


				PasswordUpdateButton.setEnabled(true);


		});
		PasswordUpdateButton.setWidth("250");
		PasswordUpdateButton.addClassName("custom-primary-button");
		PasswordUpdateButton.addClassName("list-item");
		PasswordUpdateButton.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_CHANGE_PWD) || UserService.isRoot((User)SpringVaadinSession.getCurrent().getAttribute("User")));

		CustomListItem PasswordUpdateButtonBox = new CustomListItem("");
		PasswordUpdateButtonBox.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		PasswordUpdateButtonBox.getContent().setSpacing(Bottom.XS);
		PasswordUpdateButtonBox.setPrefix(PasswordUpdateButton);
		div.add(PasswordUpdateButtonBox);

		/**
		 * Expel Users Button Block
		 */
		Button ExpelUsersButton = UIUtils.createSmallButton(getTranslation("User.expelUserSession"));
		ExpelUsersButton.setDisableOnClick(true);
		ExpelUsersButton.addClickListener(e -> {
			Logger.info("The ExpelUserSession Button is pressed \n");
			entity.setAllAllowedPermissions(getAllowedPermissions(entity));

			if(UserService.isRoot(entity) ){
				/**
				 * If entity is root privilege than check if the logged in user has root privileges
				 */
				if(UserService.isRoot((User)SpringVaadinSession.getCurrent().getAttribute("User"))){
					ExpelUserComponent expelUserComponent = new ExpelUserComponent(this.userRepositoryImplementation, entity, this.dataProvider, this.detailsDrawer);
					expelUserComponent.setOpened(true);

				}else{
					presentUnsucessfulNotification("User.rootUserEditAllow.message");
				}
			}else{
				ExpelUserComponent expelUserComponent = new ExpelUserComponent(this.userRepositoryImplementation, entity,this.dataProvider, this.detailsDrawer);
				expelUserComponent.setOpened(true);
			}

			ExpelUsersButton.setEnabled(true);

		});
		ExpelUsersButton.setWidth("250");
		ExpelUsersButton.addClassName("custom-primary-button");
		ExpelUsersButton.addClassName("list-item");
		ExpelUsersButton.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_EXPEL_USER) || UserService.isRoot((User)SpringVaadinSession.getCurrent().getAttribute("User")) );
//		div.add(viewAllDetailsButton);

		CustomListItem ExpelUsersButtonBox = new CustomListItem("");
		ExpelUsersButtonBox.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		ExpelUsersButtonBox.getContent().setSpacing(Bottom.XS);
		ExpelUsersButtonBox.setPrefix(ExpelUsersButton);
		div.add(ExpelUsersButtonBox);

		//region Anas For ticket VI-RAW-202111171 on 4 Jan 2022
		/*Added By Anas */
		CustomListItem userRolesPermissionsButtonBox = new CustomListItem("");
		userRolesPermissionsButtonBox.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		userRolesPermissionsButtonBox.getContent().setSpacing(Bottom.XS);
		userRolesPermissionsButtonBox.setPrefix(new UserRolePermissionsExcelReport().createDownloadButtonForUser(this.userRepositoryImplementation,this.user));
		div.add(userRolesPermissionsButtonBox);

		//endregion


		CustomListItem firstName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getFirstName())
				, getTranslation("User.firstName")
		);
		firstName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		firstName.getContent().setSpacing(Bottom.XS);
		div.add(firstName);

		CustomListItem lastName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getFirstName())
				, getTranslation("User.lastName")
		);
		lastName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		lastName.getContent().setSpacing(Bottom.XS);
		div.add(lastName);

		CustomListItem fatherName = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getFirstName())
				, getTranslation("User.fatherName")
		);
		fatherName.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		fatherName.getContent().setSpacing(Bottom.XS);
		div.add(fatherName);

		CustomListItem personnelCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getFirstName())
				, getTranslation("User.personnelCode")
		);
		personnelCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		personnelCode.getContent().setSpacing(Bottom.XS);
		div.add(personnelCode);

		CustomListItem nationalCode = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getFirstName())
				, getTranslation("User.nationalCode")
		);
		nationalCode.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		nationalCode.getContent().setSpacing(Bottom.XS);
		div.add(nationalCode);

		CustomListItem status = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getStatus() != null
						?   getTranslation(EnumCaptions.UIUserStatusEnum.valueOfKey(String.valueOf(entity.getStatus())).getName()) // <--- Yahan ActiveInactiveEnum ko UIUserStatusEnum se badal diya gaya hai
						: "NA"
				, getTranslation("User.status")
		);
		status.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		status.getContent().setSpacing(Bottom.XS);
		div.add(status);

		CustomListItem lastIp = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getLastIp() != null
						?  entity.getLastIp()
						: "NA"
				, getTranslation("User.lastIp")
		);
		lastIp.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		lastIp.getContent().setSpacing(Bottom.XS);
		div.add(lastIp);

		CustomListItem creatorUser = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getCreatorUser() != null
						? entity.getCreatorUser().getUsername()
						: "NA"
				, getTranslation("User.creatorUser")
		);
		creatorUser.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		creatorUser.getContent().setSpacing(Bottom.XS);
		div.add(creatorUser);


		CustomListItem createdDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getCreatedDateTime() != null
						? entity.getCreatedDateTime().format(
				DateTimeFormatter.ofPattern(
						"MMM dd, YYYY HH:mm:ss",
						SpringVaadinSession.getCurrent().getAttribute("language") != null
								? ((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))
								: Locale.ENGLISH
				)
			) : "NA"
				, getTranslation("User.createdDateTime")
		);
		createdDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		createdDateTime.getContent().setSpacing(Bottom.XS);
		div.add(createdDateTime);

		CustomListItem lastLoginDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getLastLoginDateTime() != null
						? entity.getLastLoginDateTime().format(
						DateTimeFormatter.ofPattern(
								"MMM dd, YYYY HH:mm:ss",
								SpringVaadinSession.getCurrent().getAttribute("language") != null
										? ((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))
										: Locale.ENGLISH
						)
				) : "NA"
				, getTranslation("User.lastLoginDateTime")
		);
		lastLoginDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		lastLoginDateTime.getContent().setSpacing(Bottom.XS);
		div.add(lastLoginDateTime);

		CustomListItem lastEnabledDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getLastEnabledDateTime() != null
						? entity.getLastEnabledDateTime().format(
						DateTimeFormatter.ofPattern(
								"MMM dd, YYYY HH:mm:ss",
								SpringVaadinSession.getCurrent().getAttribute("language") != null
										? ((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))
										: Locale.ENGLISH
						)
				) : "NA"
				, getTranslation("User.lastEnabledDateTime")
		);
		lastEnabledDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		lastEnabledDateTime.getContent().setSpacing(Bottom.XS);
		div.add(lastEnabledDateTime);

		CustomListItem lastChgPassDateTime = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getLastChgPassDateTime() != null
						? entity.getLastChgPassDateTime().format(
						DateTimeFormatter.ofPattern(
								"MMM dd, YYYY HH:mm:ss",
								SpringVaadinSession.getCurrent().getAttribute("language") != null
										? ((Locale)SpringVaadinSession.getCurrent().getAttribute("language"))
										: Locale.ENGLISH
						)
				) : "NA"
				, getTranslation("User.lastChgPassDateTime")
		);
		lastChgPassDateTime.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		lastChgPassDateTime.getContent().setSpacing(Bottom.XS);
		div.add(lastChgPassDateTime);

		return div;
	}

	public String textGenerator(String text){
		return (text != null && !text.equals("") )? text : "NA";
	}

	public byte[] getAllowedPermissions(User user){
		byte[] allowed = AccessService.getPermissionsBytes(user.getPermissions());

		List<Role> roles = new ArrayList<>();
		for(UserRoles userRoles : user.getUserRoles()){
			roles.add(userRoles.getRoles());
		}

		for (Role role : roles)
			allowed = AccessService.addPermissions(allowed, role.getPermissions());

		return allowed;
	}

	private void presentUnsucessfulNotification(String message){
		Notification notification = new Notification();
		notification.setPosition(Notification.Position.BOTTOM_END);
		notification.setThemeName(NotificationVariant.LUMO_ERROR.getVariantName());
		notification.setDuration(10000);
		notification.setText("Error: " + getTranslation(message));
		notification.setOpened(true);
	}
}
