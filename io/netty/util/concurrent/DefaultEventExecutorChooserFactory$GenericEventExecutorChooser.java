package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/DefaultEventExecutorChooserFactory$GenericEventExecutorChooser.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultEventExecutorChooserFactory$GenericEventExecutorChooser implements io.netty.util.concurrent.EventExecutorChooserFactory$EventExecutorChooser {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicInteger idx;
    private final io.netty.util.concurrent.EventExecutor[] executors;

    // ========== МЕТОДЫ ==========

    DefaultEventExecutorChooserFactory$GenericEventExecutorChooser(io.netty.util.concurrent.EventExecutor[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: io.netty.util.concurrent.DefaultEventExecutorChooserFactory$GenericEventExecutorChooser.idx, io.netty.util.concurrent.DefaultEventExecutorChooserFactory$GenericEventExecutorChooser.executors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.getAndIncrement, java.lang.Math.abs
        // Доступ к полям: io.netty.util.concurrent.DefaultEventExecutorChooserFactory$GenericEventExecutorChooser.executors, io.netty.util.concurrent.DefaultEventExecutorChooserFactory$GenericEventExecutorChooser.idx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
