package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/AbstractPooledDerivedByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class AbstractPooledDerivedByteBuf extends io.netty.buffer.AbstractReferenceCountedByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.util.Recycler$Handle recyclerHandle;
    private io.netty.buffer.AbstractByteBuf rootParent;
    private io.netty.buffer.ByteBuf parent;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    AbstractPooledDerivedByteBuf(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf.recyclerHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void parent(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf.$assertionsDisabled, io.netty.buffer.AbstractPooledDerivedByteBuf.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.buffer.AbstractByteBuf unwrap() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf.rootParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.buffer.AbstractPooledDerivedByteBuf init(io.netty.buffer.AbstractByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.ByteBuf.retain, io.netty.buffer.AbstractPooledDerivedByteBuf.maxCapacity, io.netty.buffer.AbstractPooledDerivedByteBuf.setIndex0, io.netty.buffer.AbstractPooledDerivedByteBuf.setRefCnt, io.netty.buffer.ByteBuf.release и другие...
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf.parent, io.netty.buffer.AbstractPooledDerivedByteBuf.rootParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void deallocate() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.Recycler$Handle.recycle, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.buffer.AbstractPooledDerivedByteBuf.parent, io.netty.buffer.AbstractPooledDerivedByteBuf.recyclerHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.nio.ByteOrder order() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReadOnly() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.isReadOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isDirect() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.isDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasArray() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.hasArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] array() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasMemoryAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.hasMemoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int nioBufferCount() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.nioBufferCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.readerIndex, io.netty.buffer.AbstractPooledDerivedByteBuf.writerIndex, io.netty.buffer.AbstractPooledDerivedByteBuf.retainedSlice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.ensureAccessible, io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.buffer.ByteBuf duplicate0() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.ensureAccessible, io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap, io.netty.buffer.AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
