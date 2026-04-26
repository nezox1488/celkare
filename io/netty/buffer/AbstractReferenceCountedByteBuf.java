package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/AbstractReferenceCountedByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractReferenceCountedByteBuf extends io.netty.buffer.AbstractByteBuf {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater refCntUpdater;
    private volatile int refCnt;

    // ========== МЕТОДЫ ==========

    protected AbstractReferenceCountedByteBuf(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.<init>, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.set
        // Доступ к полям: io.netty.buffer.AbstractReferenceCountedByteBuf.refCntUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int refCnt() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.AbstractReferenceCountedByteBuf.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void setRefCnt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.set
        // Доступ к полям: io.netty.buffer.AbstractReferenceCountedByteBuf.refCntUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf retain() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.retain0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retain(int arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "increment"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositive, io.netty.buffer.AbstractReferenceCountedByteBuf.retain0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.ByteBuf retain0(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.getAndAdd, io.netty.util.IllegalReferenceCountException.<init>
        // Доступ к полям: io.netty.buffer.AbstractReferenceCountedByteBuf.refCntUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.release0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "decrement"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositive, io.netty.buffer.AbstractReferenceCountedByteBuf.release0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean release0(int arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.getAndAdd, io.netty.buffer.AbstractReferenceCountedByteBuf.deallocate, io.netty.util.IllegalReferenceCountException.<init>
        // Доступ к полям: io.netty.buffer.AbstractReferenceCountedByteBuf.refCntUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void deallocate();

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
