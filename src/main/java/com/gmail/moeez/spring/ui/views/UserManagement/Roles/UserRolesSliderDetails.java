package com.gmail.moeez.spring.ui.views.UserManagement.Roles;


import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.UserService;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel.RoleFormDialog;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.services.BackEndUtility.UserSessionUtility;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.lang3.exception.ExceptionUtils;

@CssImport("./styles/components/details-drawer.css")
public class UserRolesSliderDetails extends Div {
	protected MyLogger Logger = MyLogger.getLogger(UserRolesSliderDetails.class);
	private RoleRepositoryImplementation roleRepositoryImplementation;

	public UserRolesSliderDetails(RoleRepositoryImplementation roleRepositoryImplementation, Role entity) {
		try {
			Logger.info("Roles Slider Details started for entity : " + entity.getName() + "\n");

			add(createDivSection(roleRepositoryImplementation, entity));
		}catch(Exception e){
			Logger.error("Error in attaching view(Roles Slider Details) : \n" + ExceptionUtils.getStackTrace(e));
		}
	}


	private Div createDivSection(RoleRepositoryImplementation roleRepositoryImplementation, Role entity){
		Div div = new Div();

		Button editRoleButton = UIUtils.createSmallButton(getTranslation("main.Edit"));
		editRoleButton.setDisableOnClick(true);
		editRoleButton.addClickListener(e -> {
			Logger.info("The RoleEditform started  \n");

			RoleFormDialog roleFormDialog = new RoleFormDialog(roleRepositoryImplementation, entity,editRoleButton);

			roleFormDialog.addDetachListener(event -> {
				editRoleButton.setEnabled(true);
			});

			// 👈 FIX: Null check added for entity.getName()
			if(entity.getName() != null && entity.getName().equals("root")){
				/**
				 * If entity is root privilege than check if the logged in user has root privileges
				 */
				if(UserService.isRoot((User) SpringVaadinSession.getCurrent().getAttribute("User"))){
					roleFormDialog.setOpened(true);
				}else{
					presentUnsucessfulNotification("User.rootRoleEditAllow.message");
				}
			}else{
				// Agar name null hai, ya "root" nahi hai, toh form open kar do
				roleFormDialog.setOpened(true);
			}
		});
		editRoleButton.setWidth("250");
		editRoleButton.addClassName("custom-primary-button");
		editRoleButton.addClassName("list-item");
		editRoleButton.setVisible(UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_CREATE) || UserSessionUtility.checkUserHasPermission(Access.VDN_USER_ROLE_EDIT));
//     div.add(editRoleButton);

		CustomListItem editRoleButtonBox = new CustomListItem("");
		editRoleButtonBox.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		editRoleButtonBox.getContent().setSpacing(Bottom.XS);
		editRoleButtonBox.setPrefix(editRoleButton);
		div.add(editRoleButtonBox);


		CustomListItem name = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				textGenerator(entity.getName())
				, getTranslation("Role.roleName")
		);
		name.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		name.getContent().setSpacing(Bottom.XS);
		div.add(name);

		CustomListItem status = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getStatus() != null
						? getTranslation(EnumCaptions.ActiveInactiveEnum.valueOfKey(entity.getStatus()).getName())
						: "NA"
				, getTranslation("Role.status")
		);
		status.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		status.getContent().setSpacing(Bottom.XS);
		div.add(status);

		CustomListItem creatorUser = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.TICKET),
				entity.getCreatorUser() != null
						? entity.getCreatorUser().getUsername()
						: "NA"
				, getTranslation("Role.creatorUser")
		);
		creatorUser.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
		creatorUser.getContent().setSpacing(Bottom.XS);
		div.add(creatorUser);


		return div;
	}

	public String textGenerator(String text){
		return (text != null && !text.equals("") )? text : "NA";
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