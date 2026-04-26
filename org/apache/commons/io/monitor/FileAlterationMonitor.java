package org.apache.commons.io.monitor;

// Декомпилировано с демаппингом из: org/apache/commons/io/monitor/FileAlterationMonitor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class FileAlterationMonitor implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final long interval;
    private final java.util.List observers;
    private java.lang.Thread thread;
    private java.util.concurrent.ThreadFactory threadFactory;
    private volatile boolean running;

    // ========== МЕТОДЫ ==========

    public FileAlterationMonitor() {
        // Байткод инструкций: 4
        // Числовые константы: 10000
        // Вызовы методов: org.apache.commons.io.monitor.FileAlterationMonitor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileAlterationMonitor(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.observers, org.apache.commons.io.monitor.FileAlterationMonitor.thread, org.apache.commons.io.monitor.FileAlterationMonitor.running, org.apache.commons.io.monitor.FileAlterationMonitor.interval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileAlterationMonitor(long arg0, org.apache.commons.io.monitor.FileAlterationObserver[] arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.commons.io.monitor.FileAlterationMonitor.<init>, org.apache.commons.io.monitor.FileAlterationMonitor.addObserver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getInterval() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.interval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void setThreadFactory(java.util.concurrent.ThreadFactory arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.threadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addObserver(org.apache.commons.io.monitor.FileAlterationObserver arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.observers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeObserver(org.apache.commons.io.monitor.FileAlterationObserver arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.observers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Iterable getObservers() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.observers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void start() throws java.lang.Exception {
        // Байткод инструкций: 50
        // Строковые константы: "Monitor is already running"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.monitor.FileAlterationObserver.initialize
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.running, org.apache.commons.io.monitor.FileAlterationMonitor.observers, org.apache.commons.io.monitor.FileAlterationMonitor.threadFactory, org.apache.commons.io.monitor.FileAlterationMonitor.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void stop() throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.monitor.FileAlterationMonitor.stop
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.interval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void stop(long arg0) throws java.lang.Exception {
        // Байткод инструкций: 41
        // Строковые константы: "Monitor is not running"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.Thread.join, java.lang.Thread.currentThread, java.lang.Thread.interrupt, java.util.List.iterator
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.running, org.apache.commons.io.monitor.FileAlterationMonitor.thread, org.apache.commons.io.monitor.FileAlterationMonitor.observers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.monitor.FileAlterationObserver.checkAndNotify, java.lang.Thread.sleep
        // Доступ к полям: org.apache.commons.io.monitor.FileAlterationMonitor.running, org.apache.commons.io.monitor.FileAlterationMonitor.observers, org.apache.commons.io.monitor.FileAlterationMonitor.interval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
