package com.gmail.moeez.spring.ui.views.SecurityQuestions.CustomerSecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.CustomerSecurityQuestions;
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

public class CustomerSecurityQuestionsSliderDetails extends Div {
    private MyLogger Logger = MyLogger.getLogger(CustomerSecurityQuestionsSliderDetails.class);

    public CustomerSecurityQuestionsSliderDetails(CustomerSecurityQuestions entity) {
        try {
            add(createDivSection(entity));
        } catch (Exception e) {
            Logger.error("Error in attaching CustomerSecurityQuestionsSliderDetails : \n" + ExceptionUtils.getStackTrace(e));
        }
    }

    private Div createDivSection(CustomerSecurityQuestions entity) {
        Div div = new Div();

        CustomListItem mwCustomer = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.USER_CARD),
                entity.getMwCustomer() != null ? entity.getMwCustomer().getUsername() : "NA",  getTranslation("CustomerSecurityQuestions.mwCustomer"));
        mwCustomer.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        mwCustomer.getContent().setSpacing(Bottom.XS);
        mwCustomer.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(mwCustomer);

        CustomListItem questionFrench = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.QUESTION_CIRCLE_O),
                entity.getSecurityQuestions() != null ? entity.getSecurityQuestions().getFrQuestion() : "NA",  getTranslation("CustomerSecurityQuestions.securityQuestionsFrench"));
        questionFrench.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        questionFrench.getContent().setSpacing(Bottom.XS);
        questionFrench.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(questionFrench);

        CustomListItem questionEnglish = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.QUESTION_CIRCLE_O),
                entity.getSecurityQuestions() != null ? entity.getSecurityQuestions().getQuestion() : "NA",  getTranslation("CustomerSecurityQuestions.securityQuestionsEnglish"));
        questionEnglish.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        questionEnglish.getContent().setSpacing(Bottom.XS);
        questionEnglish.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(questionEnglish);
        ///// hiba 7 Nov
        //// hiding it for confidentiality

//        CustomListItem answer = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.PAINT_ROLL),
//                entity.getAnswer() != null ? entity.getAnswer() : "NA",  getTranslation("CustomerSecurityQuestions.answer"));
//        answer.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
//        answer.getContent().setSpacing(Bottom.XS);
//        answer.getContent().setFlexWrap(FlexWrap.WRAP);
//        div.add(answer);

        CustomListItem questionOrder = new CustomListItem(UIUtils.createTertiaryIcon(VaadinIcon.PAINT_ROLL),
                entity.getQuestionOrder() != null ? entity.getQuestionOrder() : "NA",  getTranslation("CustomerSecurityQuestions.questionOrder"));
        questionOrder.getContent().setAlignItems(FlexComponent.Alignment.BASELINE);
        questionOrder.getContent().setSpacing(Bottom.XS);
        questionOrder.getContent().setFlexWrap(FlexWrap.WRAP);
        div.add(questionOrder);

        return div;
    }

    public String textGenerator(String text){
        return (text != null && !text.equals("") )? text : "NA";
    }
}
