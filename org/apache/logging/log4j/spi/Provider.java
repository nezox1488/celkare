package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/Provider.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Provider {

    // ========== ПОЛЯ ==========
    public static final java.lang.String FACTORY_PRIORITY = "FactoryPriority";
    public static final java.lang.String THREAD_CONTEXT_MAP = "ThreadContextMap";
    public static final java.lang.String LOGGER_CONTEXT_FACTORY = "LoggerContextFactory";
    private static final java.lang.Integer DEFAULT_PRIORITY;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.lang.Integer priority;
    private final java.lang.String className;
    private final java.lang.String threadContextMap;
    private final java.net.URL url;
    private final java.lang.ref.WeakReference classLoader;

    // ========== МЕТОДЫ ==========

    public Provider(java.util.Properties arg0, java.net.URL arg1, java.lang.ClassLoader arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "FactoryPriority", "LoggerContextFactory", "ThreadContextMap"
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.WeakReference.<init>, java.util.Properties.getProperty, java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.spi.Provider.url, org.apache.logging.log4j.spi.Provider.classLoader, org.apache.logging.log4j.spi.Provider.DEFAULT_PRIORITY, org.apache.logging.log4j.spi.Provider.priority, org.apache.logging.log4j.spi.Provider.className
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Integer getPriority() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.spi.Provider.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getClassName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.spi.Provider.className
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class loadLoggerContextFactory() {
        // Байткод инструкций: 46
        // Строковые константы: "Unable to create class {} spec..."
        // Вызовы методов: java.lang.ref.WeakReference.get, java.lang.ClassLoader.loadClass, java.lang.Class.isAssignableFrom, java.lang.Class.asSubclass, java.net.URL.toString
        // Доступ к полям: org.apache.logging.log4j.spi.Provider.className, org.apache.logging.log4j.spi.Provider.classLoader, org.apache.logging.log4j.spi.Provider.LOGGER, org.apache.logging.log4j.spi.Provider.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getThreadContextMap() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.spi.Provider.threadContextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class loadThreadContextMap() {
        // Байткод инструкций: 46
        // Строковые константы: "Unable to create class {} spec..."
        // Вызовы методов: java.lang.ref.WeakReference.get, java.lang.ClassLoader.loadClass, java.lang.Class.isAssignableFrom, java.lang.Class.asSubclass, java.net.URL.toString
        // Доступ к полям: org.apache.logging.log4j.spi.Provider.threadContextMap, org.apache.logging.log4j.spi.Provider.classLoader, org.apache.logging.log4j.spi.Provider.LOGGER, org.apache.logging.log4j.spi.Provider.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.URL getUrl() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.spi.Provider.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 111
        // Строковые константы: "Provider[", "priority=", ", " и еще 8
        // Вызовы методов: java.lang.Integer.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ref.WeakReference.get и другие...
        // Доступ к полям: org.apache.logging.log4j.spi.Provider.DEFAULT_PRIORITY, org.apache.logging.log4j.spi.Provider.priority, org.apache.logging.log4j.spi.Provider.threadContextMap, org.apache.logging.log4j.spi.Provider.className, org.apache.logging.log4j.spi.Provider.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
