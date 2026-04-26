package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ThreadDeathWatcher.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ThreadDeathWatcher {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    static final java.util.concurrent.ThreadFactory threadFactory;
    private static final java.util.Queue pendingEntries;
    private static final io.netty.util.ThreadDeathWatcher$Watcher watcher;
    private static final java.util.concurrent.atomic.AtomicBoolean started;
    private static volatile java.lang.Thread watcherThread;

    // ========== МЕТОДЫ ==========

    public static void watch(java.lang.Thread arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "thread", "task", "thread must be alive."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.Thread.isAlive, java.lang.IllegalArgumentException.<init>, io.netty.util.ThreadDeathWatcher.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unwatch(java.lang.Thread arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "thread", "task"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.ThreadDeathWatcher.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void schedule(java.lang.Thread arg0, java.lang.Runnable arg1, boolean arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.ThreadDeathWatcher$Entry.<init>, java.util.Queue.add, java.util.concurrent.atomic.AtomicBoolean.compareAndSet, java.util.concurrent.ThreadFactory.newThread, io.netty.util.ThreadDeathWatcher$1.<init>
        // Доступ к полям: io.netty.util.ThreadDeathWatcher.pendingEntries, io.netty.util.ThreadDeathWatcher.started, io.netty.util.ThreadDeathWatcher.threadFactory, io.netty.util.ThreadDeathWatcher.watcher, io.netty.util.ThreadDeathWatcher.watcherThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean awaitInactivity(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 29
        // Строковые константы: "unit"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.concurrent.TimeUnit.toMillis, java.lang.Thread.join, java.lang.Thread.isAlive
        // Доступ к полям: io.netty.util.ThreadDeathWatcher.watcherThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private ThreadDeathWatcher() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Queue access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ThreadDeathWatcher.pendingEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.atomic.AtomicBoolean access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ThreadDeathWatcher.started
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ThreadDeathWatcher.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
