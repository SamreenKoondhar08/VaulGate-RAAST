package com.gmail.moeez.spring.ui.util;

import com.vaadin.flow.data.binder.Result;
import com.vaadin.flow.data.binder.ValueContext;
import com.vaadin.flow.data.converter.Converter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TimeTextToLongConverter implements Converter<String, Long> {

    private final String errorMessage;

    private static final Pattern TIME_PATTERN = Pattern.compile("^([0-1]?[0-9]|2[0-3])([0-5][0-9])([0-5][0-9])$|^\\d{6}$");


    public TimeTextToLongConverter(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public Result<Long> convertToModel(String fieldValue, ValueContext context) {
        if (fieldValue == null || fieldValue.trim().isEmpty()) {
            return Result.ok(null);
        }

        String cleanedValue = fieldValue.trim();

        if (cleanedValue.length() != 6) {
            return Result.error(errorMessage);
        }

        try {
            Long timeLong = Long.parseLong(cleanedValue);

            // Time ki basic range validation
            // Agar time Long format mein hai (HHMMSS) toh max value 235959 se kam honi chahiye.
            if (timeLong < 0 || timeLong > 235959) {
                return Result.error(errorMessage);
            }

            // Abhi bhi pattern matching se robust validation kar sakte hain, lekin
            // agar aapka input system HHMMSS ki guarantee deta hai, toh yeh theek hai.
            // Agar aapke time mein sirf HHMMSS format chalta hai, toh neeche di gayi validation use karein.
            Matcher matcher = TIME_PATTERN.matcher(cleanedValue);
            if (!matcher.matches()) {
                return Result.error(errorMessage + " (Format should be HHMMSS and valid time.)");
            }

            return Result.ok(timeLong);

        } catch (NumberFormatException e) {
            return Result.error(errorMessage);
        }
    }

    @Override
    public String convertToPresentation(Long aLong, ValueContext context) {
        if (aLong == null) {
            return "";
        }
        // Long value ko 6 digit string format (HHMMSS) mein wapas karna
        return String.format("%06d", aLong);
    }
}