package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/ScriptFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ScriptFilter extends org.apache.logging.log4j.core.filter.AbstractFilter {

    // ========== ПОЛЯ ==========
    private static org.apache.logging.log4j.Logger logger;
    private final org.apache.logging.log4j.core.script.AbstractScript script;
    private final org.apache.logging.log4j.core.config.Configuration configuration;

    // ========== МЕТОДЫ ==========

    private ScriptFilter(org.apache.logging.log4j.core.script.AbstractScript arg0, org.apache.logging.log4j.core.config.Configuration arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.Filter$Result arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.<init>, org.apache.logging.log4j.core.config.Configuration.getScriptManager, org.apache.logging.log4j.core.script.ScriptManager.addScript
        // Доступ к полям: org.apache.logging.log4j.core.filter.ScriptFilter.script, org.apache.logging.log4j.core.filter.ScriptFilter.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 73
        // Строковые константы: "logger", "level", "marker" и еще 4
        // Вызовы методов: javax.script.SimpleBindings.<init>, javax.script.SimpleBindings.put, org.apache.logging.log4j.message.SimpleMessage.<init>, org.apache.logging.log4j.core.config.Configuration.getProperties, javax.script.SimpleBindings.putAll и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.ScriptFilter.configuration, org.apache.logging.log4j.core.filter.ScriptFilter.script, java.lang.Boolean.TRUE, org.apache.logging.log4j.core.filter.ScriptFilter.onMismatch, org.apache.logging.log4j.core.filter.ScriptFilter.onMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 84
        // Строковые константы: "logger", "level", "marker" и еще 4
        // Вызовы методов: javax.script.SimpleBindings.<init>, javax.script.SimpleBindings.put, org.apache.logging.log4j.message.SimpleMessage.<init>, org.apache.logging.log4j.message.ObjectMessage.<init>, org.apache.logging.log4j.core.config.Configuration.getProperties и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.ScriptFilter.configuration, org.apache.logging.log4j.core.filter.ScriptFilter.script, java.lang.Boolean.TRUE, org.apache.logging.log4j.core.filter.ScriptFilter.onMismatch, org.apache.logging.log4j.core.filter.ScriptFilter.onMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 70
        // Строковые константы: "logger", "level", "marker" и еще 4
        // Вызовы методов: javax.script.SimpleBindings.<init>, javax.script.SimpleBindings.put, org.apache.logging.log4j.core.config.Configuration.getProperties, javax.script.SimpleBindings.putAll, org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.ScriptFilter.configuration, org.apache.logging.log4j.core.filter.ScriptFilter.script, java.lang.Boolean.TRUE, org.apache.logging.log4j.core.filter.ScriptFilter.onMismatch, org.apache.logging.log4j.core.filter.ScriptFilter.onMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "logEvent", "substitutor"
        // Вызовы методов: javax.script.SimpleBindings.<init>, javax.script.SimpleBindings.put, org.apache.logging.log4j.core.config.Configuration.getProperties, javax.script.SimpleBindings.putAll, org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor
        // Доступ к полям: org.apache.logging.log4j.core.filter.ScriptFilter.configuration, org.apache.logging.log4j.core.filter.ScriptFilter.script, java.lang.Boolean.TRUE, org.apache.logging.log4j.core.filter.ScriptFilter.onMismatch, org.apache.logging.log4j.core.filter.ScriptFilter.onMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.script.AbstractScript.getName
        // Доступ к полям: org.apache.logging.log4j.core.filter.ScriptFilter.script
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.filter.ScriptFilter createFilter(org.apache.logging.log4j.core.script.AbstractScript arg0, org.apache.logging.log4j.core.Filter$Result arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.config.Configuration arg3) {
        // Байткод инструкций: 33
        // Строковые константы: "A Script, ScriptFile or Script...", "No script with name {} has bee..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.config.Configuration.getScriptManager, org.apache.logging.log4j.core.script.AbstractScript.getName, org.apache.logging.log4j.core.script.ScriptManager.getScript, org.apache.logging.log4j.core.filter.ScriptFilter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.filter.ScriptFilter.LOGGER, org.apache.logging.log4j.core.filter.ScriptFilter.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
