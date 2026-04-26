package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser implements io.netty.util.concurrent.EventExecutorChooserFactory$EventExecutorChooser {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicInteger idx;
    private final io.netty.util.concurrent.EventExecutor[] executors;

    // ========== МЕТОДЫ ==========

    DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser(io.netty.util.concurrent.EventExecutor[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: io.netty.util.concurrent.DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser.idx, io.netty.util.concurrent.DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser.executors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.getAndIncrement
        // Доступ к полям: io.netty.util.concurrent.DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser.executors, io.netty.util.concurrent.DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser.idx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
