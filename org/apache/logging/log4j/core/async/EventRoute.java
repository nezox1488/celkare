package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/EventRoute.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract enum EventRoute extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.async.EventRoute ENQUEUE;
    public static final org.apache.logging.log4j.core.async.EventRoute SYNCHRONOUS;
    public static final org.apache.logging.log4j.core.async.EventRoute DISCARD;
    private static final org.apache.logging.log4j.core.async.EventRoute[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.async.EventRoute[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.async.EventRoute;.clone
        // Доступ к полям: org.apache.logging.log4j.core.async.EventRoute.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.async.EventRoute valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private EventRoute(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void logMessage(org.apache.logging.log4j.core.async.AsyncLogger arg0, java.lang.String arg1, org.apache.logging.log4j.Level arg2, org.apache.logging.log4j.Marker arg3, org.apache.logging.log4j.message.Message arg4, java.lang.Throwable arg5);

    public abstract void logMessage(org.apache.logging.log4j.core.async.AsyncLoggerConfig arg0, org.apache.logging.log4j.core.LogEvent arg1);

    public abstract void logMessage(org.apache.logging.log4j.core.appender.AsyncAppender arg0, org.apache.logging.log4j.core.LogEvent arg1);

    EventRoute(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.async.EventRoute$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.async.EventRoute.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
