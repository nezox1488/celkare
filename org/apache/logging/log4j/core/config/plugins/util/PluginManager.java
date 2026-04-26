package org.apache.logging.log4j.core.config.plugins.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/util/PluginManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluginManager {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.CopyOnWriteArrayList PACKAGES;
    private static final java.lang.String LOG4J_PACKAGES = "org.apache.logging.log4j.core";
    private static final org.apache.logging.log4j.Logger LOGGER;
    private java.util.Map plugins;
    private final java.lang.String category;

    // ========== МЕТОДЫ ==========

    public PluginManager(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginManager.plugins, org.apache.logging.log4j.core.config.plugins.util.PluginManager.category
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void main(java.lang.String[] arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "ERROR: this tool is superseded...", "If the annotation processor do...", "http://logging.apache.org/log4..."
        // Вызовы методов: java.io.PrintStream.println, java.lang.System.exit
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addPackage(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isBlank, java.util.concurrent.CopyOnWriteArrayList.addIfAbsent
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginManager.PACKAGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addPackages(java.util.Collection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.util.Strings.isNotBlank, java.util.concurrent.CopyOnWriteArrayList.addIfAbsent
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginManager.PACKAGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.plugins.util.PluginType getPluginType(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.toLowerCase, java.util.Map.get
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginManager.plugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getPlugins() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginManager.plugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void collectPlugins() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.PluginManager.collectPlugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void collectPlugins(java.util.List arg0) {
        // Байткод инструкций: 102
        // Строковые константы: "org.apache.logging.log4j.core", "PluginManager '{}' found {} pl..."
        // Вызовы методов: java.lang.String.toLowerCase, java.util.LinkedHashMap.<init>, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.getInstance, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.loadFromMainClassLoader, java.util.Map.isEmpty и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginManager.category, org.apache.logging.log4j.core.config.plugins.util.PluginManager.PACKAGES, org.apache.logging.log4j.core.config.plugins.util.PluginManager.LOGGER, org.apache.logging.log4j.core.config.plugins.util.PluginManager.plugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void mergeByName(java.util.Map arg0, java.util.List arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "Plugin [{}] is already mapped ..."
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.plugins.util.PluginType.getKey, java.util.Map.get
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
