package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/DefaultEventExecutorChooserFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultEventExecutorChooserFactory implements io.netty.util.concurrent.EventExecutorChooserFactory {

    // ========== ПОЛЯ ==========
    public static final io.netty.util.concurrent.DefaultEventExecutorChooserFactory INSTANCE;

    // ========== МЕТОДЫ ==========

    private DefaultEventExecutorChooserFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.EventExecutorChooserFactory$EventExecutorChooser newChooser(io.netty.util.concurrent.EventExecutor[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.concurrent.DefaultEventExecutorChooserFactory.isPowerOfTwo, io.netty.util.concurrent.DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser.<init>, io.netty.util.concurrent.DefaultEventExecutorChooserFactory$GenericEventExecutorChooser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isPowerOfTwo(int arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
