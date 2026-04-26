package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ImmediateFuture$ImmediateFailedCheckedFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ImmediateFuture$ImmediateFailedCheckedFuture extends com.google.common.util.concurrent.ImmediateFuture implements com.google.common.util.concurrent.CheckedFuture {

    // ========== ПОЛЯ ==========
    private final java.lang.Exception thrown;

    // ========== МЕТОДЫ ==========

    ImmediateFuture$ImmediateFailedCheckedFuture(java.lang.Exception arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ImmediateFuture.<init>
        // Доступ к полям: com.google.common.util.concurrent.ImmediateFuture$ImmediateFailedCheckedFuture.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get() throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ExecutionException.<init>
        // Доступ к полям: com.google.common.util.concurrent.ImmediateFuture$ImmediateFailedCheckedFuture.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object checkedGet() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.ImmediateFuture$ImmediateFailedCheckedFuture.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object checkedGet(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.ImmediateFuture$ImmediateFailedCheckedFuture.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
