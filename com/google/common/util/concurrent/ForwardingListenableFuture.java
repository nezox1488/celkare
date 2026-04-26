package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ForwardingListenableFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingListenableFuture extends com.google.common.util.concurrent.ForwardingFuture implements com.google.common.util.concurrent.ListenableFuture {

    // ========== МЕТОДЫ ==========

    protected ForwardingListenableFuture() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingFuture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.google.common.util.concurrent.ListenableFuture delegate();

    public void addListener(java.lang.Runnable arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ForwardingListenableFuture.delegate, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.Future delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingListenableFuture.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.ForwardingListenableFuture.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
