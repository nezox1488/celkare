package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/Property.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Property {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.lang.String name;
    private final java.lang.String value;
    private final boolean valueNeedsLookup;

    // ========== МЕТОДЫ ==========

    private Property(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "${"
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.contains
        // Доступ к полям: org.apache.logging.log4j.core.config.Property.name, org.apache.logging.log4j.core.config.Property.value, org.apache.logging.log4j.core.config.Property.valueNeedsLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Property.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 5
        // Строковые константы: ""
        // Вызовы методов: java.util.Objects.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.Property.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValueNeedsLookup() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Property.valueNeedsLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.config.Property createProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "Property name cannot be null"
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.config.Property.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.Property.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.config.Property.getValue, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.Property.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
