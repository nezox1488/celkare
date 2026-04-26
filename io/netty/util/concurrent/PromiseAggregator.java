package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/PromiseAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PromiseAggregator implements io.netty.util.concurrent.GenericFutureListener {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.Promise aggregatePromise;
    private final boolean failPending;
    private java.util.Set pendingPromises;

    // ========== МЕТОДЫ ==========

    public PromiseAggregator(io.netty.util.concurrent.Promise arg0, boolean arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "aggregatePromise"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.concurrent.PromiseAggregator.aggregatePromise, io.netty.util.concurrent.PromiseAggregator.failPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PromiseAggregator(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.PromiseAggregator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.util.concurrent.PromiseAggregator add(io.netty.util.concurrent.Promise[] arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "promises"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.LinkedHashSet.<init>, java.util.Set.add, io.netty.util.concurrent.Promise.addListener и другие...
        // Доступ к полям: io.netty.util.concurrent.PromiseAggregator.pendingPromises
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 60
        // Вызовы методов: io.netty.util.concurrent.Promise.setSuccess, java.util.Set.remove, io.netty.util.concurrent.Future.isSuccess, io.netty.util.concurrent.Future.cause, io.netty.util.concurrent.Promise.setFailure и другие...
        // Доступ к полям: io.netty.util.concurrent.PromiseAggregator.pendingPromises, io.netty.util.concurrent.PromiseAggregator.aggregatePromise, io.netty.util.concurrent.PromiseAggregator.failPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
