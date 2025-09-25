package com.gmail.moeez.spring.ui.views.SecurityQuestions.SecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.SecurityQuestions;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.ui.components.CustomListItem;
import com.gmail.moeez.spring.ui.layout.size.Bottom;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.FlexWrap;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class SecurityQuestionsSliderDetails extends Div {
    private MyLogger Logger = MyLogger.getLogger(SecurityQuestionsSliderDetails.class);

    public SecurityQuestionsSliderDetails(SecurityQuestions entity) {
        try {
            add(createDivSection(entity));
        } catch (Exception e) {
            Logger.error("Error in attaching SecurityQuestionsSliderDetails : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(SecurityQuestions entity) {
        Div div = new Div();

        CustomListItem question = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.QUESTION_CIRCLE),
                entity.getQuestion() != null ? entity.getQuestion() : "NA",  getTranslation("SecurityQuestions.question"));
        question.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        question.getContent().setSpacing(Bottom.XS);
        question.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(question);

        CustomListItem questionFrench = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.QUESTION_CIRCLE_O),
                entity.getFrQuestion() != null ? entity.getFrQuestion() : "NA",  getTranslation("SecurityQuestions.frQuestion"));
        questionFrench.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        questionFrench.getContent().setSpacing(Bottom.XS);
        questionFrench.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(questionFrench);

        CustomListItem description = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.PAINT_ROLL),
                entity.getDescription() != null ? entity.getDescription() : "NA",  getTranslation("SecurityQuestions.description"));
        description.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        description.getContent().setSpacing(Bottom.XS);
        description.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(description);


        return div;
    }



    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }
}
