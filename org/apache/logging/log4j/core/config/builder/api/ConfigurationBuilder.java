package org.apache.logging.log4j.core.config.builder.api;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/builder/api/ConfigurationBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ConfigurationBuilder implements org.apache.logging.log4j.core.util.Builder {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.ScriptComponentBuilder arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.ScriptFileComponentBuilder arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.AppenderComponentBuilder arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.CustomLevelComponentBuilder arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.FilterComponentBuilder arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder add(org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder addProperty(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ScriptComponentBuilder newScript(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2);

    public abstract org.apache.logging.log4j.core.config.builder.api.ScriptFileComponentBuilder newScriptFile(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ScriptFileComponentBuilder newScriptFile(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.AppenderComponentBuilder newAppender(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.AppenderRefComponentBuilder newAppenderRef(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newAsyncLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newAsyncLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1, boolean arg2);

    public abstract org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newAsyncLogger(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newAsyncLogger(java.lang.String arg0, java.lang.String arg1, boolean arg2);

    public abstract org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newAsyncRootLogger(org.apache.logging.log4j.Level arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newAsyncRootLogger(org.apache.logging.log4j.Level arg0, boolean arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newAsyncRootLogger(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newAsyncRootLogger(java.lang.String arg0, boolean arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder newComponent(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder newComponent(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder newComponent(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2);

    public abstract org.apache.logging.log4j.core.config.builder.api.CustomLevelComponentBuilder newCustomLevel(java.lang.String arg0, int arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.FilterComponentBuilder newFilter(java.lang.String arg0, org.apache.logging.log4j.core.Filter$Result arg1, org.apache.logging.log4j.core.Filter$Result arg2);

    public abstract org.apache.logging.log4j.core.config.builder.api.FilterComponentBuilder newFilter(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2);

    public abstract org.apache.logging.log4j.core.config.builder.api.LayoutComponentBuilder newLayout(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1, boolean arg2);

    public abstract org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newLogger(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder newLogger(java.lang.String arg0, java.lang.String arg1, boolean arg2);

    public abstract org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newRootLogger(org.apache.logging.log4j.Level arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newRootLogger(org.apache.logging.log4j.Level arg0, boolean arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newRootLogger(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder newRootLogger(java.lang.String arg0, boolean arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setAdvertiser(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setConfigurationName(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setConfigurationSource(org.apache.logging.log4j.core.config.ConfigurationSource arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setMonitorInterval(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setPackages(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setShutdownHook(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setShutdownTimeout(long arg0, java.util.concurrent.TimeUnit arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setStatusLevel(org.apache.logging.log4j.Level arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setVerbosity(java.lang.String arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder setDestination(java.lang.String arg0);

    public abstract void setLoggerContext(org.apache.logging.log4j.core.LoggerContext arg0);

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder addRootProperty(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.config.Configuration build(boolean arg0);

    public abstract void writeXmlConfiguration(java.io.OutputStream arg0) throws java.io.IOException;

    public abstract java.lang.String toXmlConfiguration();

}
