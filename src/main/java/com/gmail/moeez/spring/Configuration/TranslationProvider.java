package com.gmail.moeez.spring.Configuration;

import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.vaadin.flow.i18n.I18NProvider;
import com.vaadin.flow.spring.SpringVaadinSession;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import static java.util.Arrays.asList;
import static java.util.Collections.unmodifiableList;
import static java.util.Locale.*;
import static java.util.ResourceBundle.getBundle;

public class TranslationProvider implements I18NProvider {
    public static final String RESOURCE_BUNDLE_NAME = "application-language";
    private static final ResourceBundle RESOURCE_BUNDLE_EN = getBundle(RESOURCE_BUNDLE_NAME , ENGLISH);
    private static final ResourceBundle RESOURCE_BUNDLE_FR = getBundle(RESOURCE_BUNDLE_NAME , FRENCH);
    private static final ResourceBundle RESOURCE_BUNDLE_DE = getBundle(RESOURCE_BUNDLE_NAME , GERMAN);
    private static final List providedLocales = unmodifiableList(asList(ENGLISH , GERMAN, FRENCH));

    protected MyLogger Logger = MyLogger.getLogger(TranslationProvider.class);


    public TranslationProvider() {
    }

    public TranslationProvider(Locale locale) {

    }

    @Override
    public List<Locale> getProvidedLocales() {
        return providedLocales;
    }

    @Override
    public String getTranslation(String key, Locale locale, Object... params) {
        if(SpringVaadinSession.getCurrent().getAttribute("language") != null) {
            locale = (Locale) SpringVaadinSession.getCurrent().getAttribute("language");
        }else{
//            locale = ENGLISH;
            locale = FRENCH;
        }

//        ResourceBundle resourceBundle = RESOURCE_BUNDLE_EN;
        ResourceBundle resourceBundle = RESOURCE_BUNDLE_FR;

        if (GERMAN.equals(locale)) {
            resourceBundle = RESOURCE_BUNDLE_DE;
        }

        if (FRENCH.equals(locale)) {
            resourceBundle = RESOURCE_BUNDLE_FR;
        }

        if (ENGLISH.equals(locale)) {
            resourceBundle = RESOURCE_BUNDLE_EN;
        }

        if (! resourceBundle.containsKey(key)) {
//            Logger.info("missing resource key (i18n) " + key);
            return key + " - " + locale;
        } else {
            return (resourceBundle.containsKey(key)) ? resourceBundle.getString(key) : key;
        }
    }

}
