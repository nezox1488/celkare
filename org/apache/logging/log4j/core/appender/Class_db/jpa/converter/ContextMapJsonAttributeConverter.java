package org.apache.logging.log4j.core.appender.db.jpa.converter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/converter/ContextMapJsonAttributeConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ContextMapJsonAttributeConverter implements javax.persistence.AttributeConverter {

    // ========== ПОЛЯ ==========
    static final com.fasterxml.jackson.databind.ObjectMapper OBJECT_MAPPER;

    // ========== МЕТОДЫ ==========

    public ContextMapJsonAttributeConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String convertToDatabaseColumn(java.util.Map arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Failed to convert map to JSON ..."
        // Вызовы методов: com.fasterxml.jackson.databind.ObjectMapper.writeValueAsString, javax.persistence.PersistenceException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextMapJsonAttributeConverter.OBJECT_MAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map convertToEntityAttribute(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Failed to convert JSON string ..."
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.core.appender.db.jpa.converter.ContextMapJsonAttributeConverter$1.<init>, com.fasterxml.jackson.databind.ObjectMapper.readValue, javax.persistence.PersistenceException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextMapJsonAttributeConverter.OBJECT_MAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToEntityAttribute(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextMapJsonAttributeConverter.convertToEntityAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToDatabaseColumn(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextMapJsonAttributeConverter.convertToDatabaseColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
