package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ByteBufAllocator {

    // ========== ПОЛЯ ==========
    public static final io.netty.buffer.ByteBufAllocator DEFAULT;

    // ========== МЕТОДЫ ==========

    public abstract io.netty.buffer.ByteBuf buffer();

    public abstract io.netty.buffer.ByteBuf buffer(int arg0);

    public abstract io.netty.buffer.ByteBuf buffer(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf ioBuffer();

    public abstract io.netty.buffer.ByteBuf ioBuffer(int arg0);

    public abstract io.netty.buffer.ByteBuf ioBuffer(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf heapBuffer();

    public abstract io.netty.buffer.ByteBuf heapBuffer(int arg0);

    public abstract io.netty.buffer.ByteBuf heapBuffer(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf directBuffer();

    public abstract io.netty.buffer.ByteBuf directBuffer(int arg0);

    public abstract io.netty.buffer.ByteBuf directBuffer(int arg0, int arg1);

    public abstract io.netty.buffer.CompositeByteBuf compositeBuffer();

    public abstract io.netty.buffer.CompositeByteBuf compositeBuffer(int arg0);

    public abstract io.netty.buffer.CompositeByteBuf compositeHeapBuffer();

    public abstract io.netty.buffer.CompositeByteBuf compositeHeapBuffer(int arg0);

    public abstract io.netty.buffer.CompositeByteBuf compositeDirectBuffer();

    public abstract io.netty.buffer.CompositeByteBuf compositeDirectBuffer(int arg0);

    public abstract boolean isDirectBufferPooled();

    public abstract int calculateNewCapacity(int arg0, int arg1);

}
