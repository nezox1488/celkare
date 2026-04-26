package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ExecutionList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ExecutionList {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger log;
    private com.google.common.util.concurrent.ExecutionList$RunnableExecutorPair runnables;
    private boolean executed;

    // ========== МЕТОДЫ ==========

    public ExecutionList() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.Runnable arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "Runnable was null.", "Executor was null."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.ExecutionList$RunnableExecutorPair.<init>, com.google.common.util.concurrent.ExecutionList.executeListener
        // Доступ к полям: com.google.common.util.concurrent.ExecutionList.executed, com.google.common.util.concurrent.ExecutionList.runnables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute() {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.common.util.concurrent.ExecutionList.executeListener и другие...
        // Доступ к полям: com.google.common.util.concurrent.ExecutionList.executed, com.google.common.util.concurrent.ExecutionList.runnables, com.google.common.util.concurrent.ExecutionList$RunnableExecutorPair.next, com.google.common.util.concurrent.ExecutionList$RunnableExecutorPair.runnable, com.google.common.util.concurrent.ExecutionList$RunnableExecutorPair.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void executeListener(java.lang.Runnable arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "RuntimeException while executi...", " with executor "
        // Вызовы методов: java.util.concurrent.Executor.execute, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.util.concurrent.ExecutionList.log, java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
