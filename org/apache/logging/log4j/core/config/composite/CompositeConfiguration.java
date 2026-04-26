package org.apache.logging.log4j.core.config.composite;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/composite/CompositeConfiguration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CompositeConfiguration extends org.apache.logging.log4j.core.config.AbstractConfiguration implements org.apache.logging.log4j.core.config.Reconfigurable {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MERGE_STRATEGY_PROPERTY = "log4j.mergeStrategy";
    private static final java.lang.String[] VERBOSE_CLASSES;
    private final java.util.List configurations;
    private org.apache.logging.log4j.core.config.composite.MergeStrategy mergeStrategy;

    // ========== МЕТОДЫ ==========

    public CompositeConfiguration(java.util.List arg0) {
        // Байткод инструкций: 178
        // Строковые константы: "log4j.mergeStrategy", "status", "dest" и еще 6
        // Вызовы методов: java.util.List.get, org.apache.logging.log4j.core.config.AbstractConfiguration.getLoggerContext, org.apache.logging.log4j.core.config.AbstractConfiguration.<init>, org.apache.logging.log4j.core.config.AbstractConfiguration.getRootNode, org.apache.logging.log4j.util.PropertiesUtil.getProperties и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationSource.NULL_SOURCE, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.rootNode, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.configurations, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.mergeStrategy, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.VERBOSE_CLASSES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setup() {
        // Байткод инструкций: 160
        // Строковые константы: ""
        // Вызовы методов: java.util.List.get, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.staffChildConfiguration, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.getWatchManager, org.apache.logging.log4j.core.config.AbstractConfiguration.getWatchManager, org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.composite.CompositeConfiguration.configurations, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.listeners, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.mergeStrategy, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.rootNode, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.Configuration reconfigure() {
        // Байткод инструкций: 68
        // Строковые константы: "Reconfiguring composite config...", "Unable to determine URI for co...", "Unable to reload configuration..."
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.ConfigurationFactory.getInstance, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.composite.CompositeConfiguration.LOGGER, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.configurations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void staffChildConfiguration(org.apache.logging.log4j.core.config.AbstractConfiguration arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.config.AbstractConfiguration.setPluginManager, org.apache.logging.log4j.core.config.AbstractConfiguration.setScriptManager, org.apache.logging.log4j.core.config.AbstractConfiguration.setup
        // Доступ к полям: org.apache.logging.log4j.core.config.composite.CompositeConfiguration.pluginManager, org.apache.logging.log4j.core.config.composite.CompositeConfiguration.scriptManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void printNodes(java.lang.String arg0, org.apache.logging.log4j.core.config.Node arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 51
        // Строковые константы: " type: ", "\n", "\n" и еще 1
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.core.config.Node.getName, org.apache.logging.log4j.core.config.Node.getType, org.apache.logging.log4j.core.config.Node.getAttributes, java.lang.Object.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
