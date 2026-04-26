package org.apache.logging.log4j.core.appender.db.jpa.converter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/converter/ContextStackJsonAttributeConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ContextStackJsonAttributeConverter implements javax.persistence.AttributeConverter {

    // ========== МЕТОДЫ ==========

    public ContextStackJsonAttributeConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String convertToDatabaseColumn(org.apache.logging.log4j.ThreadContext$ContextStack arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Failed to convert stack list t..."
        // Вызовы методов: org.apache.logging.log4j.ThreadContext$ContextStack.asList, com.fasterxml.jackson.databind.ObjectMapper.writeValueAsString, javax.persistence.PersistenceException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextMapJsonAttributeConverter.OBJECT_MAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack convertToEntityAttribute(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "Failed to convert JSON string ..."
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.core.appender.db.jpa.converter.ContextStackJsonAttributeConverter$1.<init>, com.fasterxml.jackson.databind.ObjectMapper.readValue, javax.persistence.PersistenceException.<init>, org.apache.logging.log4j.spi.DefaultThreadContextStack.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextMapJsonAttributeConverter.OBJECT_MAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToEntityAttribute(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextStackJsonAttributeConverter.convertToEntityAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToDatabaseColumn(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextStackJsonAttributeConverter.convertToDatabaseColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
