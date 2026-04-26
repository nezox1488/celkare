package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/Configuration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Configuration implements org.apache.logging.log4j.core.filter.Filterable {

    // ========== ПОЛЯ ==========
    public static final java.lang.String CONTEXT_PROPERTIES = "ContextProperties";

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract org.apache.logging.log4j.core.config.LoggerConfig getLoggerConfig(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.Appender getAppender(java.lang.String arg0);

    public abstract java.util.Map getAppenders();

    public abstract void addAppender(org.apache.logging.log4j.core.Appender arg0);

    public abstract java.util.Map getLoggers();

    public abstract void addLoggerAppender(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.core.Appender arg1);

    public abstract void addLoggerFilter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.core.Filter arg1);

    public abstract void setLoggerAdditive(org.apache.logging.log4j.core.Logger arg0, boolean arg1);

    public abstract void addLogger(java.lang.String arg0, org.apache.logging.log4j.core.config.LoggerConfig arg1);

    public abstract void removeLogger(java.lang.String arg0);

    public abstract java.util.List getPluginPackages();

    public abstract java.util.Map getProperties();

    public abstract org.apache.logging.log4j.core.config.LoggerConfig getRootLogger();

    public abstract void addListener(org.apache.logging.log4j.core.config.ConfigurationListener arg0);

    public abstract void removeListener(org.apache.logging.log4j.core.config.ConfigurationListener arg0);

    public abstract org.apache.logging.log4j.core.lookup.StrSubstitutor getStrSubstitutor();

    public abstract void createConfiguration(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.LogEvent arg1);

    public abstract java.lang.Object getComponent(java.lang.String arg0);

    public abstract void addComponent(java.lang.String arg0, java.lang.Object arg1);

    public abstract void setAdvertiser(org.apache.logging.log4j.core.net.Advertiser arg0);

    public abstract org.apache.logging.log4j.core.net.Advertiser getAdvertiser();

    public abstract boolean isShutdownHookEnabled();

    public abstract long getShutdownTimeoutMillis();

    public abstract org.apache.logging.log4j.core.config.ConfigurationScheduler getScheduler();

    public abstract org.apache.logging.log4j.core.config.ConfigurationSource getConfigurationSource();

    public abstract java.util.List getCustomLevels();

    public abstract org.apache.logging.log4j.core.script.ScriptManager getScriptManager();

    public abstract org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate getAsyncLoggerConfigDelegate();

    public abstract org.apache.logging.log4j.core.util.WatchManager getWatchManager();

    public abstract org.apache.logging.log4j.core.config.ReliabilityStrategy getReliabilityStrategy(org.apache.logging.log4j.core.config.LoggerConfig arg0);

    public abstract org.apache.logging.log4j.core.util.NanoClock getNanoClock();

    public abstract void setNanoClock(org.apache.logging.log4j.core.util.NanoClock arg0);

    public abstract org.apache.logging.log4j.core.LoggerContext getLoggerContext();

}
