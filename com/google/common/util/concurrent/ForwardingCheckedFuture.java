package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ForwardingCheckedFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingCheckedFuture extends com.google.common.util.concurrent.ForwardingListenableFuture implements com.google.common.util.concurrent.CheckedFuture {

    // ========== МЕТОДЫ ==========

    public ForwardingCheckedFuture() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingListenableFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object checkedGet() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ForwardingCheckedFuture.delegate, com.google.common.util.concurrent.CheckedFuture.checkedGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object checkedGet(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException, java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingCheckedFuture.delegate, com.google.common.util.concurrent.CheckedFuture.checkedGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.google.common.util.concurrent.CheckedFuture delegate();

    protected com.google.common.util.concurrent.ListenableFuture delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingCheckedFuture.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.concurrent.Future delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingCheckedFuture.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingCheckedFuture.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
