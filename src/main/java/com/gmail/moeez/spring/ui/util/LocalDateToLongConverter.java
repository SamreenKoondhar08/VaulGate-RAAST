package com.gmail.moeez.spring.ui.util;
import com.vaadin.flow.data.binder.Result;
import com.vaadin.flow.data.binder.ValueContext;
import com.vaadin.flow.data.converter.Converter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;


public class LocalDateToLongConverter implements Converter<LocalDate, Long> {

    private final String errorMessage;

    public LocalDateToLongConverter(String errorMessage) {
        this.errorMessage = Objects.requireNonNull(errorMessage, "Error message must not be null");
    }

    @Override
    public Result<Long> convertToModel(LocalDate value, ValueContext context) {
        if (value == null) {
            return Result.ok(null);
        }
        try {

            long dateAsLong = Long.parseLong(value.format(DateTimeFormatter.ofPattern("yyyyMMdd")));
            return Result.ok(dateAsLong);
        } catch (Exception e) {
            return Result.error(errorMessage);
        }
    }

    @Override
    public LocalDate convertToPresentation(Long value, ValueContext context) {
        if (value == null) {
            return null;
        }
        try {

            return LocalDate.parse(String.valueOf(value), DateTimeFormatter.ofPattern("yyyyMMdd"));
        } catch (Exception e) {

            return null;
        }
    }
}
