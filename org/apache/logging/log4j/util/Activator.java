package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/Activator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Activator implements org.osgi.framework.BundleActivator, org.osgi.framework.SynchronousBundleListener {

    // ========== ПОЛЯ ==========
    private static final java.lang.SecurityManager SECURITY_MANAGER;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private boolean lockingProviderUtil;

    // ========== МЕТОДЫ ==========

    public Activator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkPermission(java.security.Permission arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.SecurityManager.checkPermission
        // Доступ к полям: org.apache.logging.log4j.util.Activator.SECURITY_MANAGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadProvider(org.osgi.framework.Bundle arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "resource", "adapt", "Cannot access bundle [{}] cont..." и еще 1
        // Вызовы методов: org.osgi.framework.Bundle.getState, org.osgi.framework.AdminPermission.<init>, org.apache.logging.log4j.util.Activator.checkPermission, java.lang.Class.getName, org.osgi.framework.AdaptPermission.<init>
        // Доступ к полям: org.apache.logging.log4j.util.Activator.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadProvider(org.osgi.framework.wiring.BundleWiring arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "META-INF", "log4j-provider.properties"
        // Вызовы методов: org.osgi.framework.wiring.BundleWiring.findEntries, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.osgi.framework.wiring.BundleWiring.getClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start(org.osgi.framework.BundleContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.osgi.framework.BundleContext.getBundle, org.osgi.framework.Bundle.adapt, java.lang.Class.getName, org.osgi.framework.wiring.BundleWiring.getRequiredWires и другие...
        // Доступ к полям: org.apache.logging.log4j.util.ProviderUtil.STARTUP_LOCK, org.apache.logging.log4j.util.Activator.lockingProviderUtil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void unlockIfReady() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collection.isEmpty, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.util.Activator.lockingProviderUtil, org.apache.logging.log4j.util.ProviderUtil.PROVIDERS, org.apache.logging.log4j.util.ProviderUtil.STARTUP_LOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop(org.osgi.framework.BundleContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: org.osgi.framework.BundleContext.removeBundleListener, org.apache.logging.log4j.util.Activator.unlockIfReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bundleChanged(org.osgi.framework.BundleEvent arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.osgi.framework.BundleEvent.getType, org.osgi.framework.BundleEvent.getBundle, org.apache.logging.log4j.util.Activator.loadProvider, org.apache.logging.log4j.util.Activator.unlockIfReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
