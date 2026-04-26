package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/Unpooled.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Unpooled {

    // ========== ПОЛЯ ==========
    private static final io.netty.buffer.ByteBufAllocator ALLOC;
    public static final java.nio.ByteOrder BIG_ENDIAN;
    public static final java.nio.ByteOrder LITTLE_ENDIAN;
    public static final io.netty.buffer.ByteBuf EMPTY_BUFFER;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static io.netty.buffer.ByteBuf buffer() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.heapBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf directBuffer() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.directBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf buffer(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.heapBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf directBuffer(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.directBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf buffer(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.heapBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf directBuffer(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.directBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(byte[] arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.<init>
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer, io.netty.buffer.ByteBuf.slice
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.isDirect, java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(long arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.WrappedUnpooledUnsafeDirectByteBuf.<init>
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.slice, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(byte[][] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(io.netty.buffer.ByteBuf[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(java.nio.ByteBuffer[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(int arg0, byte[][] arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer, java.util.ArrayList.<init>, java.util.List.add, java.util.List.isEmpty, io.netty.buffer.CompositeByteBuf.<init> и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(int arg0, io.netty.buffer.ByteBuf[] arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.order, io.netty.buffer.Unpooled.wrappedBuffer, io.netty.buffer.ByteBuf.release, io.netty.buffer.CompositeByteBuf.<init> и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.BIG_ENDIAN, io.netty.buffer.Unpooled.ALLOC, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf wrappedBuffer(int arg0, java.nio.ByteBuffer[] arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.order, io.netty.buffer.Unpooled.wrappedBuffer, java.util.ArrayList.<init>, java.nio.ByteBuffer.remaining и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.BIG_ENDIAN, io.netty.buffer.Unpooled.ALLOC, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.CompositeByteBuf compositeBuffer() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.Unpooled.compositeBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.CompositeByteBuf compositeBuffer(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.<init>
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(byte[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: [B.clone, io.netty.buffer.Unpooled.wrappedBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.System.arraycopy, io.netty.buffer.Unpooled.wrappedBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.get, io.netty.buffer.Unpooled.wrappedBuffer, java.nio.ByteBuffer.order
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(byte[][] arg0) {
        // Байткод инструкций: 97
        // Строковые константы: "The total length of the specif..."
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.Unpooled.copiedBuffer, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy, io.netty.buffer.Unpooled.wrappedBuffer и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(io.netty.buffer.ByteBuf[] arg0) {
        // Байткод инструкций: 118
        // Строковые константы: "The total length of the specif...", "inconsistent byte order"
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.Unpooled.copiedBuffer, io.netty.buffer.ByteBuf.readableBytes, java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.order, java.lang.Object.equals и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(java.nio.ByteBuffer[] arg0) {
        // Байткод инструкций: 117
        // Строковые константы: "The total length of the specif...", "inconsistent byte order"
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.Unpooled.copiedBuffer, java.nio.ByteBuffer.remaining, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.order, java.lang.Object.equals и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "string"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.Unpooled.copiedBuffer, java.nio.CharBuffer.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(java.lang.CharSequence arg0, int arg1, int arg2, java.nio.charset.Charset arg3) {
        // Байткод инструкций: 61
        // Строковые константы: "string"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.nio.CharBuffer.hasArray, java.nio.CharBuffer.array, java.nio.CharBuffer.arrayOffset, java.nio.CharBuffer.position и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(char[] arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "array"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.Unpooled.copiedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copiedBuffer(char[] arg0, int arg1, int arg2, java.nio.charset.Charset arg3) {
        // Байткод инструкций: 20
        // Строковые константы: "array"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.nio.CharBuffer.wrap, io.netty.buffer.Unpooled.copiedBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.ByteBuf copiedBuffer(java.nio.CharBuffer arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBufUtil.encodeString0
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf unmodifiableBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.ByteBuf.order, io.netty.buffer.ReadOnlyByteBuf.<init>, io.netty.buffer.ReadOnlyByteBuf.order
        // Доступ к полям: io.netty.buffer.Unpooled.BIG_ENDIAN, io.netty.buffer.Unpooled.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyInt(int[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyShort(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyShort(short[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeShort
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyShort(int[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeShort
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyMedium(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyMedium(int[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeMedium
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyLong(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyLong(long[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeLong
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyBoolean(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyBoolean(boolean[] arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeBoolean
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyFloat(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyFloat(float[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeFloat
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyDouble(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf copyDouble(double[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.writeDouble
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf unreleasableBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf unmodifiableBuffer(io.netty.buffer.ByteBuf[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.<init>
        // Доступ к полям: io.netty.buffer.Unpooled.ALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Unpooled() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
