package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CombinedFuture$CallableInterruptibleTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CombinedFuture$CallableInterruptibleTask extends com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.Callable callable;
    final com.google.common.util.concurrent.CombinedFuture this$0;

    // ========== МЕТОДЫ ==========

    public CombinedFuture$CallableInterruptibleTask(com.google.common.util.concurrent.CombinedFuture arg0, java.util.concurrent.Callable arg1, java.util.concurrent.Executor arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CallableInterruptibleTask.this$0, com.google.common.util.concurrent.CombinedFuture$CallableInterruptibleTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setValue() throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.Callable.call, com.google.common.util.concurrent.CombinedFuture.set
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CallableInterruptibleTask.this$0, com.google.common.util.concurrent.CombinedFuture$CallableInterruptibleTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
