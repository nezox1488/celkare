package org.apache.logging.log4j.core.script;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/script/ScriptManager$ScriptRunner.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface ScriptManager$ScriptRunner {

    // ========== МЕТОДЫ ==========

    public abstract javax.script.Bindings createBindings();

    public abstract java.lang.Object execute(javax.script.Bindings arg0);

    public abstract org.apache.logging.log4j.core.script.AbstractScript getScript();

    public abstract javax.script.ScriptEngine getScriptEngine();

}
