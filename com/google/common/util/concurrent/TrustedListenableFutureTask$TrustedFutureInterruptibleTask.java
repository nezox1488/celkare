package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/TrustedListenableFutureTask$TrustedFutureInterruptibleTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TrustedListenableFutureTask$TrustedFutureInterruptibleTask extends com.google.common.util.concurrent.InterruptibleTask {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.Callable callable;
    final com.google.common.util.concurrent.TrustedListenableFutureTask this$0;

    // ========== МЕТОДЫ ==========

    TrustedListenableFutureTask$TrustedFutureInterruptibleTask(com.google.common.util.concurrent.TrustedListenableFutureTask arg0, java.util.concurrent.Callable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.util.concurrent.InterruptibleTask.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.this$0, com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runInterruptibly() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.util.concurrent.TrustedListenableFutureTask.isDone, java.util.concurrent.Callable.call, com.google.common.util.concurrent.TrustedListenableFutureTask.set, com.google.common.util.concurrent.TrustedListenableFutureTask.setException
        // Доступ к полям: com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.this$0, com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean wasInterrupted() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.TrustedListenableFutureTask.wasInterrupted
        // Доступ к полям: com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.google.common.util.concurrent.TrustedListenableFutureTask$TrustedFutureInterruptibleTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
