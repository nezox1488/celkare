package org.apache.logging.log4j.status;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/status/StatusLogger.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class StatusLogger extends org.apache.logging.log4j.spi.AbstractLogger {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MAX_STATUS_ENTRIES = "log4j2.status.entries";
    public static final java.lang.String DEFAULT_STATUS_LISTENER_LEVEL = "log4j2.StatusLogger.level";
    private static final long serialVersionUID = 2;
    private static final java.lang.String NOT_AVAIL = "?";
    private static final org.apache.logging.log4j.util.PropertiesUtil PROPS;
    private static final int MAX_ENTRIES;
    private static final java.lang.String DEFAULT_STATUS_LEVEL;
    private static final org.apache.logging.log4j.status.StatusLogger STATUS_LOGGER;
    private final org.apache.logging.log4j.simple.SimpleLogger logger;
    private final java.util.Collection listeners;
    private final java.util.concurrent.locks.ReadWriteLock listenersLock;
    private final java.util.Queue messages;
    private final java.util.concurrent.locks.Lock msgLock;
    private int listenersLevel;

    // ========== МЕТОДЫ ==========

    private StatusLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 48
        // Строковые константы: "StatusLogger", ""
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>, java.util.concurrent.locks.ReentrantReadWriteLock.<init>, org.apache.logging.log4j.status.StatusLogger$BoundedQueue.<init>, java.util.concurrent.locks.ReentrantLock.<init>
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.listeners, org.apache.logging.log4j.status.StatusLogger.listenersLock, org.apache.logging.log4j.status.StatusLogger.MAX_ENTRIES, org.apache.logging.log4j.status.StatusLogger.messages, org.apache.logging.log4j.status.StatusLogger.msgLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.status.StatusLogger getLogger() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.STATUS_LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.simple.SimpleLogger.setLevel
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerListener(org.apache.logging.log4j.status.StatusListener arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, java.util.Collection.add, org.apache.logging.log4j.status.StatusListener.getStatusLevel, org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.listenersLock, org.apache.logging.log4j.status.StatusLogger.listeners, org.apache.logging.log4j.status.StatusLogger.listenersLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(org.apache.logging.log4j.status.StatusListener arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.closeSilently, java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, java.util.Collection.remove, org.apache.logging.log4j.Level.toLevel и другие...
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.listenersLock, org.apache.logging.log4j.status.StatusLogger.listeners, org.apache.logging.log4j.status.StatusLogger.DEFAULT_STATUS_LEVEL, org.apache.logging.log4j.Level.WARN, org.apache.logging.log4j.status.StatusLogger.listenersLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateListenerLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.listenersLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Iterable getListeners() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reset() {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.listenersLock, org.apache.logging.log4j.status.StatusLogger.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void closeSilently(java.io.Closeable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.Closeable.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getStatusData() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.ArrayList.<init>, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.msgLock, org.apache.logging.log4j.status.StatusLogger.messages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Queue.clear, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.msgLock, org.apache.logging.log4j.status.StatusLogger.messages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.simple.SimpleLogger.getLevel
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getStackTrace, org.apache.logging.log4j.status.StatusLogger.getStackTraceElement, org.apache.logging.log4j.status.StatusData.<init>, java.util.concurrent.locks.Lock.lock и другие...
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.msgLock, org.apache.logging.log4j.status.StatusLogger.messages, org.apache.logging.log4j.status.StatusLogger.listeners, org.apache.logging.log4j.status.StatusLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.StackTraceElement getStackTraceElement(java.lang.String arg0, java.lang.StackTraceElement[] arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "?"
        // Вызовы методов: java.lang.StackTraceElement.getClassName, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.CharSequence arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.Object arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.message.Message arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Collection.size, org.apache.logging.log4j.Level.intLevel, org.apache.logging.log4j.simple.SimpleLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.listeners, org.apache.logging.log4j.status.StatusLogger.listenersLevel, org.apache.logging.log4j.status.StatusLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Queue access$000(org.apache.logging.log4j.status.StatusLogger arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.status.StatusLogger.messages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
