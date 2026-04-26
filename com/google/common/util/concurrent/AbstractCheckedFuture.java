package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractCheckedFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractCheckedFuture extends com.google.common.util.concurrent.ForwardingListenableFuture$SimpleForwardingListenableFuture implements com.google.common.util.concurrent.CheckedFuture {

    // ========== МЕТОДЫ ==========

    protected AbstractCheckedFuture(com.google.common.util.concurrent.ListenableFuture arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingListenableFuture$SimpleForwardingListenableFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Exception mapException(java.lang.Exception arg0);

    public java.lang.Object checkedGet() throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.util.concurrent.AbstractCheckedFuture.get, java.lang.Thread.currentThread, java.lang.Thread.interrupt, com.google.common.util.concurrent.AbstractCheckedFuture.mapException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object checkedGet(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException, java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.util.concurrent.AbstractCheckedFuture.get, java.lang.Thread.currentThread, java.lang.Thread.interrupt, com.google.common.util.concurrent.AbstractCheckedFuture.mapException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
