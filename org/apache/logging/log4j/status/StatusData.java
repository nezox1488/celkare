package org.apache.logging.log4j.status;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/status/StatusData.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StatusData implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4341916115118014017;
    private final long timestamp;
    private final java.lang.StackTraceElement caller;
    private final org.apache.logging.log4j.Level level;
    private final org.apache.logging.log4j.message.Message msg;
    private java.lang.String threadName;
    private final java.lang.Throwable throwable;

    // ========== МЕТОДЫ ==========

    public StatusData(java.lang.StackTraceElement arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.message.Message arg2, java.lang.Throwable arg3, java.lang.String arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.currentTimeMillis
        // Доступ к полям: org.apache.logging.log4j.status.StatusData.timestamp, org.apache.logging.log4j.status.StatusData.caller, org.apache.logging.log4j.status.StatusData.level, org.apache.logging.log4j.status.StatusData.msg, org.apache.logging.log4j.status.StatusData.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getTimestamp() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.status.StatusData.timestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.StackTraceElement getStackTraceElement() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.status.StatusData.caller
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.status.StatusData.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message getMessage() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.status.StatusData.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getThreadName() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getName
        // Доступ к полям: org.apache.logging.log4j.status.StatusData.threadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.status.StatusData.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedStatus() {
        // Байткод инструкций: 104
        // Строковые константы: "yyyy-MM-dd HH:mm:ss,SSS"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.text.SimpleDateFormat.<init>, java.util.Date.<init>, java.text.SimpleDateFormat.format, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.status.StatusData.timestamp, org.apache.logging.log4j.status.StatusData.level, org.apache.logging.log4j.status.StatusData.msg, org.apache.logging.log4j.status.StatusData.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
