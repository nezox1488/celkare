package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/LoggerContext.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LoggerContext extends org.apache.logging.log4j.core.AbstractLifeCycle implements org.apache.logging.log4j.spi.LoggerContext, java.lang.AutoCloseable, org.apache.logging.log4j.spi.Terminable, org.apache.logging.log4j.core.config.ConfigurationListener {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PROPERTY_CONFIG = "config";
    private static final org.apache.logging.log4j.core.config.Configuration NULL_CONFIGURATION;
    private final org.apache.logging.log4j.spi.LoggerRegistry loggerRegistry;
    private final java.util.concurrent.CopyOnWriteArrayList propertyChangeListeners;
    private volatile org.apache.logging.log4j.core.config.Configuration configuration;
    private java.lang.Object externalContext;
    private java.lang.String contextName;
    private volatile java.net.URI configLocation;
    private org.apache.logging.log4j.core.util.Cancellable shutdownCallback;
    private final java.util.concurrent.locks.Lock configLock;

    // ========== МЕТОДЫ ==========

    public LoggerContext(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LoggerContext(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LoggerContext(java.lang.String arg0, java.lang.Object arg1, java.net.URI arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>, org.apache.logging.log4j.spi.LoggerRegistry.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>, org.apache.logging.log4j.core.config.DefaultConfiguration.<init>, java.util.concurrent.locks.ReentrantLock.<init>
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.loggerRegistry, org.apache.logging.log4j.core.LoggerContext.propertyChangeListeners, org.apache.logging.log4j.core.LoggerContext.configuration, org.apache.logging.log4j.core.LoggerContext.configLock, org.apache.logging.log4j.core.LoggerContext.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LoggerContext(java.lang.String arg0, java.lang.Object arg1, java.lang.String arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>, org.apache.logging.log4j.spi.LoggerRegistry.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>, org.apache.logging.log4j.core.config.DefaultConfiguration.<init>, java.util.concurrent.locks.ReentrantLock.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.loggerRegistry, org.apache.logging.log4j.core.LoggerContext.propertyChangeListeners, org.apache.logging.log4j.core.LoggerContext.configuration, org.apache.logging.log4j.core.LoggerContext.configLock, org.apache.logging.log4j.core.LoggerContext.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.LoggerContext getContext() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.LogManager.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.LoggerContext getContext(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.LogManager.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.LoggerContext getContext(java.lang.ClassLoader arg0, boolean arg1, java.net.URI arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.LogManager.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void start() {
        // Байткод инструкций: 65
        // Строковые константы: "Starting LoggerContext[name={}...", "log4j.LoggerContext.stacktrace...", "Stack trace to locate invoker" и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getName, org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty, java.lang.Exception.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.LOGGER, org.apache.logging.log4j.core.LoggerContext.configLock, org.apache.logging.log4j.core.LoggerContext.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "Starting LoggerContext[name={}...", "LoggerContext[name={}, {}] sta..."
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getName, org.apache.logging.log4j.Logger.debug, java.util.concurrent.locks.Lock.tryLock, org.apache.logging.log4j.core.LoggerContext.isInitialized, org.apache.logging.log4j.core.LoggerContext.isStopped и другие...
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.LOGGER, org.apache.logging.log4j.core.LoggerContext.configLock, org.apache.logging.log4j.core.LoggerContext.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setUpShutdownHook() {
        // Байткод инструкций: 46
        // Строковые константы: "Shutdown hook enabled. Registe...", "Unable to register Log4j shutd...", "Unable to register shutdown ho..."
        // Вызовы методов: org.apache.logging.log4j.LogManager.getFactory, org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.config.Configuration.getShutdownTimeoutMillis, org.apache.logging.log4j.core.LoggerContext$1.<init>, org.apache.logging.log4j.core.util.ShutdownCallbackRegistry.addShutdownCallback
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.shutdownCallback, org.apache.logging.log4j.core.LoggerContext.LOGGER, org.apache.logging.log4j.core.util.ShutdownCallbackRegistry.SHUTDOWN_HOOK_MARKER, org.apache.logging.log4j.core.LoggerContext.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.stop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void terminate() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.stop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 105
        // Строковые константы: "Stopping LoggerContext[name={}...", "Unable to unregister MBeans", "Stopped LoggerContext[name={},..."
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getName, org.apache.logging.log4j.Logger.debug, java.util.concurrent.locks.Lock.lock, org.apache.logging.log4j.core.LoggerContext.isStopped, java.util.concurrent.locks.Lock.unlock и другие...
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.LOGGER, org.apache.logging.log4j.core.LoggerContext.configLock, org.apache.logging.log4j.core.LoggerContext.shutdownCallback, org.apache.logging.log4j.core.LoggerContext.configuration, org.apache.logging.log4j.core.LoggerContext.NULL_CONFIGURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Logger getRootLogger() {
        // Байткод инструкций: 4
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setExternalContext(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.externalContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getExternalContext() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.externalContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Logger getLogger(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getLoggers() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.getLoggers
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.loggerRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Logger getLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.getLogger, org.apache.logging.log4j.spi.AbstractLogger.checkMessageFactory, org.apache.logging.log4j.core.LoggerContext.newInstance, org.apache.logging.log4j.spi.LoggerRegistry.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.loggerRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasLogger(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.hasLogger
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.loggerRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.hasLogger
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.loggerRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasLogger(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.hasLogger
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.loggerRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.config.Configuration getConfiguration() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addFilter(org.apache.logging.log4j.core.Filter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.addFilter
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeFilter(org.apache.logging.log4j.core.Filter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.removeFilter
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.core.config.Configuration setConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 108
        // Строковые константы: "No configuration found for con...", "ContextProperties", "hostName" и еще 6
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.util.concurrent.locks.Lock.lock, org.apache.logging.log4j.core.config.Configuration.addListener, org.apache.logging.log4j.core.config.Configuration.getComponent, org.apache.logging.log4j.core.util.NetUtils.getLocalHostname и другие...
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.LOGGER, org.apache.logging.log4j.core.LoggerContext.contextName, org.apache.logging.log4j.core.LoggerContext.configuration, org.apache.logging.log4j.core.LoggerContext.configLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void firePropertyChangeEvent(java.beans.PropertyChangeEvent arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.concurrent.CopyOnWriteArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.beans.PropertyChangeListener.propertyChange
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.propertyChangeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPropertyChangeListener(java.beans.PropertyChangeListener arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "listener"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.concurrent.CopyOnWriteArrayList.add
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.propertyChangeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removePropertyChangeListener(java.beans.PropertyChangeListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.CopyOnWriteArrayList.remove
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.propertyChangeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.URI getConfigLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.configLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setConfigLocation(java.net.URI arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.reconfigure
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.configLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reconfigure(java.net.URI arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "Reconfiguration started for co...", "Reconfiguration failed: No con...", "?" и еще 1
        // Вызовы методов: java.lang.Class.isInstance, org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.config.ConfigurationFactory.getInstance, org.apache.logging.log4j.core.config.ConfigurationFactory.getConfiguration, org.apache.logging.log4j.Logger.error и другие...
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.externalContext, org.apache.logging.log4j.core.LoggerContext.LOGGER, org.apache.logging.log4j.core.LoggerContext.contextName, org.apache.logging.log4j.core.LoggerContext.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reconfigure() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.reconfigure
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.configLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateLoggers() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.updateLoggers
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateLoggers(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "config"
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.getLoggers, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.Logger.updateConfiguration
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.configuration, org.apache.logging.log4j.core.LoggerContext.loggerRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void onChange(org.apache.logging.log4j.core.config.Reconfigurable arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Reconfiguration started for co...", "Reconfiguration completed for ...", "Reconfiguration failed for {} ..."
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.config.Reconfigurable.reconfigure, org.apache.logging.log4j.core.LoggerContext.setConfiguration
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext.LOGGER, org.apache.logging.log4j.core.LoggerContext.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.core.Logger newInstance(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, org.apache.logging.log4j.message.MessageFactory arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.Logger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.spi.ExtendedLogger getLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.spi.ExtendedLogger getLogger(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
