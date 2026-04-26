package org.apache.logging.log4j.core.config.properties;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/properties/PropertiesConfigurationBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PropertiesConfigurationBuilder extends org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilderFactory implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private static final java.lang.String ADVERTISER_KEY = "advertiser";
    private static final java.lang.String STATUS_KEY = "status";
    private static final java.lang.String SHUTDOWN_HOOK = "shutdownHook";
    private static final java.lang.String SHUTDOWN_TIMEOUT = "shutdownTimeout";
    private static final java.lang.String VERBOSE = "verbose";
    private static final java.lang.String DEST = "dest";
    private static final java.lang.String PACKAGES = "packages";
    private static final java.lang.String CONFIG_NAME = "name";
    private static final java.lang.String MONITOR_INTERVAL = "monitorInterval";
    private static final java.lang.String CONFIG_TYPE = "type";
    private final org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder builder;
    private org.apache.logging.log4j.core.LoggerContext loggerContext;
    private java.util.Properties rootProperties;

    // ========== МЕТОДЫ ==========

    public PropertiesConfigurationBuilder() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilderFactory.<init>, org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.newConfigurationBuilder
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder setRootProperties(java.util.Properties arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.rootProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder setConfigurationSource(org.apache.logging.log4j.core.config.ConfigurationSource arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder.setConfigurationSource
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.properties.PropertiesConfiguration build() {
        // Байткод инструкций: 497
        // Строковые константы: ".", "status", "shutdownHook" и еще 30
        // Вызовы методов: java.util.Properties.stringPropertyNames, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.contains и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.rootProperties, org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder, org.apache.logging.log4j.Level.ERROR, java.util.concurrent.TimeUnit.MILLISECONDS, org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.ScriptComponentBuilder createScript(java.util.Properties arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "name", "language", "text"
        // Вызовы методов: java.util.Properties.remove, org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder.newScript, org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.processRemainingProperties
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.ScriptFileComponentBuilder createScriptFile(java.util.Properties arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "name", "path"
        // Вызовы методов: java.util.Properties.remove, org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder.newScriptFile, org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.processRemainingProperties
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.AppenderComponentBuilder createAppender(java.lang.String arg0, java.util.Properties arg1) {
        // Байткод инструкций: 73
        // Строковые константы: "name", "No name attribute provided for...", "type" и еще 2
        // Вызовы методов: java.util.Properties.remove, org.apache.logging.log4j.util.Strings.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.FilterComponentBuilder createFilter(java.lang.String arg0, java.util.Properties arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "type", "No type attribute provided for...", "onMatch" и еще 1
        // Вызовы методов: java.util.Properties.remove, org.apache.logging.log4j.util.Strings.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.AppenderRefComponentBuilder createAppenderRef(java.lang.String arg0, java.util.Properties arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "ref", "No ref attribute provided for ...", "level" и еще 1
        // Вызовы методов: java.util.Properties.remove, org.apache.logging.log4j.util.Strings.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder createLogger(java.lang.String arg0, java.util.Properties arg1) {
        // Байткод инструкций: 128
        // Строковые константы: "name", "includeLocation", "No name attribute provided for..." и еще 7
        // Вызовы методов: java.util.Properties.remove, org.apache.logging.log4j.util.Strings.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder createRootLogger(java.util.Properties arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "level", "type", "includeLocation" и еще 2
        // Вызовы методов: java.util.Properties.remove, java.lang.String.equalsIgnoreCase, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder.newAsyncRootLogger, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.LayoutComponentBuilder createLayout(java.lang.String arg0, java.util.Properties arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "type", "No type attribute provided for..."
        // Вызовы методов: java.util.Properties.remove, org.apache.logging.log4j.util.Strings.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.config.builder.api.ComponentBuilder createComponent(org.apache.logging.log4j.core.config.builder.api.ComponentBuilder arg0, java.lang.String arg1, java.util.Properties arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "name", "type", "No type attribute provided for..."
        // Вызовы методов: java.util.Properties.remove, org.apache.logging.log4j.util.Strings.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.config.builder.api.ComponentBuilder processRemainingProperties(org.apache.logging.log4j.core.config.builder.api.ComponentBuilder arg0, java.util.Properties arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Properties.size, java.util.Properties.stringPropertyNames, java.util.Set.iterator, java.util.Iterator.next, java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.FilterableComponentBuilder addFiltersToComponent(org.apache.logging.log4j.core.config.builder.api.FilterableComponentBuilder arg0, java.util.Properties arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "filter"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.extractSubset, org.apache.logging.log4j.util.PropertiesUtil.partitionOnCommonPrefixes, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.builder.api.LoggableComponentBuilder addLoggersToComponent(org.apache.logging.log4j.core.config.builder.api.LoggableComponentBuilder arg0, java.util.Properties arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "appenderRef"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.extractSubset, org.apache.logging.log4j.util.PropertiesUtil.partitionOnCommonPrefixes, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder setLoggerContext(org.apache.logging.log4j.core.LoggerContext arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getLoggerContext() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.config.properties.PropertiesConfigurationBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
