package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AppenderSet.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AppenderSet {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;
    private final org.apache.logging.log4j.core.config.Configuration configuration;
    private final java.util.Map nodeMap;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.AppenderSet$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AppenderSet$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private AppenderSet(org.apache.logging.log4j.core.config.Configuration arg0, java.util.Map arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.AppenderSet.configuration, org.apache.logging.log4j.core.appender.AppenderSet.nodeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Appender createAppender(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "No node named {} in {}", "name", "appender" и еще 2
        // Вызовы методов: java.util.Map.get, org.apache.logging.log4j.status.StatusLogger.error, org.apache.logging.log4j.core.config.Node.getAttributes, java.util.Map.put, org.apache.logging.log4j.core.config.Node.getType и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.AppenderSet.nodeMap, org.apache.logging.log4j.core.appender.AppenderSet.LOGGER, org.apache.logging.log4j.core.appender.AppenderSet.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.status.StatusLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.AppenderSet.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    AppenderSet(org.apache.logging.log4j.core.config.Configuration arg0, java.util.Map arg1, org.apache.logging.log4j.core.appender.AppenderSet$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.AppenderSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
