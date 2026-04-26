package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/PromiseCombiner.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PromiseCombiner {

    // ========== ПОЛЯ ==========
    private int expectedCount;
    private int doneCount;
    private boolean doneAdding;
    private io.netty.util.concurrent.Promise aggregatePromise;
    private java.lang.Throwable cause;
    private final io.netty.util.concurrent.GenericFutureListener listener;

    // ========== МЕТОДЫ ==========

    public PromiseCombiner() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.concurrent.PromiseCombiner$1.<init>
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.PromiseCombiner.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(io.netty.util.concurrent.Future arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.concurrent.PromiseCombiner.checkAddAllowed, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.expectedCount, io.netty.util.concurrent.PromiseCombiner.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(io.netty.util.concurrent.Promise[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.PromiseCombiner.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(io.netty.util.concurrent.Future[] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.concurrent.PromiseCombiner.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Already finished", "aggregatePromise"
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.PromiseCombiner.tryPromise
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.doneAdding, io.netty.util.concurrent.PromiseCombiner.aggregatePromise, io.netty.util.concurrent.PromiseCombiner.doneCount, io.netty.util.concurrent.PromiseCombiner.expectedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean tryPromise() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.concurrent.Promise.trySuccess, io.netty.util.concurrent.Promise.tryFailure
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.cause, io.netty.util.concurrent.PromiseCombiner.aggregatePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void checkAddAllowed() {
        // Байткод инструкций: 10
        // Строковые константы: "Adding promises is not allowed..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.doneAdding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$004(io.netty.util.concurrent.PromiseCombiner arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.doneCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.Throwable access$100(io.netty.util.concurrent.PromiseCombiner arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Throwable access$102(io.netty.util.concurrent.PromiseCombiner arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(io.netty.util.concurrent.PromiseCombiner arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.doneCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(io.netty.util.concurrent.PromiseCombiner arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.expectedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$300(io.netty.util.concurrent.PromiseCombiner arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.PromiseCombiner.doneAdding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$400(io.netty.util.concurrent.PromiseCombiner arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.PromiseCombiner.tryPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
