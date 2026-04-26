package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/FastThreadLocalRunnable.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class FastThreadLocalRunnable implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final java.lang.Runnable runnable;

    // ========== МЕТОДЫ ==========

    private FastThreadLocalRunnable(java.lang.Runnable arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "runnable"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalRunnable.runnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Runnable.run, io.netty.util.concurrent.FastThreadLocal.removeAll
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalRunnable.runnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Runnable wrap(java.lang.Runnable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalRunnable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
