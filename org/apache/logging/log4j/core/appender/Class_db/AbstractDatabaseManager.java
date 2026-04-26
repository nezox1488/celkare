package org.apache.logging.log4j.core.appender.db;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/AbstractDatabaseManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDatabaseManager extends org.apache.logging.log4j.core.appender.AbstractManager implements java.io.Flushable {

    // ========== ПОЛЯ ==========
    private final java.util.ArrayList buffer;
    private final int bufferSize;
    private boolean running;

    // ========== МЕТОДЫ ==========

    protected AbstractDatabaseManager(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.running, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.bufferSize, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void startupInternal() throws java.lang.Exception;

    public final synchronized void startup() {
        // Байткод инструкций: 19
        // Строковые константы: "Could not perform database sta..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.isRunning, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.startupInternal, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.running
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean shutdownInternal() throws java.lang.Exception;

    public final synchronized boolean shutdown() {
        // Байткод инструкций: 42
        // Строковые константы: "Caught exception while perform..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.flush, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.isRunning, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.shutdownInternal, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.logWarn
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.running
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isRunning() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.running
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void connectAndStart();

    protected abstract void writeInternal(org.apache.logging.log4j.core.LogEvent arg0);

    protected abstract boolean commitAndClose();

    public final synchronized void flush() {
        // Байткод инструкций: 47
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.isRunning, java.util.ArrayList.size, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.connectAndStart, java.util.ArrayList.iterator, java.util.Iterator.hasNext
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void write(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.ArrayList.add, java.util.ArrayList.size, org.apache.logging.log4j.core.LogEvent.isEndOfBatch, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.flush, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.connectAndStart
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.bufferSize, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager getManager(java.lang.String arg0, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager$AbstractFactoryData arg1, org.apache.logging.log4j.core.appender.ManagerFactory arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
