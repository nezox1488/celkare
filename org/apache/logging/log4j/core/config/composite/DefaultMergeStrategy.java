package org.apache.logging.log4j.core.config.composite;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/composite/DefaultMergeStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultMergeStrategy implements org.apache.logging.log4j.core.config.composite.MergeStrategy {

    // ========== ПОЛЯ ==========
    private static final java.lang.String APPENDERS = "appenders";
    private static final java.lang.String PROPERTIES = "properties";
    private static final java.lang.String LOGGERS = "loggers";
    private static final java.lang.String SCRIPTS = "scripts";
    private static final java.lang.String FILTERS = "filters";
    private static final java.lang.String STATUS = "status";
    private static final java.lang.String NAME = "name";
    private static final java.lang.String REF = "ref";

    // ========== МЕТОДЫ ==========

    public DefaultMergeStrategy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mergeRootProperties(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.config.AbstractConfiguration arg1) {
        // Байткод инструкций: 135
        // Строковые константы: "status", "monitorInterval"
        // Вызовы методов: org.apache.logging.log4j.core.config.AbstractConfiguration.getRootNode, org.apache.logging.log4j.core.config.Node.getAttributes, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mergConfigurations(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.config.Node arg1, org.apache.logging.log4j.core.config.plugins.util.PluginManager arg2) {
        // Байткод инструкций: 425
        // Строковые константы: "properties", "scripts", "appenders" и еще 6
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getChildren, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.composite.DefaultMergeStrategy.isFilterNode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.core.config.Node getLoggerNode(org.apache.logging.log4j.core.config.Node arg0, java.lang.String arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "name"
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getChildren, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.Node.getAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateFilterNode(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.config.Node arg1, org.apache.logging.log4j.core.config.Node arg2, org.apache.logging.log4j.core.config.plugins.util.PluginManager arg3) {
        // Байткод инструкций: 82
        // Строковые константы: "filters", "filters"
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getType, org.apache.logging.log4j.core.config.plugins.util.PluginType.getPluginClass, java.lang.Class.isAssignableFrom, org.apache.logging.log4j.core.config.Node.getName, org.apache.logging.log4j.core.config.Node.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isFilterNode(org.apache.logging.log4j.core.config.Node arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getType, org.apache.logging.log4j.core.config.plugins.util.PluginType.getPluginClass, java.lang.Class.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSameName(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.config.Node arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "name", "name"
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getAttributes, java.util.Map.get, java.lang.String.toLowerCase, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSameReference(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.config.Node arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "ref", "ref"
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getAttributes, java.util.Map.get, java.lang.String.toLowerCase, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
