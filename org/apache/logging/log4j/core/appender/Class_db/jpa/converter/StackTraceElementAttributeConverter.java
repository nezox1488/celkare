package org.apache.logging.log4j.core.appender.db.jpa.converter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/converter/StackTraceElementAttributeConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StackTraceElementAttributeConverter implements javax.persistence.AttributeConverter {

    // ========== ПОЛЯ ==========
    private static final int UNKNOWN_SOURCE = -1;
    private static final int NATIVE_METHOD = -2;

    // ========== МЕТОДЫ ==========

    public StackTraceElementAttributeConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String convertToDatabaseColumn(java.lang.StackTraceElement arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StackTraceElement.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StackTraceElement convertToEntityAttribute(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.core.appender.db.jpa.converter.StackTraceElementAttributeConverter.convertString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StackTraceElement convertString(java.lang.String arg0) {
        // Байткод инструкций: 88
        // Строковые константы: "(", ".", "." и еще 4
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.lang.String.lastIndexOf, java.lang.String.equals, java.lang.Integer.parseInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToEntityAttribute(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.StackTraceElementAttributeConverter.convertToEntityAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToDatabaseColumn(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.StackTraceElementAttributeConverter.convertToDatabaseColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
