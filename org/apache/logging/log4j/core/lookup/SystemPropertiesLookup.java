package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/SystemPropertiesLookup.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SystemPropertiesLookup extends org.apache.logging.log4j.core.lookup.AbstractLookup {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final org.apache.logging.log4j.Marker LOOKUP;

    // ========== МЕТОДЫ ==========

    public SystemPropertiesLookup() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.lookup.AbstractLookup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Error while getting system pro..."
        // Вызовы методов: java.lang.System.getProperty, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.lookup.SystemPropertiesLookup.LOGGER, org.apache.logging.log4j.core.lookup.SystemPropertiesLookup.LOOKUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
