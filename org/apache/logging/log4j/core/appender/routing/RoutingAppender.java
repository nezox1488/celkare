package org.apache.logging.log4j.core.appender.routing;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/routing/RoutingAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RoutingAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    public static final java.lang.String STATIC_VARIABLES_KEY = "staticVariables";
    private static final java.lang.String DEFAULT_KEY = "ROUTING_APPENDER_DEFAULT";
    private final org.apache.logging.log4j.core.appender.routing.Routes routes;
    private org.apache.logging.log4j.core.appender.routing.Route defaultRoute;
    private final org.apache.logging.log4j.core.config.Configuration configuration;
    private final java.util.concurrent.ConcurrentMap appenders;
    private final org.apache.logging.log4j.core.appender.rewrite.RewritePolicy rewritePolicy;
    private final org.apache.logging.log4j.core.appender.routing.PurgePolicy purgePolicy;
    private final org.apache.logging.log4j.core.script.AbstractScript defaultRouteScript;
    private final java.util.concurrent.ConcurrentMap scriptStaticVariables;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.routing.RoutingAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.RoutingAppender$Builder.<init>, org.apache.logging.log4j.core.appender.routing.RoutingAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RoutingAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, boolean arg2, org.apache.logging.log4j.core.appender.routing.Routes arg3, org.apache.logging.log4j.core.appender.rewrite.RewritePolicy arg4, org.apache.logging.log4j.core.config.Configuration arg5, org.apache.logging.log4j.core.appender.routing.PurgePolicy arg6, org.apache.logging.log4j.core.script.AbstractScript arg7) {
        // Байткод инструкций: 87
        // Строковые константы: "Multiple default routes. Route...", " will be ignored"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, java.util.concurrent.ConcurrentHashMap.<init>, org.apache.logging.log4j.core.appender.routing.PurgePolicy.initialize, org.apache.logging.log4j.core.appender.routing.Routes.getRoutes, org.apache.logging.log4j.core.appender.routing.Route.getKey и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.appenders, org.apache.logging.log4j.core.appender.routing.RoutingAppender.scriptStaticVariables, org.apache.logging.log4j.core.appender.routing.RoutingAppender.routes, org.apache.logging.log4j.core.appender.routing.RoutingAppender.configuration, org.apache.logging.log4j.core.appender.routing.RoutingAppender.rewritePolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 122
        // Строковые константы: "No Configuration defined for R...", "staticVariables", "ROUTING_APPENDER_DEFAULT" и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.RoutingAppender.error, org.apache.logging.log4j.core.config.Configuration.getScriptManager, org.apache.logging.log4j.core.script.ScriptManager.addScript, org.apache.logging.log4j.core.script.ScriptManager.createBindings, javax.script.Bindings.put и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.defaultRouteScript, org.apache.logging.log4j.core.appender.routing.RoutingAppender.configuration, org.apache.logging.log4j.core.appender.routing.RoutingAppender.scriptStaticVariables, org.apache.logging.log4j.core.appender.routing.RoutingAppender.routes, org.apache.logging.log4j.core.appender.routing.RoutingAppender.defaultRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.RoutingAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractAppender.stop, org.apache.logging.log4j.core.config.Configuration.getAppenders, java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.configuration, org.apache.logging.log4j.core.appender.routing.RoutingAppender.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.logging.log4j.core.appender.rewrite.RewritePolicy.rewrite, org.apache.logging.log4j.core.appender.routing.Routes.getPattern, org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor, org.apache.logging.log4j.core.lookup.StrSubstitutor.replace, org.apache.logging.log4j.core.appender.routing.Route.getKey и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.rewritePolicy, org.apache.logging.log4j.core.appender.routing.RoutingAppender.routes, org.apache.logging.log4j.core.appender.routing.RoutingAppender.scriptStaticVariables, org.apache.logging.log4j.core.appender.routing.RoutingAppender.configuration, org.apache.logging.log4j.core.appender.routing.RoutingAppender.defaultRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized org.apache.logging.log4j.core.config.AppenderControl getControl(java.lang.String arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 89
        // Строковые константы: "ROUTING_APPENDER_DEFAULT"
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.core.appender.routing.Routes.getRoutes, org.apache.logging.log4j.core.appender.routing.Route.getAppenderRef, org.apache.logging.log4j.core.appender.routing.Route.getKey, java.lang.String.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.appenders, org.apache.logging.log4j.core.appender.routing.RoutingAppender.routes, org.apache.logging.log4j.core.appender.routing.RoutingAppender.defaultRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.Appender createAppender(org.apache.logging.log4j.core.appender.routing.Route arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 73
        // Строковые константы: "appender", "Unable to create Appender of t...", "No Appender was configured for..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.Route.getNode, org.apache.logging.log4j.core.config.Node.getChildren, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getAppenders() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableMap
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void deleteAppender(java.lang.String arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "Deleting route with ", " key ", "Stopping route with " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.debug, java.util.concurrent.ConcurrentMap.remove и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.LOGGER, org.apache.logging.log4j.core.appender.routing.RoutingAppender.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.routing.RoutingAppender createAppender(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.core.appender.routing.Routes arg2, org.apache.logging.log4j.core.config.Configuration arg3, org.apache.logging.log4j.core.appender.rewrite.RewritePolicy arg4, org.apache.logging.log4j.core.appender.routing.PurgePolicy arg5, org.apache.logging.log4j.core.Filter arg6) {
        // Байткод инструкций: 32
        // Строковые константы: "No name provided for RoutingAp...", "No routes defined for RoutingA..."
        // Вызовы методов: org.apache.logging.log4j.core.util.Booleans.parseBoolean, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.routing.RoutingAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.routing.Route getDefaultRoute() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.defaultRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.script.AbstractScript getDefaultRouteScript() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.defaultRouteScript
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.routing.PurgePolicy getPurgePolicy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.purgePolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rewrite.RewritePolicy getRewritePolicy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.rewritePolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.routing.Routes getRoutes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.routes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.Configuration getConfiguration() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ConcurrentMap getScriptStaticVariables() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.scriptStaticVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.RoutingAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    RoutingAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, boolean arg2, org.apache.logging.log4j.core.appender.routing.Routes arg3, org.apache.logging.log4j.core.appender.rewrite.RewritePolicy arg4, org.apache.logging.log4j.core.config.Configuration arg5, org.apache.logging.log4j.core.appender.routing.PurgePolicy arg6, org.apache.logging.log4j.core.script.AbstractScript arg7, org.apache.logging.log4j.core.appender.routing.RoutingAppender$1 arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.RoutingAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
