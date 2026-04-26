package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ReadOnlyUnsafeDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReadOnlyUnsafeDirectByteBuf extends io.netty.buffer.ReadOnlyByteBufferBuf {

    // ========== ПОЛЯ ==========
    private final long memoryAddress;

    // ========== МЕТОДЫ ==========

    ReadOnlyUnsafeDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.<init>, io.netty.util.internal.PlatformDependent.directBufferAddress
        // Доступ к полям: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.buffer, io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 77
        // Строковые константы: "dst", "dstIndex: "
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.checkIndex, java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.capacity, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 59
        // Строковые константы: "dst", "dstIndex: %d, length: %d (expe..."
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.checkIndex, java.lang.NullPointerException.<init>, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "dst"
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.checkIndex, java.lang.NullPointerException.<init>, io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.capacity, java.nio.ByteBuffer.remaining, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.checkIndex, io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.alloc, io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.maxCapacity, io.netty.buffer.ByteBufAllocator.directBuffer, io.netty.buffer.ByteBuf.hasMemoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasMemoryAddress() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long memoryAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addr(int arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.buffer.ReadOnlyUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
