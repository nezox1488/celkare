package org.apache.logging.log4j.status;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/status/StatusConsoleListener.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StatusConsoleListener implements org.apache.logging.log4j.status.StatusListener {

    // ========== ПОЛЯ ==========
    private org.apache.logging.log4j.Level level;
    private java.lang.String[] filters;
    private final java.io.PrintStream stream;

    // ========== МЕТОДЫ ==========

    public StatusConsoleListener(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.status.StatusConsoleListener.<init>
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StatusConsoleListener(org.apache.logging.log4j.Level arg0, java.io.PrintStream arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "You must provide a stream to u..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.Level.FATAL, org.apache.logging.log4j.status.StatusConsoleListener.level, org.apache.logging.log4j.status.StatusConsoleListener.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.status.StatusConsoleListener.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.Level getStatusLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.status.StatusConsoleListener.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void log(org.apache.logging.log4j.status.StatusData arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.status.StatusConsoleListener.filtered, org.apache.logging.log4j.status.StatusData.getFormattedStatus, java.io.PrintStream.println
        // Доступ к полям: org.apache.logging.log4j.status.StatusConsoleListener.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFilters(java.lang.String[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.status.StatusConsoleListener.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean filtered(org.apache.logging.log4j.status.StatusData arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.logging.log4j.status.StatusData.getStackTraceElement, java.lang.StackTraceElement.getClassName, java.lang.String.startsWith
        // Доступ к полям: org.apache.logging.log4j.status.StatusConsoleListener.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.PrintStream.close
        // Доступ к полям: org.apache.logging.log4j.status.StatusConsoleListener.stream, java.lang.System.out, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
