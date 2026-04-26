package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class PooledByteBuf extends io.netty.buffer.AbstractReferenceCountedByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.util.Recycler$Handle recyclerHandle;
    protected io.netty.buffer.PoolChunk chunk;
    protected long handle;
    protected java.lang.Object memory;
    protected int offset;
    protected int length;
    int maxLength;
    io.netty.buffer.PoolThreadCache cache;
    private java.nio.ByteBuffer tmpNioBuf;
    private io.netty.buffer.ByteBufAllocator allocator;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected PooledByteBuf(io.netty.util.Recycler$Handle arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBuf.recyclerHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void init(io.netty.buffer.PoolChunk arg0, long arg1, int arg2, int arg3, int arg4, io.netty.buffer.PoolThreadCache arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledByteBuf.init0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initUnpooled(io.netty.buffer.PoolChunk arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledByteBuf.init0
        // Доступ к полям: io.netty.buffer.PoolChunk.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init0(io.netty.buffer.PoolChunk arg0, long arg1, int arg2, int arg3, int arg4, io.netty.buffer.PoolThreadCache arg5) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: io.netty.buffer.PooledByteBuf.$assertionsDisabled, io.netty.buffer.PooledByteBuf.chunk, io.netty.buffer.PoolChunk.memory, io.netty.buffer.PooledByteBuf.memory, io.netty.buffer.PoolChunk.arena
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void reuse(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PooledByteBuf.maxCapacity, io.netty.buffer.PooledByteBuf.setRefCnt, io.netty.buffer.PooledByteBuf.setIndex0, io.netty.buffer.PooledByteBuf.discardMarks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int capacity() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBuf.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: io.netty.buffer.PooledByteBuf.checkNewCapacity, io.netty.buffer.PooledByteBuf.readerIndex, java.lang.Math.min, io.netty.buffer.PooledByteBuf.writerIndex, io.netty.buffer.PooledByteBuf.setIndex и другие...
        // Доступ к полям: io.netty.buffer.PooledByteBuf.chunk, io.netty.buffer.PoolChunk.unpooled, io.netty.buffer.PooledByteBuf.length, io.netty.buffer.PooledByteBuf.maxLength, io.netty.buffer.PoolChunk.arena
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PooledByteBuf.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.nio.ByteOrder order() {
        // Байткод инструкций: 2
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledByteBuf.readerIndex, io.netty.buffer.PooledByteBuf.writerIndex, io.netty.buffer.PooledDuplicatedByteBuf.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledByteBuf.readerIndex, io.netty.buffer.PooledByteBuf.writerIndex, io.netty.buffer.PooledByteBuf.retainedSlice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.nio.ByteBuffer internalNioBuffer() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PooledByteBuf.newInternalNioBuffer
        // Доступ к полям: io.netty.buffer.PooledByteBuf.tmpNioBuf, io.netty.buffer.PooledByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.nio.ByteBuffer newInternalNioBuffer(java.lang.Object arg0);

    protected final void deallocate() {
        // Байткод инструкций: 35
        // Числовые константы: -1
        // Вызовы методов: io.netty.buffer.PoolArena.free, io.netty.buffer.PooledByteBuf.recycle
        // Доступ к полям: io.netty.buffer.PooledByteBuf.handle, io.netty.buffer.PooledByteBuf.memory, io.netty.buffer.PooledByteBuf.tmpNioBuf, io.netty.buffer.PooledByteBuf.chunk, io.netty.buffer.PoolChunk.arena
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recycle() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.Recycler$Handle.recycle
        // Доступ к полям: io.netty.buffer.PooledByteBuf.recyclerHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int idx(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.buffer.PooledByteBuf.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
