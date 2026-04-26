package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/ClockFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ClockFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PROPERTY_NAME = "log4j.Clock";
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;

    // ========== МЕТОДЫ ==========

    private ClockFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.util.Clock getClock() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.logging.log4j.core.util.ClockFactory.createClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.util.Clock createClock() {
        // Байткод инструкций: 78
        // Строковые константы: "log4j.Clock", "SystemClock", "Using default SystemClock for ..." и еще 7
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.String.equals, org.apache.logging.log4j.status.StatusLogger.trace, org.apache.logging.log4j.core.util.SystemClock.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.ClockFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
