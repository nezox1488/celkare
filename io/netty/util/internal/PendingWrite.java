package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/PendingWrite.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PendingWrite {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;
    private final io.netty.util.Recycler$Handle handle;
    private java.lang.Object msg;
    private io.netty.util.concurrent.Promise promise;

    // ========== МЕТОДЫ ==========

    public static io.netty.util.internal.PendingWrite newInstance(java.lang.Object arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.Recycler.get
        // Доступ к полям: io.netty.util.internal.PendingWrite.RECYCLER, io.netty.util.internal.PendingWrite.msg, io.netty.util.internal.PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PendingWrite(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.internal.PendingWrite.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean recycle() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.Recycler$Handle.recycle
        // Доступ к полям: io.netty.util.internal.PendingWrite.msg, io.netty.util.internal.PendingWrite.promise, io.netty.util.internal.PendingWrite.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean failAndRecycle(java.lang.Throwable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.ReferenceCountUtil.release, io.netty.util.concurrent.Promise.setFailure, io.netty.util.internal.PendingWrite.recycle
        // Доступ к полям: io.netty.util.internal.PendingWrite.msg, io.netty.util.internal.PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean successAndRecycle() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.Promise.setSuccess, io.netty.util.internal.PendingWrite.recycle
        // Доступ к полям: io.netty.util.internal.PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object msg() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.PendingWrite.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise promise() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise recycleAndGet() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.PendingWrite.recycle
        // Доступ к полям: io.netty.util.internal.PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PendingWrite(io.netty.util.Recycler$Handle arg0, io.netty.util.internal.PendingWrite$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PendingWrite.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
