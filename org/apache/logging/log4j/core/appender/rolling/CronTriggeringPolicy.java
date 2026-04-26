package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/CronTriggeringPolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CronTriggeringPolicy extends org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy {

    // ========== ПОЛЯ ==========
    private static final java.lang.String defaultSchedule = "0 0 0 * * ?";
    private org.apache.logging.log4j.core.appender.rolling.RollingFileManager manager;
    private final org.apache.logging.log4j.core.util.CronExpression cronExpression;
    private final org.apache.logging.log4j.core.config.Configuration configuration;
    private final boolean checkOnStartup;
    private volatile java.util.Date lastRollDate;
    private org.apache.logging.log4j.core.config.CronScheduledFuture future;

    // ========== МЕТОДЫ ==========

    private CronTriggeringPolicy(org.apache.logging.log4j.core.util.CronExpression arg0, boolean arg1, org.apache.logging.log4j.core.config.Configuration arg2) {
        // Байткод инструкций: 18
        // Строковые константы: "schedule", "configuration"
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.cronExpression, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.configuration, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.checkOnStartup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialize(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 92
        // Строковые константы: "LastRollForFile {}, LastRegula..."
        // Вызовы методов: java.util.Date.<init>, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getFileTime, org.apache.logging.log4j.core.util.CronExpression.getPrevFireTime, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getPatternProcessor, java.util.Date.getTime и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.manager, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.cronExpression, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.LOGGER, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.checkOnStartup, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.lastRollDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTriggeringEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.util.CronExpression getCronExpression() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.cronExpression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy createPolicy(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 32
        // Строковые константы: "No schedule specified, default...", "0 0 0 * * ?", "Invalid expression specified. ..." и еще 1
        // Вызовы методов: java.lang.Boolean.parseBoolean, org.apache.logging.log4j.Logger.info, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.getSchedule, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.util.CronExpression getSchedule(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Invalid cron expression - "
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void rollover() {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getPatternProcessor, java.util.Date.getTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.setPrevFileTime, java.util.Date.<init>, org.apache.logging.log4j.core.util.CronExpression.getPrevFireTime
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.manager, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.lastRollDate, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.cronExpression, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.setStopping, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.stop, org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "CronTriggeringPolicy(schedule=", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.util.CronExpression.getCronExpression, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.cronExpression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.CronTriggeringPolicy.rollover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
