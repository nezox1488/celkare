package org.apache.logging.log4j.core.appender.rewrite;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rewrite/PropertiesRewritePolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class PropertiesRewritePolicy implements org.apache.logging.log4j.core.appender.rewrite.RewritePolicy {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private final java.util.Map properties;
    private final org.apache.logging.log4j.core.config.Configuration config;

    // ========== МЕТОДЫ ==========

    private PropertiesRewritePolicy(org.apache.logging.log4j.core.config.Configuration arg0, java.util.List arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "${"
        // Вызовы методов: java.lang.Object.<init>, java.util.List.size, java.util.HashMap.<init>, java.util.List.iterator, java.util.Iterator.hasNext
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.PropertiesRewritePolicy.config, org.apache.logging.log4j.core.appender.rewrite.PropertiesRewritePolicy.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LogEvent rewrite(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getContextData, org.apache.logging.log4j.util.ReadOnlyStringMap.toMap, java.util.HashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.PropertiesRewritePolicy.properties, org.apache.logging.log4j.core.appender.rewrite.PropertiesRewritePolicy.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 55
        // Строковые константы: " {", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.PropertiesRewritePolicy.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rewrite.PropertiesRewritePolicy createPolicy(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.config.Property[] arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "Properties must be specified f..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.util.Arrays.asList, org.apache.logging.log4j.core.appender.rewrite.PropertiesRewritePolicy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rewrite.PropertiesRewritePolicy.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
