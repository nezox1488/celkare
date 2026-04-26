package org.apache.logging.log4j.core.config.plugins.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/util/PluginRegistry.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluginRegistry {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static volatile org.apache.logging.log4j.core.config.plugins.util.PluginRegistry INSTANCE;
    private static final java.lang.Object INSTANCE_LOCK;
    private final java.util.concurrent.atomic.AtomicReference pluginsByCategoryRef;
    private final java.util.concurrent.ConcurrentMap pluginsByCategoryByBundleId;
    private final java.util.concurrent.ConcurrentMap pluginsByCategoryByPackage;

    // ========== МЕТОДЫ ==========

    private PluginRegistry() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicReference.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryRef, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryByBundleId, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryByPackage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.config.plugins.util.PluginRegistry getInstance() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.INSTANCE, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.INSTANCE_LOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.set, java.util.concurrent.ConcurrentMap.clear
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryRef, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryByPackage, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryByBundleId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getPluginsByCategoryByBundleId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryByBundleId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map loadFromMainClassLoader() {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, org.apache.logging.log4j.core.util.Loader.getClassLoader, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.decodeCacheFiles, java.util.concurrent.atomic.AtomicReference.compareAndSet
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clearBundlePlugins(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Long.valueOf, java.util.concurrent.ConcurrentMap.remove
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryByBundleId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map loadFromBundle(long arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Long.valueOf, java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.decodeCacheFiles, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryByBundleId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map decodeCacheFiles(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 153
        // Строковые константы: "META-INF/org/apache/logging/lo...", "Plugin preloads not available ...", "Unable to preload plugins" и еще 4
        // Числовые константы: 1.0E-9
        // Вызовы методов: java.lang.System.nanoTime, org.apache.logging.log4j.core.config.plugins.processor.PluginCache.<init>, java.lang.ClassLoader.getResources, org.apache.logging.log4j.Logger.info, org.apache.logging.log4j.core.config.plugins.processor.PluginCache.loadCacheFiles и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map loadFromPackage(java.lang.String arg0) {
        // Байткод инструкций: 252
        // Строковые константы: "", "", "#0.000000" и еще 1
        // Числовые константы: 1.0E-9
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isBlank, java.util.Collections.emptyMap, java.util.concurrent.ConcurrentMap.get, java.lang.System.nanoTime, org.apache.logging.log4j.core.config.plugins.util.ResolverUtil.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.pluginsByCategoryByPackage, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
