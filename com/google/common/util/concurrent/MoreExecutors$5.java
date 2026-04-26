package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/MoreExecutors$5.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MoreExecutors$5 implements java.util.concurrent.Executor {

    // ========== ПОЛЯ ==========
    volatile boolean thrownFromDelegate;
    final java.util.concurrent.Executor val$delegate;
    final com.google.common.util.concurrent.AbstractFuture val$future;

    // ========== МЕТОДЫ ==========

    MoreExecutors$5(java.util.concurrent.Executor arg0, com.google.common.util.concurrent.AbstractFuture arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$5.val$delegate, com.google.common.util.concurrent.MoreExecutors$5.val$future, com.google.common.util.concurrent.MoreExecutors$5.thrownFromDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$5$1.<init>, java.util.concurrent.Executor.execute, com.google.common.util.concurrent.AbstractFuture.setException
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$5.val$delegate, com.google.common.util.concurrent.MoreExecutors$5.thrownFromDelegate, com.google.common.util.concurrent.MoreExecutors$5.val$future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
