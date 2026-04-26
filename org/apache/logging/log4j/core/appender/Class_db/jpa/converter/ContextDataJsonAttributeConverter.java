package org.apache.logging.log4j.core.appender.db.jpa.converter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/converter/ContextDataJsonAttributeConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ContextDataJsonAttributeConverter implements javax.persistence.AttributeConverter {

    // ========== ПОЛЯ ==========
    static final com.fasterxml.jackson.databind.ObjectMapper OBJECT_MAPPER;

    // ========== МЕТОДЫ ==========

    public ContextDataJsonAttributeConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String convertToDatabaseColumn(org.apache.logging.log4j.util.ReadOnlyStringMap arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Failed to convert contextData ..."
        // Вызовы методов: com.fasterxml.jackson.databind.ObjectMapper.getNodeFactory, com.fasterxml.jackson.databind.node.JsonNodeFactory.objectNode, org.apache.logging.log4j.core.appender.db.jpa.converter.ContextDataJsonAttributeConverter$1.<init>, org.apache.logging.log4j.util.ReadOnlyStringMap.forEach, com.fasterxml.jackson.databind.ObjectMapper.writeValueAsString
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextDataJsonAttributeConverter.OBJECT_MAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.util.ReadOnlyStringMap convertToEntityAttribute(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "Failed to convert JSON string ..."
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData, com.fasterxml.jackson.databind.ObjectMapper.readTree, com.fasterxml.jackson.databind.node.ObjectNode.fields, java.util.Iterator.hasNext
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextDataJsonAttributeConverter.OBJECT_MAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToEntityAttribute(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextDataJsonAttributeConverter.convertToEntityAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToDatabaseColumn(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.ContextDataJsonAttributeConverter.convertToDatabaseColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
