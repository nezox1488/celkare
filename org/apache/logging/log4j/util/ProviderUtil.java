package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/ProviderUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ProviderUtil {

    // ========== ПОЛЯ ==========
    protected static final java.lang.String PROVIDER_RESOURCE = "META-INF/log4j-provider.properties";
    protected static final java.util.Collection PROVIDERS;
    protected static final java.util.concurrent.locks.Lock STARTUP_LOCK;
    private static final java.lang.String API_VERSION = "Log4jAPIVersion";
    private static final java.lang.String[] COMPATIBLE_API_VERSIONS;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static volatile org.apache.logging.log4j.util.ProviderUtil instance;

    // ========== МЕТОДЫ ==========

    private ProviderUtil() {
        // Байткод инструкций: 22
        // Строковые константы: "META-INF/log4j-provider.proper..."
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.util.LoaderUtil.findUrlResources, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void loadProvider(java.net.URL arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Log4jAPIVersion", "Loaded Provider {}", "Unable to open {}"
        // Вызовы методов: java.net.URL.openStream, org.apache.logging.log4j.util.PropertiesUtil.loadClose, java.util.Properties.getProperty, org.apache.logging.log4j.util.ProviderUtil.validVersion, org.apache.logging.log4j.spi.Provider.<init>
        // Доступ к полям: org.apache.logging.log4j.util.ProviderUtil.PROVIDERS, org.apache.logging.log4j.util.ProviderUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void loadProviders(java.util.Enumeration arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, org.apache.logging.log4j.util.ProviderUtil.loadProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Iterable getProviders() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.util.ProviderUtil.lazyInit
        // Доступ к полям: org.apache.logging.log4j.util.ProviderUtil.PROVIDERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasProviders() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.util.ProviderUtil.lazyInit, java.util.Collection.isEmpty
        // Доступ к полям: org.apache.logging.log4j.util.ProviderUtil.PROVIDERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static void lazyInit() {
        // Байткод инструкций: 35
        // Строковые константы: "Interrupted before Log4j Provi..."
        // Вызовы методов: java.util.concurrent.locks.Lock.lockInterruptibly, org.apache.logging.log4j.util.ProviderUtil.<init>, java.util.concurrent.locks.Lock.unlock, org.apache.logging.log4j.Logger.fatal, java.lang.Thread.currentThread
        // Доступ к полям: org.apache.logging.log4j.util.ProviderUtil.instance, org.apache.logging.log4j.util.ProviderUtil.STARTUP_LOCK, org.apache.logging.log4j.util.ProviderUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.ClassLoader findClassLoader() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.getThreadContextClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean validVersion(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: org.apache.logging.log4j.util.ProviderUtil.COMPATIBLE_API_VERSIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
