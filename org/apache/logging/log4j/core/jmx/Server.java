package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/Server.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Server {

    // ========== ПОЛЯ ==========
    public static final java.lang.String DOMAIN = "org.apache.logging.log4j2";
    private static final java.lang.String PROPERTY_DISABLE_JMX = "log4j2.disable.jmx";
    private static final java.lang.String PROPERTY_ASYNC_NOTIF = "log4j2.jmx.notify.async";
    private static final java.lang.String THREAD_NAME_PREFIX = "jmx.notif";
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;
    static final java.util.concurrent.Executor executor;

    // ========== МЕТОДЫ ==========

    private Server() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.concurrent.ExecutorService createExecutor() {
        // Байткод инструкций: 24
        // Строковые константы: "log4j2.jmx.notify.async", "jmx.notif"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty, org.apache.logging.log4j.core.util.Log4jThreadFactory.createDaemonThreadFactory, java.util.concurrent.Executors.newFixedThreadPool
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.IS_WEB_APP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "\n"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.StringBuilder.insert и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isJmxDisabled() {
        // Байткод инструкций: 4
        // Строковые константы: "log4j2.disable.jmx"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void reregisterMBeansAfterReconfigure() {
        // Байткод инструкций: 12
        // Строковые константы: "JMX disabled for Log4j2. Not r..."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.isJmxDisabled, org.apache.logging.log4j.status.StatusLogger.debug, java.lang.management.ManagementFactory.getPlatformMBeanServer, org.apache.logging.log4j.core.jmx.Server.reregisterMBeansAfterReconfigure
        // Доступ к полям: org.apache.logging.log4j.core.jmx.Server.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void reregisterMBeansAfterReconfigure(javax.management.MBeanServer arg0) {
        // Байткод инструкций: 112
        // Строковые константы: "JMX disabled for Log4j2. Not r...", "Could not register MBeans: no ...", "Reregistering MBeans after rec..." и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.isJmxDisabled, org.apache.logging.log4j.status.StatusLogger.debug, org.apache.logging.log4j.core.jmx.Server.getContextSelector, org.apache.logging.log4j.status.StatusLogger.trace, org.apache.logging.log4j.core.selector.ContextSelector.getLoggerContexts и другие...
        // Доступ к полям: org.apache.logging.log4j.core.jmx.Server.LOGGER, org.apache.logging.log4j.core.jmx.Server.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unregisterMBeans() {
        // Байткод инструкций: 12
        // Строковые константы: "JMX disabled for Log4j2. Not u..."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.isJmxDisabled, org.apache.logging.log4j.status.StatusLogger.debug, java.lang.management.ManagementFactory.getPlatformMBeanServer, org.apache.logging.log4j.core.jmx.Server.unregisterMBeans
        // Доступ к полям: org.apache.logging.log4j.core.jmx.Server.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unregisterMBeans(javax.management.MBeanServer arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "*", "*", "*" и еще 4
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.unregisterStatusLogger, org.apache.logging.log4j.core.jmx.Server.unregisterContextSelector, org.apache.logging.log4j.core.jmx.Server.unregisterContexts, org.apache.logging.log4j.core.jmx.Server.unregisterLoggerConfigs, org.apache.logging.log4j.core.jmx.Server.unregisterAsyncLoggerRingBufferAdmins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.logging.log4j.core.selector.ContextSelector getContextSelector() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.LogManager.getFactory, org.apache.logging.log4j.core.impl.Log4jContextFactory.getSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void unregisterLoggerContext(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "JMX disabled for Log4j2. Not u..."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.isJmxDisabled, org.apache.logging.log4j.status.StatusLogger.debug, java.lang.management.ManagementFactory.getPlatformMBeanServer, org.apache.logging.log4j.core.jmx.Server.unregisterLoggerContext
        // Доступ к полям: org.apache.logging.log4j.core.jmx.Server.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unregisterLoggerContext(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "org.apache.logging.log4j2:type...", "*"
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching, org.apache.logging.log4j.core.jmx.Server.unregisterStatusLogger, org.apache.logging.log4j.core.jmx.Server.unregisterContextSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void registerStatusLogger(java.lang.String arg0, javax.management.MBeanServer arg1, java.util.concurrent.Executor arg2) throws javax.management.InstanceAlreadyExistsException, javax.management.MBeanRegistrationException, javax.management.NotCompliantMBeanException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.<init>, org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.getObjectName, org.apache.logging.log4j.core.jmx.Server.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void registerContextSelector(java.lang.String arg0, org.apache.logging.log4j.core.selector.ContextSelector arg1, javax.management.MBeanServer arg2, java.util.concurrent.Executor arg3) throws javax.management.InstanceAlreadyExistsException, javax.management.MBeanRegistrationException, javax.management.NotCompliantMBeanException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.jmx.ContextSelectorAdmin.<init>, org.apache.logging.log4j.core.jmx.ContextSelectorAdmin.getObjectName, org.apache.logging.log4j.core.jmx.Server.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterStatusLogger(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "org.apache.logging.log4j2:type...", "*"
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterContextSelector(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "org.apache.logging.log4j2:type...", "*"
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterLoggerConfigs(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "org.apache.logging.log4j2:type...", "org.apache.logging.log4j2:type...", "*"
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterContexts(javax.management.MBeanServer arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "org.apache.logging.log4j2:type...", "org.apache.logging.log4j2:type...", "*"
        // Вызовы методов: java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterAppenders(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "org.apache.logging.log4j2:type...", "org.apache.logging.log4j2:type...", "*"
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterAsyncAppenders(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "org.apache.logging.log4j2:type...", "org.apache.logging.log4j2:type...", "*"
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterAsyncLoggerRingBufferAdmins(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "org.apache.logging.log4j2:type...", "org.apache.logging.log4j2:type..."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterAsyncLoggerConfigRingBufferAdmins(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "org.apache.logging.log4j2:type...", "org.apache.logging.log4j2:type...", "*"
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.Server.unregisterAllMatching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void unregisterAllMatching(java.lang.String arg0, javax.management.MBeanServer arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "Unregistering but no MBeans fo...", "Unregistering {} MBeans: {}", "Could not unregister MBeans fo..." и еще 2
        // Вызовы методов: javax.management.ObjectName.<init>, javax.management.MBeanServer.queryNames, java.util.Set.isEmpty, org.apache.logging.log4j.status.StatusLogger.trace, java.util.Set.size и другие...
        // Доступ к полям: org.apache.logging.log4j.core.jmx.Server.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void registerLoggerConfigs(org.apache.logging.log4j.core.LoggerContext arg0, javax.management.MBeanServer arg1, java.util.concurrent.Executor arg2) throws javax.management.InstanceAlreadyExistsException, javax.management.MBeanRegistrationException, javax.management.NotCompliantMBeanException {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getConfiguration, org.apache.logging.log4j.core.config.Configuration.getLoggers, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void registerAppenders(org.apache.logging.log4j.core.LoggerContext arg0, javax.management.MBeanServer arg1, java.util.concurrent.Executor arg2) throws javax.management.InstanceAlreadyExistsException, javax.management.MBeanRegistrationException, javax.management.NotCompliantMBeanException {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getConfiguration, org.apache.logging.log4j.core.config.Configuration.getAppenders, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void register(javax.management.MBeanServer arg0, java.lang.Object arg1, javax.management.ObjectName arg2) throws javax.management.InstanceAlreadyExistsException, javax.management.MBeanRegistrationException, javax.management.NotCompliantMBeanException {
        // Байткод инструкций: 10
        // Строковые константы: "Registering MBean {}"
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.debug, javax.management.MBeanServer.registerMBean
        // Доступ к полям: org.apache.logging.log4j.core.jmx.Server.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
