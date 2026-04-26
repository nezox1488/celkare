package org.apache.logging.log4j.core.script;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/script/ScriptManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ScriptManager implements org.apache.logging.log4j.core.util.FileWatcher, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2534169384971965196;
    private static final java.lang.String KEY_THREADING = "THREADING";
    private static final org.apache.logging.log4j.Logger logger;
    private final org.apache.logging.log4j.core.config.Configuration configuration;
    private final javax.script.ScriptEngineManager manager;
    private final java.util.concurrent.ConcurrentMap scriptRunners;
    private final java.lang.String languages;
    private final org.apache.logging.log4j.core.util.WatchManager watchManager;

    // ========== МЕТОДЫ ==========

    public ScriptManager(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.util.WatchManager arg1) {
        // Байткод инструкций: 190
        // Строковые константы: "Installed script engines", "THREADING", "Not Thread Safe" и еще 9
        // Вызовы методов: java.lang.Object.<init>, javax.script.ScriptEngineManager.<init>, java.util.concurrent.ConcurrentHashMap.<init>, javax.script.ScriptEngineManager.getEngineFactories, org.apache.logging.log4j.Logger.isDebugEnabled и другие...
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.manager, org.apache.logging.log4j.core.script.ScriptManager.scriptRunners, org.apache.logging.log4j.core.script.ScriptManager.configuration, org.apache.logging.log4j.core.script.ScriptManager.watchManager, org.apache.logging.log4j.core.script.ScriptManager.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addScript(org.apache.logging.log4j.core.script.AbstractScript arg0) {
        // Байткод инструкций: 79
        // Строковые константы: "No ScriptEngine found for lang...", ". Available languages are: ", "THREADING"
        // Вызовы методов: org.apache.logging.log4j.core.script.AbstractScript.getLanguage, javax.script.ScriptEngineManager.getEngineByName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.manager, org.apache.logging.log4j.core.script.ScriptManager.logger, org.apache.logging.log4j.core.script.ScriptManager.languages, org.apache.logging.log4j.core.script.ScriptManager.scriptRunners, org.apache.logging.log4j.core.script.ScriptManager.watchManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.script.Bindings createBindings(org.apache.logging.log4j.core.script.AbstractScript arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.script.ScriptManager.getScriptRunner, org.apache.logging.log4j.core.script.ScriptManager$ScriptRunner.createBindings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.script.AbstractScript getScript(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.core.script.ScriptManager$ScriptRunner.getScript
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.scriptRunners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void fileModified(java.io.File arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "{} is not a running script", "THREADING"
        // Вызовы методов: java.io.File.toString, java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.Logger.info, org.apache.logging.log4j.core.script.ScriptManager$ScriptRunner.getScriptEngine, org.apache.logging.log4j.core.script.ScriptManager$ScriptRunner.getScript и другие...
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.scriptRunners, org.apache.logging.log4j.core.script.ScriptManager.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object execute(java.lang.String arg0, javax.script.Bindings arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "No script named {} could be fo..."
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.Logger.warn, org.apache.logging.log4j.core.script.ScriptManager$1.<init>, java.security.AccessController.doPrivileged
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.scriptRunners, org.apache.logging.log4j.core.script.ScriptManager.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.script.ScriptManager$ScriptRunner getScriptRunner(org.apache.logging.log4j.core.script.AbstractScript arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.script.AbstractScript.getName, java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.scriptRunners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.config.Configuration access$000(org.apache.logging.log4j.core.script.ScriptManager arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javax.script.ScriptEngineManager access$400(org.apache.logging.log4j.core.script.ScriptManager arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptManager.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
