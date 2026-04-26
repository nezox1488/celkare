package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/ThreadNameCachingStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract enum ThreadNameCachingStrategy extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.async.ThreadNameCachingStrategy CACHED;
    public static final org.apache.logging.log4j.core.async.ThreadNameCachingStrategy UNCACHED;
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;
    private static final java.lang.ThreadLocal THREADLOCAL_NAME;
    private static final org.apache.logging.log4j.core.async.ThreadNameCachingStrategy[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.async.ThreadNameCachingStrategy[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.async.ThreadNameCachingStrategy;.clone
        // Доступ к полям: org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.async.ThreadNameCachingStrategy valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ThreadNameCachingStrategy(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.String getThreadName();

    public static org.apache.logging.log4j.core.async.ThreadNameCachingStrategy create() {
        // Байткод инструкций: 27
        // Строковые константы: "AsyncLogger.ThreadNameStrategy", "AsyncLogger.ThreadNameStrategy...", "Using AsyncLogger.ThreadNameSt..."
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.name, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.valueOf, org.apache.logging.log4j.status.StatusLogger.debug
        // Доступ к полям: org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.CACHED, org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ThreadNameCachingStrategy(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.async.ThreadNameCachingStrategy$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.ThreadLocal access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.THREADLOCAL_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
