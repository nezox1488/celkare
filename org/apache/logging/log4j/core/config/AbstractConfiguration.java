package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/AbstractConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractConfiguration extends org.apache.logging.log4j.core.filter.AbstractFilterable implements org.apache.logging.log4j.core.config.Configuration {

    // ========== ПОЛЯ ==========
    private static final int BUF_SIZE = 16384;
    protected org.apache.logging.log4j.core.config.Node rootNode;
    protected final java.util.List listeners;
    protected final java.util.List pluginPackages;
    protected org.apache.logging.log4j.core.config.plugins.util.PluginManager pluginManager;
    protected boolean isShutdownHookEnabled;
    protected long shutdownTimeoutMillis;
    protected org.apache.logging.log4j.core.script.ScriptManager scriptManager;
    private org.apache.logging.log4j.core.net.Advertiser advertiser;
    private org.apache.logging.log4j.core.config.Node advertiserNode;
    private java.lang.Object advertisement;
    private java.lang.String name;
    private java.util.concurrent.ConcurrentMap appenders;
    private java.util.concurrent.ConcurrentMap loggerConfigs;
    private java.util.List customLevels;
    private final java.util.concurrent.ConcurrentMap properties;
    private final org.apache.logging.log4j.core.lookup.StrLookup tempLookup;
    private final org.apache.logging.log4j.core.lookup.StrSubstitutor subst;
    private org.apache.logging.log4j.core.config.LoggerConfig root;
    private final java.util.concurrent.ConcurrentMap componentMap;
    private final org.apache.logging.log4j.core.config.ConfigurationSource configurationSource;
    private final org.apache.logging.log4j.core.config.ConfigurationScheduler configurationScheduler;
    private final org.apache.logging.log4j.core.util.WatchManager watchManager;
    private org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor asyncLoggerConfigDisruptor;
    private org.apache.logging.log4j.core.util.NanoClock nanoClock;
    private final java.lang.ref.WeakReference loggerContext;

    // ========== МЕТОДЫ ==========

    protected AbstractConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1) {
        // Байткод инструкций: 119
        // Строковые константы: "configurationSource is null", "ContextProperties", "Core"
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.DefaultAdvertiser.<init>, java.util.concurrent.ConcurrentHashMap.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.listeners, org.apache.logging.log4j.core.config.AbstractConfiguration.pluginPackages, org.apache.logging.log4j.core.config.AbstractConfiguration.isShutdownHookEnabled, org.apache.logging.log4j.core.config.AbstractConfiguration.shutdownTimeoutMillis, org.apache.logging.log4j.core.config.AbstractConfiguration.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.ConfigurationSource getConfigurationSource() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.configurationSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getPluginPackages() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.pluginPackages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getProperties() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.script.ScriptManager getScriptManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.scriptManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setScriptManager(org.apache.logging.log4j.core.script.ScriptManager arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.scriptManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.plugins.util.PluginManager getPluginManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.pluginManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPluginManager(org.apache.logging.log4j.core.config.plugins.util.PluginManager arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.pluginManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.util.WatchManager getWatchManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.watchManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.ConfigurationScheduler getScheduler() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.configurationScheduler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.Node getRootNode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.rootNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate getAsyncLoggerConfigDelegate() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.asyncLoggerConfigDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initialize() {
        // Байткод инструкций: 87
        // Строковые константы: "Initializing configuration {}", "Level", "Unable to initialize {} due to..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.lookup.StrSubstitutor.setConfiguration, org.apache.logging.log4j.core.script.ScriptManager.<init>, org.apache.logging.log4j.core.config.plugins.util.PluginManager.collectPlugins, org.apache.logging.log4j.core.config.plugins.util.PluginManager.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.LOGGER, org.apache.logging.log4j.core.config.AbstractConfiguration.subst, org.apache.logging.log4j.core.config.AbstractConfiguration.watchManager, org.apache.logging.log4j.core.config.AbstractConfiguration.scriptManager, org.apache.logging.log4j.core.config.AbstractConfiguration.pluginManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 87
        // Строковые константы: "Starting configuration {}", "Started configuration {} OK."
        // Вызовы методов: org.apache.logging.log4j.core.config.AbstractConfiguration.getState, org.apache.logging.log4j.core.LifeCycle$State.equals, org.apache.logging.log4j.core.config.AbstractConfiguration.initialize, org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.config.AbstractConfiguration.setStarting и другие...
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.INITIALIZING, org.apache.logging.log4j.core.config.AbstractConfiguration.LOGGER, org.apache.logging.log4j.core.config.AbstractConfiguration.watchManager, org.apache.logging.log4j.core.config.AbstractConfiguration.asyncLoggerConfigDisruptor, org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean hasAsyncLoggers() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.root, org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 305
        // Строковые константы: "Stopping {}...", "{} notified {} ReliabilityStra...", "{} stopping {} LoggerConfigs." и еще 8
        // Вызовы методов: org.apache.logging.log4j.core.config.AbstractConfiguration.setStopping, org.apache.logging.log4j.core.filter.AbstractFilterable.stop, org.apache.logging.log4j.Logger.trace, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.LOGGER, org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs, org.apache.logging.log4j.core.config.AbstractConfiguration.root, org.apache.logging.log4j.core.config.AbstractConfiguration.asyncLoggerConfigDisruptor, org.apache.logging.log4j.core.config.AbstractConfiguration.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.List getAsyncAppenders(org.apache.logging.log4j.core.Appender[] arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isShutdownHookEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.isShutdownHookEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getShutdownTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.shutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setup() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.Level getDefaultStatus() {
        // Байткод инструкций: 15
        // Строковые константы: "Log4jDefaultStatusLevel"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.Level.name, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.Level.toLevel
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void createAdvertiser(java.lang.String arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1, byte[] arg2, java.lang.String arg3) {
        // Байткод инструкций: 45
        // Строковые константы: "content", "contentType", "name" и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.<init>, org.apache.logging.log4j.core.config.Node.getAttributes, java.lang.String.<init>, java.util.Map.put, org.apache.logging.log4j.core.config.ConfigurationSource.getLocation
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.advertiserNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setupAdvertisement() {
        // Байткод инструкций: 52
        // Строковые константы: "InstantiationException attempt...", "IllegalAccessException attempt..."
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getName, org.apache.logging.log4j.core.config.plugins.util.PluginManager.getPluginType, org.apache.logging.log4j.core.config.plugins.util.PluginType.getPluginClass, java.lang.Class.asSubclass, java.lang.Class.newInstance и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.advertiserNode, org.apache.logging.log4j.core.config.AbstractConfiguration.pluginManager, org.apache.logging.log4j.core.config.AbstractConfiguration.advertiser, org.apache.logging.log4j.core.config.AbstractConfiguration.advertisement, org.apache.logging.log4j.core.config.AbstractConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getComponent(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.componentMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addComponent(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.componentMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void preConfigure(org.apache.logging.log4j.core.config.Node arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "Unable to locate plugin type f...", "Error capturing node data for ..."
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getChildren, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.Node.getType и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.LOGGER, org.apache.logging.log4j.core.config.AbstractConfiguration.configurationScheduler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doConfigure() {
        // Байткод инструкций: 356
        // Строковые константы: "Properties", "ContextProperties", "Properties" и еще 15
        // Вызовы методов: org.apache.logging.log4j.core.config.AbstractConfiguration.preConfigure, org.apache.logging.log4j.core.config.ConfigurationScheduler.start, org.apache.logging.log4j.core.config.Node.hasChildren, org.apache.logging.log4j.core.config.Node.getChildren, java.util.List.get и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.rootNode, org.apache.logging.log4j.core.config.AbstractConfiguration.configurationScheduler, org.apache.logging.log4j.core.config.AbstractConfiguration.subst, org.apache.logging.log4j.core.config.AbstractConfiguration.pluginPackages, org.apache.logging.log4j.core.config.AbstractConfiguration.tempLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setToDefault() {
        // Байткод инструкций: 56
        // Строковые константы: "Default@", "%d{HH:mm:ss.SSS} [%thread] %-5...", "org.apache.logging.log4j.level"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.hashCode, java.lang.Integer.toHexString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addListener(org.apache.logging.log4j.core.config.ConfigurationListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(org.apache.logging.log4j.core.config.ConfigurationListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Appender getAppender(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getAppenders() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addAppender(org.apache.logging.log4j.core.Appender arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.Appender.getName, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor getStrSubstitutor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.subst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAdvertiser(org.apache.logging.log4j.core.net.Advertiser arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.net.Advertiser getAdvertiser() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.ReliabilityStrategy getReliabilityStrategy(org.apache.logging.log4j.core.config.LoggerConfig arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.config.ReliabilityStrategyFactory.getReliabilityStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void addLoggerAppender(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.core.Appender arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: org.apache.logging.log4j.core.Logger.getName, org.apache.logging.log4j.core.Appender.getName, java.util.concurrent.ConcurrentMap.putIfAbsent, org.apache.logging.log4j.core.config.AbstractConfiguration.getLoggerConfig, org.apache.logging.log4j.core.config.LoggerConfig.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.appenders, org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void addLoggerFilter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.core.Filter arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.core.Logger.getName, org.apache.logging.log4j.core.config.AbstractConfiguration.getLoggerConfig, org.apache.logging.log4j.core.config.LoggerConfig.getName, java.lang.String.equals, org.apache.logging.log4j.core.config.LoggerConfig.addFilter
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setLoggerAdditive(org.apache.logging.log4j.core.Logger arg0, boolean arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.logging.log4j.core.Logger.getName, org.apache.logging.log4j.core.config.AbstractConfiguration.getLoggerConfig, org.apache.logging.log4j.core.config.LoggerConfig.getName, java.lang.String.equals, org.apache.logging.log4j.core.config.LoggerConfig.setAdditive
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void removeAppender(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.LoggerConfig.removeAppender
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs, org.apache.logging.log4j.core.config.AbstractConfiguration.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getCustomLevels() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.customLevels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.LoggerConfig getLoggerConfig(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.core.util.NameUtil.getSubName
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs, org.apache.logging.log4j.core.config.AbstractConfiguration.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getLoggerContext() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.ref.WeakReference.get
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.LoggerConfig getRootLogger() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getLoggers() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableMap
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.LoggerConfig getLogger(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void addLogger(java.lang.String arg0, org.apache.logging.log4j.core.config.LoggerConfig arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.ConcurrentMap.putIfAbsent, org.apache.logging.log4j.core.config.AbstractConfiguration.setParents
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void removeLogger(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.ConcurrentMap.remove, org.apache.logging.log4j.core.config.AbstractConfiguration.setParents
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void createConfiguration(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "Unable to locate plugin for {}"
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getType, org.apache.logging.log4j.core.config.plugins.util.PluginType.isDeferChildren, org.apache.logging.log4j.core.config.AbstractConfiguration.createPluginObject, org.apache.logging.log4j.core.config.Node.setObject, org.apache.logging.log4j.core.config.Node.getChildren и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object createPluginObject(org.apache.logging.log4j.core.config.plugins.util.PluginType arg0, org.apache.logging.log4j.core.config.Node arg1, org.apache.logging.log4j.core.LogEvent arg2) {
        // Байткод инструкций: 53
        // Строковые константы: "Unable to create Map for {} of...", "Unable to create List for {} o..."
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.PluginType.getPluginClass, java.lang.Class.isAssignableFrom, org.apache.logging.log4j.core.config.AbstractConfiguration.createPluginMap, org.apache.logging.log4j.core.config.plugins.util.PluginType.getElementName, org.apache.logging.log4j.Logger.warn и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map createPluginMap(org.apache.logging.log4j.core.config.Node arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.LinkedHashMap.<init>, org.apache.logging.log4j.core.config.Node.getChildren, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection createPluginCollection(org.apache.logging.log4j.core.config.Node arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getChildren, java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setParents() {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.loggerConfigs, org.apache.logging.log4j.core.config.AbstractConfiguration.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static byte[] toByteArray(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.io.InputStream.read, java.io.ByteArrayOutputStream.write, java.io.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.util.NanoClock getNanoClock() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNanoClock(org.apache.logging.log4j.core.util.NanoClock arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "nanoClock"
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.config.AbstractConfiguration.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
