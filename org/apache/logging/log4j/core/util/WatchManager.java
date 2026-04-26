package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/WatchManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class WatchManager extends org.apache.logging.log4j.core.AbstractLifeCycle {

    // ========== ПОЛЯ ==========
    private static org.apache.logging.log4j.Logger logger;
    private final java.util.concurrent.ConcurrentMap watchers;
    private int intervalSeconds;
    private java.util.concurrent.ScheduledFuture future;
    private final org.apache.logging.log4j.core.config.ConfigurationScheduler scheduler;

    // ========== МЕТОДЫ ==========

    public WatchManager(org.apache.logging.log4j.core.config.ConfigurationScheduler arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.watchers, org.apache.logging.log4j.core.util.WatchManager.intervalSeconds, org.apache.logging.log4j.core.util.WatchManager.scheduler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIntervalSeconds(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.logging.log4j.core.util.WatchManager.isStarted, org.apache.logging.log4j.core.config.ConfigurationScheduler.decrementScheduledItems, org.apache.logging.log4j.core.config.ConfigurationScheduler.incrementScheduledItems
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.intervalSeconds, org.apache.logging.log4j.core.util.WatchManager.scheduler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIntervalSeconds() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.intervalSeconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void start() {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.start, org.apache.logging.log4j.core.util.WatchManager$WatchRunnable.<init>, org.apache.logging.log4j.core.config.ConfigurationScheduler.scheduleWithFixedDelay
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.intervalSeconds, org.apache.logging.log4j.core.util.WatchManager.scheduler, java.util.concurrent.TimeUnit.SECONDS, org.apache.logging.log4j.core.util.WatchManager.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.util.WatchManager.setStopping, org.apache.logging.log4j.core.util.WatchManager.stop, org.apache.logging.log4j.core.util.WatchManager.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void watchFile(java.io.File arg0, org.apache.logging.log4j.core.util.FileWatcher arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.File.lastModified, org.apache.logging.log4j.core.util.WatchManager$FileMonitor.<init>, java.util.concurrent.ConcurrentMap.put
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.watchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getWatchers() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.HashMap.<init>, java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.watchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ConcurrentMap access$200(org.apache.logging.log4j.core.util.WatchManager arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.watchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.util.WatchManager.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
