package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/DefaultFutureListeners.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultFutureListeners {

    // ========== ПОЛЯ ==========
    private io.netty.util.concurrent.GenericFutureListener[] listeners;
    private int size;
    private int progressiveSize;

    // ========== МЕТОДЫ ==========

    DefaultFutureListeners(io.netty.util.concurrent.GenericFutureListener arg0, io.netty.util.concurrent.GenericFutureListener arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.concurrent.DefaultFutureListeners.listeners, io.netty.util.concurrent.DefaultFutureListeners.size, io.netty.util.concurrent.DefaultFutureListeners.progressiveSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: io.netty.util.concurrent.DefaultFutureListeners.listeners, io.netty.util.concurrent.DefaultFutureListeners.size, io.netty.util.concurrent.DefaultFutureListeners.progressiveSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: io.netty.util.concurrent.DefaultFutureListeners.listeners, io.netty.util.concurrent.DefaultFutureListeners.size, io.netty.util.concurrent.DefaultFutureListeners.progressiveSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.GenericFutureListener[] listeners() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.DefaultFutureListeners.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.DefaultFutureListeners.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int progressiveSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.DefaultFutureListeners.progressiveSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
