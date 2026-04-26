package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/ScriptPatternSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ScriptPatternSelector implements org.apache.logging.log4j.core.layout.PatternSelector {

    // ========== ПОЛЯ ==========
    private final java.util.Map formatterMap;
    private final java.util.Map patternMap;
    private final org.apache.logging.log4j.core.pattern.PatternFormatter[] defaultFormatters;
    private final java.lang.String defaultPattern;
    private static org.apache.logging.log4j.Logger LOGGER;
    private final org.apache.logging.log4j.core.script.AbstractScript script;
    private final org.apache.logging.log4j.core.config.Configuration configuration;

    // ========== МЕТОДЫ ==========

    public ScriptPatternSelector(org.apache.logging.log4j.core.script.AbstractScript arg0, org.apache.logging.log4j.core.layout.PatternMatch[] arg1, java.lang.String arg2, boolean arg3, boolean arg4, boolean arg5, org.apache.logging.log4j.core.config.Configuration arg6) {
        // Байткод инструкций: 135
        // Строковые константы: "Cannot parse pattern '", "'", "Cannot parse pattern '" и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, org.apache.logging.log4j.core.config.Configuration.getScriptManager, org.apache.logging.log4j.core.script.ScriptManager.addScript, org.apache.logging.log4j.core.layout.PatternLayout.createPatternParser и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.ScriptPatternSelector.formatterMap, org.apache.logging.log4j.core.layout.ScriptPatternSelector.patternMap, org.apache.logging.log4j.core.layout.ScriptPatternSelector.script, org.apache.logging.log4j.core.layout.ScriptPatternSelector.configuration, org.apache.logging.log4j.core.layout.ScriptPatternSelector.defaultFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.pattern.PatternFormatter[] getFormatters(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "substitutor", "logEvent"
        // Вызовы методов: javax.script.SimpleBindings.<init>, org.apache.logging.log4j.core.config.Configuration.getProperties, javax.script.SimpleBindings.putAll, org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor, javax.script.SimpleBindings.put и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.ScriptPatternSelector.configuration, org.apache.logging.log4j.core.layout.ScriptPatternSelector.script, org.apache.logging.log4j.core.layout.ScriptPatternSelector.defaultFormatters, org.apache.logging.log4j.core.layout.ScriptPatternSelector.formatterMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.ScriptPatternSelector$Builder newBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.ScriptPatternSelector$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.ScriptPatternSelector createSelector(org.apache.logging.log4j.core.script.AbstractScript arg0, org.apache.logging.log4j.core.layout.PatternMatch[] arg1, java.lang.String arg2, boolean arg3, boolean arg4, org.apache.logging.log4j.core.config.Configuration arg5) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.core.layout.ScriptPatternSelector.newBuilder, org.apache.logging.log4j.core.layout.ScriptPatternSelector$Builder.setScript, org.apache.logging.log4j.core.layout.ScriptPatternSelector$Builder.setProperties, org.apache.logging.log4j.core.layout.ScriptPatternSelector$Builder.setDefaultPattern, org.apache.logging.log4j.core.layout.ScriptPatternSelector$Builder.setAlwaysWriteExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 65
        // Строковые константы: ", ", "key="", "", pattern="" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.ScriptPatternSelector.patternMap, org.apache.logging.log4j.core.layout.ScriptPatternSelector.defaultPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.layout.ScriptPatternSelector.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
