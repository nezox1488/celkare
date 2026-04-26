package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/ConfigurationScheduler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ConfigurationScheduler extends org.apache.logging.log4j.core.AbstractLifeCycle {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String SIMPLE_NAME;
    private static final int MAX_SCHEDULED_ITEMS = 5;
    private java.util.concurrent.ScheduledExecutorService executorService;
    private int scheduledItems;

    // ========== МЕТОДЫ ==========

    public ConfigurationScheduler() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.scheduledItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "{} shutting down threads in {}", "ConfigurationScheduler stopped..."
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationScheduler.setStopping, org.apache.logging.log4j.core.config.ConfigurationScheduler.isExecutorServiceSet, org.apache.logging.log4j.core.config.ConfigurationScheduler.getExecutorService, org.apache.logging.log4j.Logger.debug, java.util.concurrent.ScheduledExecutorService.shutdown и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.LOGGER, org.apache.logging.log4j.core.config.ConfigurationScheduler.SIMPLE_NAME, org.apache.logging.log4j.core.config.ConfigurationScheduler.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isExecutorServiceSet() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void incrementScheduledItems() {
        // Байткод инструкций: 17
        // Строковые константы: "{} attempted to increment sche..."
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationScheduler.isExecutorServiceSet, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.LOGGER, org.apache.logging.log4j.core.config.ConfigurationScheduler.SIMPLE_NAME, org.apache.logging.log4j.core.config.ConfigurationScheduler.scheduledItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void decrementScheduledItems() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationScheduler.isStarted
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.scheduledItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationScheduler.getExecutorService, java.util.concurrent.ScheduledExecutorService.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationScheduler.getExecutorService, java.util.concurrent.ScheduledExecutorService.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.CronScheduledFuture scheduleWithCron(org.apache.logging.log4j.core.util.CronExpression arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Date.<init>, org.apache.logging.log4j.core.config.ConfigurationScheduler.scheduleWithCron
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.CronScheduledFuture scheduleWithCron(org.apache.logging.log4j.core.util.CronExpression arg0, java.util.Date arg1, java.lang.Runnable arg2) {
        // Байткод инструкций: 44
        // Строковые константы: "Scheduled cron expression {} t..."
        // Вызовы методов: java.util.Date.<init>, org.apache.logging.log4j.core.util.CronExpression.getNextValidTimeAfter, org.apache.logging.log4j.core.config.ConfigurationScheduler$CronRunnable.<init>, org.apache.logging.log4j.core.config.ConfigurationScheduler.nextFireInterval, org.apache.logging.log4j.core.config.ConfigurationScheduler.schedule
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS, org.apache.logging.log4j.core.config.ConfigurationScheduler.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationScheduler.getExecutorService, java.util.concurrent.ScheduledExecutorService.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationScheduler.getExecutorService, java.util.concurrent.ScheduledExecutorService.scheduleWithFixedDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long nextFireInterval(java.util.Date arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Date.getTime, java.util.Date.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private java.util.concurrent.ScheduledExecutorService getExecutorService() {
        // Байткод инструкций: 46
        // Строковые константы: "{} starting {} threads", "Scheduled", "{}: No scheduled items"
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.debug, java.lang.Math.min, org.apache.logging.log4j.core.util.Log4jThreadFactory.createDaemonThreadFactory, java.util.concurrent.ScheduledThreadPoolExecutor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.executorService, org.apache.logging.log4j.core.config.ConfigurationScheduler.scheduledItems, org.apache.logging.log4j.core.config.ConfigurationScheduler.LOGGER, org.apache.logging.log4j.core.config.ConfigurationScheduler.SIMPLE_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 46
        // Строковые константы: "ConfigurationScheduler {", ", ", "}"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.concurrent.ScheduledThreadPoolExecutor.getQueue, java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfigurationScheduler.SIMPLE_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
