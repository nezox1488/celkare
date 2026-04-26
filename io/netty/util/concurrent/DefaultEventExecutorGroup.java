package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/DefaultEventExecutorGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultEventExecutorGroup extends io.netty.util.concurrent.MultithreadEventExecutorGroup {

    // ========== МЕТОДЫ ==========

    public DefaultEventExecutorGroup(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultEventExecutorGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultEventExecutorGroup(int arg0, java.util.concurrent.ThreadFactory arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.util.concurrent.DefaultEventExecutorGroup.<init>
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.DEFAULT_MAX_PENDING_EXECUTOR_TASKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultEventExecutorGroup(int arg0, java.util.concurrent.ThreadFactory arg1, int arg2, io.netty.util.concurrent.RejectedExecutionHandler arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.util.concurrent.MultithreadEventExecutorGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.util.concurrent.EventExecutor newChild(java.util.concurrent.Executor arg0, java.lang.Object[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.intValue, io.netty.util.concurrent.DefaultEventExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
