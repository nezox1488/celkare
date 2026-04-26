package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AbstractWriterAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractWriterAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    protected final boolean immediateFlush;
    private final org.apache.logging.log4j.core.appender.WriterManager manager;
    private final java.util.concurrent.locks.ReadWriteLock readWriteLock;
    private final java.util.concurrent.locks.Lock readLock;

    // ========== МЕТОДЫ ==========

    protected AbstractWriterAppender(java.lang.String arg0, org.apache.logging.log4j.core.StringLayout arg1, org.apache.logging.log4j.core.Filter arg2, boolean arg3, boolean arg4, org.apache.logging.log4j.core.appender.WriterManager arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, java.util.concurrent.locks.ReentrantReadWriteLock.<init>, java.util.concurrent.locks.ReadWriteLock.readLock
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractWriterAppender.readWriteLock, org.apache.logging.log4j.core.appender.AbstractWriterAppender.readLock, org.apache.logging.log4j.core.appender.AbstractWriterAppender.manager, org.apache.logging.log4j.core.appender.AbstractWriterAppender.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "Unable to write ", " for appender ", ": "
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.logging.log4j.core.appender.AbstractWriterAppender.getStringLayout, org.apache.logging.log4j.core.StringLayout.toSerializable, java.lang.String.length, org.apache.logging.log4j.core.appender.WriterManager.write и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractWriterAppender.readLock, org.apache.logging.log4j.core.appender.AbstractWriterAppender.manager, org.apache.logging.log4j.core.appender.AbstractWriterAppender.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.WriterManager getManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractWriterAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.StringLayout getStringLayout() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractWriterAppender.getLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void start() {
        // Байткод инструкций: 21
        // Строковые константы: "No layout set for the appender...", "No OutputStreamManager set for..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractWriterAppender.getLayout, org.apache.logging.log4j.core.appender.AbstractWriterAppender.getName, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.AbstractAppender.start
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractWriterAppender.LOGGER, org.apache.logging.log4j.core.appender.AbstractWriterAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractWriterAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractAppender.stop, org.apache.logging.log4j.core.appender.WriterManager.stop, org.apache.logging.log4j.core.appender.AbstractWriterAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractWriterAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
