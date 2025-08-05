package com.example.excelimporter.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Converter(autoApply = false)
public class MonthAbbrevConverter implements AttributeConverter<Month, String> {

    private static final DateTimeFormatter ABBREV =
            DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH);

    @Override
    public String convertToDatabaseColumn(Month attribute) {
        return attribute == null
                ? null
                : attribute.getDisplayName(java.time.format.TextStyle.SHORT, Locale.ENGLISH);
    }

    @Override
    public Month convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) return null;
        return Month.from(ABBREV.parse(dbData));
    }
}

