package com.gmail.moeez.spring.ui.components.reportSchedulerDefinitionEditor;
import com.gmail.moeez.spring.Backend.Repositories.RepSchedulerDefinitionRepository;
import com.gmail.moeez.spring.Backend.Models.RepSchedulerDefinition;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.KeyNotifier;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.UIScope;
import org.springframework.beans.factory.annotation.Autowired;

@SpringComponent
@UIScope
public class repSchedulerDefinitionEditor extends VerticalLayout implements KeyNotifier {

    private final RepSchedulerDefinitionRepository repository;
    private ChangeHandler changeHandler;
    private RepSchedulerDefinition repSchedulerDefinition;

    TextField userReportName = new TextField("User Report Name");
    TextField scheduleDT = new TextField("Schedule Date Time");
    TextField userReportID = new TextField("User Defined Report ID");

    Button save = new Button("Save", VaadinIcon.CHECK.create());
    Button cancel = new Button("Cancel");
    Button delete = new Button("Delete", VaadinIcon.TRASH.create());
    HorizontalLayout actions = new HorizontalLayout(save, cancel, delete);

    Binder<RepSchedulerDefinition> binder = new Binder<>(RepSchedulerDefinition.class);


    @Autowired
    public repSchedulerDefinitionEditor(RepSchedulerDefinitionRepository repository) {
        this.repository = repository;

        add(userReportName, scheduleDT, userReportID, actions);

        binder.bindInstanceFields(this);

        setSpacing(true);

        save.getElement().getThemeList().add("primary");
        delete.getElement().getThemeList().add("error");

        addKeyPressListener(Key.ENTER, e -> save());

        save.addClickListener(e -> save());
        delete.addClickListener(e -> delete());
        cancel.addClickListener(e -> editRepSchedulerDefinition(repSchedulerDefinition));
        setVisible(false);
    }

    void delete() {
        repository.delete(repSchedulerDefinition);
        changeHandler.onChange();
    }

    void save() {
        repository.save(repSchedulerDefinition);
        changeHandler.onChange();
    }

    public interface ChangeHandler {
        void onChange();
    }

    public final void editRepSchedulerDefinition(RepSchedulerDefinition c) {
        if (c == null) {
            setVisible(false);
            return;
        }
        final boolean persisted = c.getId() != null;
        if (persisted) {
            repSchedulerDefinition = repository.findById(c.getId()).get();
        } else {
            repSchedulerDefinition = c;
        }

        cancel.setVisible(persisted);
        binder.setBean(repSchedulerDefinition);
        setVisible(true);
        userReportName.focus();
    }

    public void setChangeHandler(ChangeHandler h) {
        changeHandler = h;
    }
}