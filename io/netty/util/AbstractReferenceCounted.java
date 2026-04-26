package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/AbstractReferenceCounted.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractReferenceCounted implements io.netty.util.ReferenceCounted {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater refCntUpdater;
    private volatile int refCnt;

    // ========== МЕТОДЫ ==========

    public AbstractReferenceCounted() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.AbstractReferenceCounted.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int refCnt() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.AbstractReferenceCounted.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void setRefCnt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.set
        // Доступ к полям: io.netty.util.AbstractReferenceCounted.refCntUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "increment"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositive, io.netty.util.AbstractReferenceCounted.retain0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.ReferenceCounted retain0(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.getAndAdd, io.netty.util.IllegalReferenceCountException.<init>
        // Доступ к полям: io.netty.util.AbstractReferenceCounted.refCntUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.release0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "decrement"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositive, io.netty.util.AbstractReferenceCounted.release0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean release0(int arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.getAndAdd, io.netty.util.AbstractReferenceCounted.deallocate, io.netty.util.IllegalReferenceCountException.<init>
        // Доступ к полям: io.netty.util.AbstractReferenceCounted.refCntUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void deallocate();

}
