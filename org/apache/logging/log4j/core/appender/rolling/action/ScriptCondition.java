package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/ScriptCondition.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ScriptCondition {

    // ========== ПОЛЯ ==========
    private static org.apache.logging.log4j.Logger LOGGER;
    private final org.apache.logging.log4j.core.script.AbstractScript script;
    private final org.apache.logging.log4j.core.config.Configuration configuration;

    // ========== МЕТОДЫ ==========

    public ScriptCondition(org.apache.logging.log4j.core.script.AbstractScript arg0, org.apache.logging.log4j.core.config.Configuration arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "script", "configuration"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.config.Configuration.getScriptManager, org.apache.logging.log4j.core.script.ScriptManager.addScript
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition.script, org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List selectFilesToDelete(java.nio.file.Path arg0, java.util.List arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "basePath", "pathList", "configuration" и еще 2
        // Вызовы методов: javax.script.SimpleBindings.<init>, javax.script.SimpleBindings.put, org.apache.logging.log4j.core.config.Configuration.getProperties, javax.script.SimpleBindings.putAll, org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition.configuration, org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition.LOGGER, org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition.script
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition createCondition(org.apache.logging.log4j.core.script.AbstractScript arg0, org.apache.logging.log4j.core.config.Configuration arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "A Script, ScriptFile or Script...", "ScriptCondition: No script wit..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.config.Configuration.getScriptManager, org.apache.logging.log4j.core.script.AbstractScript.getName, org.apache.logging.log4j.core.script.ScriptManager.getScript, org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.ScriptCondition.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
