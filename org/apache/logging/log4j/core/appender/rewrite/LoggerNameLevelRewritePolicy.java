package org.apache.logging.log4j.core.appender.rewrite;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rewrite/LoggerNameLevelRewritePolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LoggerNameLevelRewritePolicy implements org.apache.logging.log4j.core.appender.rewrite.RewritePolicy {

    // ========== ПОЛЯ ==========
    private final java.lang.String loggerName;
    private final java.util.Map map;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.rewrite.LoggerNameLevelRewritePolicy createPolicy(java.lang.String arg0, org.apache.logging.log4j.core.util.KeyValuePair[] arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.HashMap.<init>, org.apache.logging.log4j.core.util.KeyValuePair.getKey, org.apache.logging.log4j.core.appender.rewrite.LoggerNameLevelRewritePolicy.getLevel, org.apache.logging.log4j.core.util.KeyValuePair.getValue, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.Level getLevel(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.toUpperCase, org.apache.logging.log4j.Level.getLevel
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private LoggerNameLevelRewritePolicy(java.lang.String arg0, java.util.Map arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.LoggerNameLevelRewritePolicy.loggerName, org.apache.logging.log4j.core.appender.rewrite.LoggerNameLevelRewritePolicy.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LogEvent rewrite(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getLoggerName, java.lang.String.startsWith, org.apache.logging.log4j.core.LogEvent.getLevel, java.util.Map.get, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.LoggerNameLevelRewritePolicy.loggerName, org.apache.logging.log4j.core.appender.rewrite.LoggerNameLevelRewritePolicy.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
