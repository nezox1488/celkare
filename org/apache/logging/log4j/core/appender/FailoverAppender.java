package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/FailoverAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FailoverAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_INTERVAL_SECONDS = 60;
    private final java.lang.String primaryRef;
    private final java.lang.String[] failovers;
    private final org.apache.logging.log4j.core.config.Configuration config;
    private org.apache.logging.log4j.core.config.AppenderControl primary;
    private final java.util.List failoverAppenders;
    private final long intervalNanos;
    private volatile long nextCheckNanos;

    // ========== МЕТОДЫ ==========

    private FailoverAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, java.lang.String arg2, java.lang.String[] arg3, int arg4, org.apache.logging.log4j.core.config.Configuration arg5, boolean arg6) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, java.util.ArrayList.<init>, java.util.concurrent.TimeUnit.toNanos
        // Доступ к полям: org.apache.logging.log4j.core.appender.FailoverAppender.failoverAppenders, org.apache.logging.log4j.core.appender.FailoverAppender.nextCheckNanos, org.apache.logging.log4j.core.appender.FailoverAppender.primaryRef, org.apache.logging.log4j.core.appender.FailoverAppender.failovers, org.apache.logging.log4j.core.appender.FailoverAppender.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 103
        // Строковые константы: "Unable to locate primary Appen...", "Failover appender ", " is not configured" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getAppenders, java.util.Map.get, org.apache.logging.log4j.core.config.AppenderControl.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.FailoverAppender.config, org.apache.logging.log4j.core.appender.FailoverAppender.primaryRef, org.apache.logging.log4j.core.appender.FailoverAppender.primary, org.apache.logging.log4j.core.appender.FailoverAppender.LOGGER, org.apache.logging.log4j.core.appender.FailoverAppender.failovers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "FailoverAppender ", " did not start successfully"
        // Вызовы методов: org.apache.logging.log4j.core.appender.FailoverAppender.isStarted, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.FailoverAppender.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.FailoverAppender.nextCheckNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void callAppender(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.callAppender, java.lang.System.nanoTime, org.apache.logging.log4j.core.appender.FailoverAppender.failover
        // Доступ к полям: org.apache.logging.log4j.core.appender.FailoverAppender.primary, org.apache.logging.log4j.core.appender.FailoverAppender.nextCheckNanos, org.apache.logging.log4j.core.appender.FailoverAppender.intervalNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void failover(org.apache.logging.log4j.core.LogEvent arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "Unable to write to failover ap..."
        // Вызовы методов: org.apache.logging.log4j.LoggingException.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.AppenderControl.callAppender и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.FailoverAppender.failoverAppenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 56
        // Строковые константы: " primary=", ", failover={", ", "
        // Вызовы методов: org.apache.logging.log4j.core.appender.FailoverAppender.getName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.FailoverAppender.primary, org.apache.logging.log4j.core.appender.FailoverAppender.failovers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.FailoverAppender createAppender(java.lang.String arg0, java.lang.String arg1, java.lang.String[] arg2, java.lang.String arg3, org.apache.logging.log4j.core.config.Configuration arg4, org.apache.logging.log4j.core.Filter arg5, java.lang.String arg6) {
        // Байткод инструкций: 70
        // Строковые константы: "A name for the Appender must b...", "A primary Appender must be spe...", "At least one failover Appender..." и еще 2
        // Числовые константы: 60000
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.FailoverAppender.parseInt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.FailoverAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
