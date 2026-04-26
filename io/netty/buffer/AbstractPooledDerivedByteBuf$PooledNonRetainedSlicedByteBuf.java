package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf extends io.netty.buffer.UnpooledSlicedByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.util.ReferenceCounted referenceCountDelegate;

    // ========== МЕТОДЫ ==========

    AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf(io.netty.util.ReferenceCounted arg0, io.netty.buffer.AbstractByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.UnpooledSlicedByteBuf.<init>
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int refCnt0() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ReferenceCounted.refCnt
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    io.netty.buffer.ByteBuf retain0() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.ReferenceCounted.retain
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.buffer.ByteBuf retain0(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.ReferenceCounted.retain
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.buffer.ByteBuf touch0() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.ReferenceCounted.touch
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.buffer.ByteBuf touch0(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.ReferenceCounted.touch
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean release0() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ReferenceCounted.release
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean release0(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.ReferenceCounted.release
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.ensureAccessible, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.unwrap, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf.<init>, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.readerIndex, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.idx
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.unwrap, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.readerIndex, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.idx, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.writerIndex, io.netty.buffer.PooledDuplicatedByteBuf.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.checkIndex, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.unwrap, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.idx, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.<init>
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.referenceCountDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.capacity, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.retainedSlice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.unwrap, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.idx, io.netty.buffer.PooledSlicedByteBuf.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
