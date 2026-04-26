package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ListenableFutureTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ListenableFutureTask extends java.util.concurrent.FutureTask implements com.google.common.util.concurrent.ListenableFuture {

    // ========== ПОЛЯ ==========
    private final com.google.common.util.concurrent.ExecutionList executionList;

    // ========== МЕТОДЫ ==========

    public static com.google.common.util.concurrent.ListenableFutureTask create(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ListenableFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.ListenableFutureTask create(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ListenableFutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ListenableFutureTask(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.FutureTask.<init>, com.google.common.util.concurrent.ExecutionList.<init>
        // Доступ к полям: com.google.common.util.concurrent.ListenableFutureTask.executionList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ListenableFutureTask(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.FutureTask.<init>, com.google.common.util.concurrent.ExecutionList.<init>
        // Доступ к полям: com.google.common.util.concurrent.ListenableFutureTask.executionList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(java.lang.Runnable arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ExecutionList.add
        // Доступ к полям: com.google.common.util.concurrent.ListenableFutureTask.executionList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void done() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ExecutionList.execute
        // Доступ к полям: com.google.common.util.concurrent.ListenableFutureTask.executionList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
