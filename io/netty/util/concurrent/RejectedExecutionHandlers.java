package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/RejectedExecutionHandlers.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class RejectedExecutionHandlers {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.concurrent.RejectedExecutionHandler REJECT;

    // ========== МЕТОДЫ ==========

    private RejectedExecutionHandlers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.util.concurrent.RejectedExecutionHandler reject() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.concurrent.RejectedExecutionHandlers.REJECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.util.concurrent.RejectedExecutionHandler backoff(int arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 14
        // Строковые константы: "retries"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositive, java.util.concurrent.TimeUnit.toNanos, io.netty.util.concurrent.RejectedExecutionHandlers$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
