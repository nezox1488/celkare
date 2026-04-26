package org.apache.logging.log4j.core.appender.routing;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/routing/IdlePurgePolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class IdlePurgePolicy extends org.apache.logging.log4j.core.AbstractLifeCycle implements org.apache.logging.log4j.core.appender.routing.PurgePolicy, java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final long timeToLive;
    private final long checkInterval;
    private final java.util.concurrent.ConcurrentMap appendersUsage;
    private org.apache.logging.log4j.core.appender.routing.RoutingAppender routingAppender;
    private final org.apache.logging.log4j.core.config.ConfigurationScheduler scheduler;
    private volatile java.util.concurrent.ScheduledFuture future;

    // ========== МЕТОДЫ ==========

    public IdlePurgePolicy(long arg0, long arg1, org.apache.logging.log4j.core.config.ConfigurationScheduler arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.appendersUsage, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.timeToLive, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.checkInterval, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.scheduler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialize(org.apache.logging.log4j.core.appender.routing.RoutingAppender arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.routingAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.setStopping, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.stop, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void purge() {
        // Байткод инструкций: 55
        // Строковые константы: "Removing appender "
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.timeToLive, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.appendersUsage, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.LOGGER, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.routingAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.lang.String arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.System.currentTimeMillis, java.lang.Long.valueOf, java.util.concurrent.ConcurrentMap.put, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.scheduleNext
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.appendersUsage, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.purge, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.scheduleNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scheduleNext() {
        // Байткод инструкций: 62
        // Числовые константы: 9223372036854775807, 9223372036854775807
        // Вызовы методов: java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.appendersUsage, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.timeToLive, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.scheduler, java.util.concurrent.TimeUnit.MILLISECONDS, org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.routing.PurgePolicy createPurgePolicy(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.core.config.Configuration arg3) {
        // Байткод инструкций: 76
        // Строковые константы: "A timeToLive value is required", "Invalid timeUnit value {}. tim...", "timeToLive must be positive. t..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.lang.String.toUpperCase, java.util.concurrent.TimeUnit.valueOf, java.lang.Long.parseLong, java.util.concurrent.TimeUnit.toMillis и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.LOGGER, java.util.concurrent.TimeUnit.MINUTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: "timeToLive="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.routing.IdlePurgePolicy.timeToLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
