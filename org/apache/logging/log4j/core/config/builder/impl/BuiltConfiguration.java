package org.apache.logging.log4j.core.config.builder.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/builder/impl/BuiltConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BuiltConfiguration extends org.apache.logging.log4j.core.config.AbstractConfiguration {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] VERBOSE_CLASSES;
    private final org.apache.logging.log4j.core.config.status.StatusConfiguration statusConfig;
    protected org.apache.logging.log4j.core.config.builder.api.Component rootComponent;
    private org.apache.logging.log4j.core.config.builder.api.Component loggersComponent;
    private org.apache.logging.log4j.core.config.builder.api.Component appendersComponent;
    private org.apache.logging.log4j.core.config.builder.api.Component filtersComponent;
    private org.apache.logging.log4j.core.config.builder.api.Component propertiesComponent;
    private org.apache.logging.log4j.core.config.builder.api.Component customLevelsComponent;
    private org.apache.logging.log4j.core.config.builder.api.Component scriptsComponent;
    private java.lang.String contentType;

    // ========== МЕТОДЫ ==========

    public BuiltConfiguration(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1, org.apache.logging.log4j.core.config.builder.api.Component arg2) {
        // Байткод инструкций: 123
        // Строковые константы: "text", "Scripts", "Loggers" и еще 4
        // Вызовы методов: org.apache.logging.log4j.core.config.AbstractConfiguration.<init>, org.apache.logging.log4j.core.config.status.StatusConfiguration.<init>, org.apache.logging.log4j.core.config.status.StatusConfiguration.withVerboseClasses, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.getDefaultStatus, org.apache.logging.log4j.core.config.status.StatusConfiguration.withStatus и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.contentType, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.VERBOSE_CLASSES, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.statusConfig, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.scriptsComponent, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.loggersComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setup() {
        // Байткод инструкций: 107
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getChildren, org.apache.logging.log4j.core.config.builder.api.Component.getComponents, java.util.List.size, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.convertToNode, java.util.List.add и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.rootNode, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.propertiesComponent, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.scriptsComponent, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.customLevelsComponent, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.loggersComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.contentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContentType(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.contentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void createAdvertiser(java.lang.String arg0, org.apache.logging.log4j.core.config.ConfigurationSource arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Unable to read configuration s..."
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationSource.getInputStream, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.toByteArray, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.config.ConfigurationSource.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.LOGGER, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.contentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.status.StatusConfiguration getStatusConfiguration() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.statusConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPluginPackages(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.split, java.util.Arrays.asList, java.util.List.addAll
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.pluginPackages, org.apache.logging.log4j.core.util.Patterns.COMMA_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setShutdownHook(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "disable"
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.isShutdownHookEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setShutdownTimeoutMillis(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.shutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMonitorInterval(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.getConfigurationSource, org.apache.logging.log4j.core.config.ConfigurationSource.getFile, org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.getWatchManager, org.apache.logging.log4j.core.util.WatchManager.setIntervalSeconds, org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.plugins.util.PluginManager getPluginManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.pluginManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.config.Node convertToNode(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.config.builder.api.Component arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.Component.getPluginType, org.apache.logging.log4j.core.config.plugins.util.PluginManager.getPluginType, org.apache.logging.log4j.core.config.Node.<init>, org.apache.logging.log4j.core.config.Node.getAttributes, org.apache.logging.log4j.core.config.builder.api.Component.getAttributes
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration.pluginManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
