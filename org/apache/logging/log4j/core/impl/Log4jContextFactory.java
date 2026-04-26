package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/Log4jContextFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Log4jContextFactory implements org.apache.logging.log4j.spi.LoggerContextFactory, org.apache.logging.log4j.core.util.ShutdownCallbackRegistry {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;
    private static final boolean SHUTDOWN_HOOK_ENABLED;
    private final org.apache.logging.log4j.core.selector.ContextSelector selector;
    private final org.apache.logging.log4j.core.util.ShutdownCallbackRegistry shutdownCallbackRegistry;

    // ========== МЕТОДЫ ==========

    public Log4jContextFactory() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jContextFactory.createContextSelector, org.apache.logging.log4j.core.impl.Log4jContextFactory.createShutdownCallbackRegistry, org.apache.logging.log4j.core.impl.Log4jContextFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jContextFactory(org.apache.logging.log4j.core.selector.ContextSelector arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jContextFactory.createShutdownCallbackRegistry, org.apache.logging.log4j.core.impl.Log4jContextFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jContextFactory(org.apache.logging.log4j.core.util.ShutdownCallbackRegistry arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jContextFactory.createContextSelector, org.apache.logging.log4j.core.impl.Log4jContextFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jContextFactory(org.apache.logging.log4j.core.selector.ContextSelector arg0, org.apache.logging.log4j.core.util.ShutdownCallbackRegistry arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "No ContextSelector provided", "No ShutdownCallbackRegistry pr...", "Using ShutdownCallbackRegistry..."
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, java.lang.Object.getClass, org.apache.logging.log4j.status.StatusLogger.debug, org.apache.logging.log4j.core.impl.Log4jContextFactory.initializeShutdownCallbackRegistry
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.selector, org.apache.logging.log4j.core.impl.Log4jContextFactory.shutdownCallbackRegistry, org.apache.logging.log4j.core.impl.Log4jContextFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.logging.log4j.core.selector.ContextSelector createContextSelector() {
        // Байткод инструкций: 24
        // Строковые константы: "Log4jContextSelector", "Unable to create custom Contex..."
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.newCheckedInstanceOfProperty, org.apache.logging.log4j.status.StatusLogger.error, org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.util.ShutdownCallbackRegistry createShutdownCallbackRegistry() {
        // Байткод инструкций: 24
        // Строковые константы: "log4j.shutdownCallbackRegistry", "Unable to create custom Shutdo..."
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.newCheckedInstanceOfProperty, org.apache.logging.log4j.status.StatusLogger.error, org.apache.logging.log4j.core.util.DefaultShutdownCallbackRegistry.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initializeShutdownCallbackRegistry() {
        // Байткод инструкций: 28
        // Строковые константы: "Cannot start ShutdownCallbackR...", "There was an error starting th..."
        // Вызовы методов: org.apache.logging.log4j.core.LifeCycle.start, org.apache.logging.log4j.status.StatusLogger.error
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.SHUTDOWN_HOOK_ENABLED, org.apache.logging.log4j.core.impl.Log4jContextFactory.shutdownCallbackRegistry, org.apache.logging.log4j.core.impl.Log4jContextFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.selector.ContextSelector.getContext, org.apache.logging.log4j.core.LoggerContext.getExternalContext, org.apache.logging.log4j.core.LoggerContext.setExternalContext, org.apache.logging.log4j.core.LoggerContext.getState, org.apache.logging.log4j.core.LoggerContext.start
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.selector, org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3, org.apache.logging.log4j.core.config.ConfigurationSource arg4) {
        // Байткод инструкций: 49
        // Строковые константы: "Starting LoggerContext[name={}..."
        // Вызовы методов: org.apache.logging.log4j.core.selector.ContextSelector.getContext, org.apache.logging.log4j.core.LoggerContext.getExternalContext, org.apache.logging.log4j.core.LoggerContext.setExternalContext, org.apache.logging.log4j.core.LoggerContext.getState, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.selector, org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT, org.apache.logging.log4j.core.impl.Log4jContextFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3, org.apache.logging.log4j.core.config.Configuration arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.core.selector.ContextSelector.getContext, org.apache.logging.log4j.core.LoggerContext.getExternalContext, org.apache.logging.log4j.core.LoggerContext.setExternalContext, org.apache.logging.log4j.core.LoggerContext.getState, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.selector, org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3, java.net.URI arg4, java.lang.String arg5) {
        // Байткод инструкций: 59
        // Строковые константы: "Starting LoggerContext[name={}..."
        // Вызовы методов: org.apache.logging.log4j.core.selector.ContextSelector.getContext, org.apache.logging.log4j.core.LoggerContext.getExternalContext, org.apache.logging.log4j.core.LoggerContext.setExternalContext, org.apache.logging.log4j.core.LoggerContext.setName, org.apache.logging.log4j.core.LoggerContext.getState и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.selector, org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT, org.apache.logging.log4j.core.impl.Log4jContextFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3, java.util.List arg4, java.lang.String arg5) {
        // Байткод инструкций: 98
        // Строковые константы: "Found configuration {}, which ...", "Starting LoggerContext[name={}..."
        // Вызовы методов: org.apache.logging.log4j.core.selector.ContextSelector.getContext, org.apache.logging.log4j.core.LoggerContext.getExternalContext, org.apache.logging.log4j.core.LoggerContext.setExternalContext, org.apache.logging.log4j.core.LoggerContext.setName, org.apache.logging.log4j.core.LoggerContext.getState и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.selector, org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT, org.apache.logging.log4j.core.impl.Log4jContextFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.selector.ContextSelector getSelector() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.util.ShutdownCallbackRegistry getShutdownCallbackRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.shutdownCallbackRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeContext(org.apache.logging.log4j.spi.LoggerContext arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.selector.ContextSelector.removeContext
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.util.Cancellable addShutdownCallback(java.lang.Runnable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.util.ShutdownCallbackRegistry.addShutdownCallback
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jContextFactory.SHUTDOWN_HOOK_ENABLED, org.apache.logging.log4j.core.impl.Log4jContextFactory.shutdownCallbackRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3, java.net.URI arg4, java.lang.String arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jContextFactory.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jContextFactory.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
