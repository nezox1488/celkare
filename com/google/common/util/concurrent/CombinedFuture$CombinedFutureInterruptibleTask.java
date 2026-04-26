package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CombinedFuture$CombinedFutureInterruptibleTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class CombinedFuture$CombinedFutureInterruptibleTask extends com.google.common.util.concurrent.InterruptibleTask {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.Executor listenerExecutor;
    volatile boolean thrownByExecute;
    final com.google.common.util.concurrent.CombinedFuture this$0;

    // ========== МЕТОДЫ ==========

    public CombinedFuture$CombinedFutureInterruptibleTask(com.google.common.util.concurrent.CombinedFuture arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.util.concurrent.InterruptibleTask.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.this$0, com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.thrownByExecute, com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.listenerExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void runInterruptibly() {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.util.concurrent.CombinedFuture.isDone, com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.setValue, java.util.concurrent.ExecutionException.getCause, com.google.common.util.concurrent.CombinedFuture.setException, com.google.common.util.concurrent.CombinedFuture.cancel
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.thrownByExecute, com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean wasInterrupted() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.CombinedFuture.wasInterrupted
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void execute() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.Executor.execute, com.google.common.util.concurrent.CombinedFuture.setException
        // Доступ к полям: com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.listenerExecutor, com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.thrownByExecute, com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void setValue() throws java.lang.Exception;

}
