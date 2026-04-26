package org.apache.logging.log4j.core.appender.routing;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/routing/Routes.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Routes {

    // ========== ПОЛЯ ==========
    private static final java.lang.String LOG_EVENT_KEY = "logEvent";
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final org.apache.logging.log4j.core.config.Configuration configuration;
    private final java.lang.String pattern;
    private final org.apache.logging.log4j.core.script.AbstractScript patternScript;
    private final org.apache.logging.log4j.core.appender.routing.Route[] routes;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.routing.Routes createRoutes(java.lang.String arg0, org.apache.logging.log4j.core.appender.routing.Route[] arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "No routes configured"
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.routing.Routes.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.Routes.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.routing.Routes$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.Routes$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Routes(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.script.AbstractScript arg1, java.lang.String arg2, org.apache.logging.log4j.core.appender.routing.Route[] arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.Routes.configuration, org.apache.logging.log4j.core.appender.routing.Routes.patternScript, org.apache.logging.log4j.core.appender.routing.Routes.pattern, org.apache.logging.log4j.core.appender.routing.Routes.routes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPattern(org.apache.logging.log4j.core.LogEvent arg0, java.util.concurrent.ConcurrentMap arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "staticVariables", "logEvent", "logEvent"
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getScriptManager, org.apache.logging.log4j.core.script.ScriptManager.createBindings, javax.script.Bindings.put, org.apache.logging.log4j.core.script.AbstractScript.getName, org.apache.logging.log4j.core.script.ScriptManager.execute
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.Routes.patternScript, org.apache.logging.log4j.core.appender.routing.Routes.configuration, org.apache.logging.log4j.core.appender.routing.Routes.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.script.AbstractScript getPatternScript() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.Routes.patternScript
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.routing.Route getRoute(java.lang.String arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.Route.getKey, java.util.Objects.equals
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.Routes.routes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.routing.Route[] getRoutes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.Routes.routes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 47
        // Строковые константы: "{"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.routing.Route.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.Routes.routes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.Routes.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Routes(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.script.AbstractScript arg1, java.lang.String arg2, org.apache.logging.log4j.core.appender.routing.Route[] arg3, org.apache.logging.log4j.core.appender.routing.Routes$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.Routes.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
