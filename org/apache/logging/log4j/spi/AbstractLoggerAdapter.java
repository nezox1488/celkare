package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/AbstractLoggerAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractLoggerAdapter implements org.apache.logging.log4j.spi.LoggerAdapter {

    // ========== ПОЛЯ ==========
    protected final java.util.Map registry;
    private final java.util.concurrent.locks.ReadWriteLock lock;

    // ========== МЕТОДЫ ==========

    public AbstractLoggerAdapter() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.WeakHashMap.<init>, java.util.concurrent.locks.ReentrantReadWriteLock.<init>
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLoggerAdapter.registry, org.apache.logging.log4j.spi.AbstractLoggerAdapter.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getLogger(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLoggerAdapter.getContext, org.apache.logging.log4j.spi.AbstractLoggerAdapter.getLoggersInContext, java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.spi.AbstractLoggerAdapter.newLogger, java.util.concurrent.ConcurrentMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ConcurrentMap getLoggersInContext(org.apache.logging.log4j.spi.LoggerContext arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, java.util.Map.get, java.util.concurrent.locks.Lock.unlock, java.util.concurrent.locks.ReadWriteLock.writeLock и другие...
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLoggerAdapter.lock, org.apache.logging.log4j.spi.AbstractLoggerAdapter.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.Object newLogger(java.lang.String arg0, org.apache.logging.log4j.spi.LoggerContext arg1);

    protected abstract org.apache.logging.log4j.spi.LoggerContext getContext();

    protected org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.Class arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Class.getClassLoader, org.apache.logging.log4j.util.LoaderUtil.getThreadContextClassLoader, org.apache.logging.log4j.LogManager.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, java.util.Map.clear, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLoggerAdapter.lock, org.apache.logging.log4j.spi.AbstractLoggerAdapter.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
