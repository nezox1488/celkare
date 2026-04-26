package org.apache.logging.log4j.core.osgi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/osgi/Activator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Activator implements org.osgi.framework.BundleActivator, org.osgi.framework.SynchronousBundleListener {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.util.concurrent.atomic.AtomicReference contextRef;

    // ========== МЕТОДЫ ==========

    public Activator() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicReference.<init>
        // Доступ к полям: org.apache.logging.log4j.core.osgi.Activator.contextRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start(org.osgi.framework.BundleContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Строковые константы: "Log4jContextSelector", "Log4jContextSelector"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.Class.getName, java.lang.System.setProperty, java.util.concurrent.atomic.AtomicReference.compareAndSet
        // Доступ к полям: org.apache.logging.log4j.core.osgi.Activator.contextRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void scanInstalledBundlesForPlugins(org.osgi.framework.BundleContext arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.osgi.framework.BundleContext.getBundles, org.osgi.framework.Bundle.getState, org.osgi.framework.Bundle.getBundleId, org.apache.logging.log4j.core.osgi.Activator.scanBundleForPlugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void scanBundleForPlugins(org.osgi.framework.Bundle arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Scanning bundle [{}] for plugi..."
        // Вызовы методов: org.osgi.framework.Bundle.getSymbolicName, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.getInstance, org.osgi.framework.Bundle.getBundleId, org.osgi.framework.Bundle.adapt
        // Доступ к полям: org.apache.logging.log4j.core.osgi.Activator.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void stopBundlePlugins(org.osgi.framework.Bundle arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Stopping bundle [{}] plugins."
        // Вызовы методов: org.osgi.framework.Bundle.getSymbolicName, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.getInstance, org.osgi.framework.Bundle.getBundleId, org.apache.logging.log4j.core.config.plugins.util.PluginRegistry.clearBundlePlugins
        // Доступ к полям: org.apache.logging.log4j.core.osgi.Activator.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop(org.osgi.framework.BundleContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.compareAndSet, org.apache.logging.log4j.LogManager.shutdown
        // Доступ к полям: org.apache.logging.log4j.core.osgi.Activator.contextRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bundleChanged(org.osgi.framework.BundleEvent arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.osgi.framework.BundleEvent.getType, org.osgi.framework.BundleEvent.getBundle, org.apache.logging.log4j.core.osgi.Activator.scanBundleForPlugins, org.apache.logging.log4j.core.osgi.Activator.stopBundlePlugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
