package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/ConfigurationScheduler$CronRunnable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ConfigurationScheduler$CronRunnable implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.util.CronExpression cronExpression;
    private final java.lang.Runnable runnable;
    private org.apache.logging.log4j.core.config.CronScheduledFuture scheduledFuture;
    final org.apache.logging.log4j.core.config.ConfigurationScheduler this$0;

    // ========== МЕТОДЫ ==========

    public ConfigurationScheduler$CronRunnable(org.apache.logging.log4j.core.config.ConfigurationScheduler arg0, java.lang.Runnable arg1, org.apache.logging.log4j.core.util.CronExpression arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.this$0, org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.cronExpression, org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.runnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setScheduledFuture(org.apache.logging.log4j.core.config.CronScheduledFuture arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.scheduledFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 133
        // Строковые константы: "Cron thread woke up {} millis ...", "Cron expression {} scheduled t...", "{} caught error running comman..." и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.config.CronScheduledFuture.getFireTime, java.util.Date.getTime, java.lang.System.currentTimeMillis, org.apache.logging.log4j.core.config.ConfigurationScheduler.access$000, java.lang.Long.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.scheduledFuture, org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.runnable, org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.cronExpression, org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.this$0, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "CronRunnable{", " - "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.util.CronExpression.getCronExpression, org.apache.logging.log4j.core.config.CronScheduledFuture.getFireTime, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.cronExpression, org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.scheduledFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
