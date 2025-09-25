package com.gmail.moeez.spring.ui.components.RoleTreeSelectionPanel;

import com.gmail.moeez.spring.Backend.Models.User.Role;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.RoleRepositoryImplementation;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.*;
import com.gmail.moeez.spring.ui.components.FlexBoxLayout;
import com.gmail.moeez.spring.ui.layout.size.Vertical;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.BorderRadius;
import com.gmail.moeez.spring.ui.util.css.FlexDirection;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

@CssImport("./styles/styles.css")
public class RoleFormDialog extends Dialog {
    private MyLogger Logger = MyLogger.getLogger(RoleFormDialog.class);
    private Button closeDialog = UIUtils.createTertiaryInlineButton(VaadinIcon.CLOSE);


    public RoleFormDialog(RoleRepositoryImplementation roleRepositoryImplementation, Role role , Button AddRecord) {
        try {
//            UIUtils.setShadow(Shadow.M, this.closeDialog);
            UIUtils.setTextColor("rgb(192, 38, 33)", this.closeDialog);
            UIUtils.setBorderRadius(BorderRadius.M, this.closeDialog);
            this.closeDialog.setHeight("2px");
            this.closeDialog.setWidth("2px");
            this.closeDialog.getStyle().set("marginLeft","10px");
            this.closeDialog.addClickListener(event -> {

              AddRecord.setEnabled(true);

                this.setOpened(false);
            });


            FlexBoxLayout boxLayout = new FlexBoxLayout(
                    this.closeDialog,
                    role.getId() != null ? new H4(getTranslation("Role.editRole")) : new H4(getTranslation("Role.addRole")),
                    new RoleAddEditComponent(roleRepositoryImplementation, role,this)
            );
            boxLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
            boxLayout.setAlignItems(FlexComponent.Alignment.CENTER);
            boxLayout.setFlexDirection(FlexDirection.COLUMN);
            boxLayout.setAlignSelf(FlexComponent.Alignment.START, this.closeDialog);
            boxLayout.setOverflow(Overflow.HIDDEN);
            boxLayout.setPadding(Vertical.S);

            this.setHeightFull();
            this.setWidth("600px");
//            this.setWidthFull();
            this.setCloseOnEsc(true);
            this.setCloseOnOutsideClick(false);
            this.add(boxLayout);

        }catch(Exception e){
            Logger.error("Error making Role Selection Panel Dialog: " + ExceptionUtils.getStackTrace(e));
        }
    }
}
