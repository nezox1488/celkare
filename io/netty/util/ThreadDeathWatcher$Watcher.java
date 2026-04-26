package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ThreadDeathWatcher$Watcher.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ThreadDeathWatcher$Watcher implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final java.util.List watchees;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private ThreadDeathWatcher$Watcher() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: io.netty.util.ThreadDeathWatcher$Watcher.watchees
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 53
        // Числовые константы: 1000
        // Вызовы методов: io.netty.util.ThreadDeathWatcher$Watcher.fetchWatchees, io.netty.util.ThreadDeathWatcher$Watcher.notifyWatchees, java.lang.Thread.sleep, java.util.List.isEmpty, io.netty.util.ThreadDeathWatcher.access$100 и другие...
        // Доступ к полям: io.netty.util.ThreadDeathWatcher$Watcher.watchees, io.netty.util.ThreadDeathWatcher$Watcher.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchWatchees() {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.util.ThreadDeathWatcher.access$100, java.util.Queue.poll, java.util.List.add, java.util.List.remove
        // Доступ к полям: io.netty.util.ThreadDeathWatcher$Entry.isWatch, io.netty.util.ThreadDeathWatcher$Watcher.watchees
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyWatchees() {
        // Байткод инструкций: 42
        // Строковые константы: "Thread death watcher task rais..."
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.Thread.isAlive, java.util.List.remove, java.lang.Runnable.run
        // Доступ к полям: io.netty.util.ThreadDeathWatcher$Watcher.watchees, io.netty.util.ThreadDeathWatcher$Entry.thread, io.netty.util.ThreadDeathWatcher$Entry.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ThreadDeathWatcher$Watcher(io.netty.util.ThreadDeathWatcher$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.ThreadDeathWatcher$Watcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
