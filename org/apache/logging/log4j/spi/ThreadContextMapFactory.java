package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/ThreadContextMapFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ThreadContextMapFactory {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String THREAD_CONTEXT_KEY = "log4j2.threadContextMap";
    private static final java.lang.String GC_FREE_THREAD_CONTEXT_KEY = "log4j2.garbagefree.threadContextMap";

    // ========== МЕТОДЫ ==========

    private ThreadContextMapFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.spi.ThreadContextMap createThreadContextMap() {
        // Байткод инструкций: 100
        // Строковые константы: "log4j2.threadContextMap", "Unable to locate configured Th...", "Unable to create configured Th..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.util.ProviderUtil.findClassLoader, java.lang.ClassLoader.loadClass, java.lang.Class.isAssignableFrom и другие...
        // Доступ к полям: org.apache.logging.log4j.spi.ThreadContextMapFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.spi.ThreadContextMap createDefaultThreadContextMap() {
        // Байткод инструкций: 21
        // Строковые константы: "log4j2.garbagefree.threadConte..."
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty, org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.<init>, org.apache.logging.log4j.spi.CopyOnWriteSortedArrayThreadContextMap.<init>, org.apache.logging.log4j.spi.DefaultThreadContextMap.<init>
        // Доступ к полям: org.apache.logging.log4j.util.Constants.ENABLE_THREADLOCALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
