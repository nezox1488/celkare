package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AbstractManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractManager implements java.lang.AutoCloseable {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.util.Map MAP;
    private static final java.util.concurrent.locks.Lock LOCK;
    protected int count;
    private final java.lang.String name;
    private final org.apache.logging.log4j.core.LoggerContext loggerContext;

    // ========== МЕТОДЫ ==========

    protected AbstractManager(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Starting {} {}"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, org.apache.logging.log4j.Logger.debug
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractManager.loggerContext, org.apache.logging.log4j.core.appender.AbstractManager.name, org.apache.logging.log4j.core.appender.AbstractManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.stop
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.DEFAULT_STOP_TIMEUNIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "Shutting down {} {}", "Shut down {} {}, all resources..."
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Map.remove, java.lang.Object.getClass, java.lang.Class.getSimpleName, org.apache.logging.log4j.core.appender.AbstractManager.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractManager.LOCK, org.apache.logging.log4j.core.appender.AbstractManager.count, org.apache.logging.log4j.core.appender.AbstractManager.MAP, org.apache.logging.log4j.core.appender.AbstractManager.name, org.apache.logging.log4j.core.appender.AbstractManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.appender.AbstractManager getManager(java.lang.String arg0, org.apache.logging.log4j.core.appender.ManagerFactory arg1, java.lang.Object arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "ManagerFactory [", "] unable to create manager for...", "] with data [" и еще 1
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Map.get, org.apache.logging.log4j.core.appender.ManagerFactory.createManager, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractManager.LOCK, org.apache.logging.log4j.core.appender.AbstractManager.MAP, org.apache.logging.log4j.core.appender.AbstractManager.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updateData(java.lang.Object arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean hasManager(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Map.containsKey, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractManager.LOCK, org.apache.logging.log4j.core.appender.AbstractManager.MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int getCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractManager.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.core.LoggerContext getLoggerContext() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractManager.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void release() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractManager.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 32
        // Строковые константы: "{} {} {}: {}"
        // Вызовы методов: org.apache.logging.log4j.Logger.getMessageFactory, java.lang.Object.getClass, java.lang.Class.getSimpleName, org.apache.logging.log4j.core.appender.AbstractManager.getName, org.apache.logging.log4j.message.MessageFactory.newMessage
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logDebug(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.log
        // Доступ к полям: org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logError(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.log
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logWarn(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.log
        // Доступ к полям: org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
