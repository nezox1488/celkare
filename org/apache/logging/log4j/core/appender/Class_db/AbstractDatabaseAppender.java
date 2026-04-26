package org.apache.logging.log4j.core.appender.db;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/AbstractDatabaseAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDatabaseAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.locks.ReadWriteLock lock;
    private final java.util.concurrent.locks.Lock readLock;
    private final java.util.concurrent.locks.Lock writeLock;
    private org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager manager;

    // ========== МЕТОДЫ ==========

    protected AbstractDatabaseAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, boolean arg2, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, java.util.concurrent.locks.ReentrantReadWriteLock.<init>, java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.ReadWriteLock.writeLock
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.lock, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.readLock, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.writeLock, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.logging.log4j.core.Layout getLayout() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager getManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void start() {
        // Байткод инструкций: 19
        // Строковые константы: "No AbstractDatabaseManager set..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.getManager, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.getName, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.AbstractAppender.start, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.startup
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractAppender.stop, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.getManager, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.stop, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.setStopped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "Unable to write to database [{...", "Unable to write to database [{...", "Unable to write to database in..."
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.getManager, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.write, java.util.concurrent.locks.Lock.unlock, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.readLock, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void replaceManager(org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.getManager, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.isRunning, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.startup, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.close
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.writeLock, org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
