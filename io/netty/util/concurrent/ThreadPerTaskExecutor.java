package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/ThreadPerTaskExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ThreadPerTaskExecutor implements java.util.concurrent.Executor {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ThreadFactory threadFactory;

    // ========== МЕТОДЫ ==========

    public ThreadPerTaskExecutor(java.util.concurrent.ThreadFactory arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "threadFactory"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.concurrent.ThreadPerTaskExecutor.threadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ThreadFactory.newThread, java.lang.Thread.start
        // Доступ к полям: io.netty.util.concurrent.ThreadPerTaskExecutor.threadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
