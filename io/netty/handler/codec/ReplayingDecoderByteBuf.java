package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/ReplayingDecoderByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReplayingDecoderByteBuf extends io.netty.buffer.ByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Signal REPLAY;
    private io.netty.buffer.ByteBuf buffer;
    private boolean terminated;
    private io.netty.buffer.SwappedByteBuf swapped;
    static final io.netty.handler.codec.ReplayingDecoderByteBuf EMPTY_BUFFER;

    // ========== МЕТОДЫ ==========

    ReplayingDecoderByteBuf() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ReplayingDecoderByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.<init>, io.netty.handler.codec.ReplayingDecoderByteBuf.setCumulation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setCumulation(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void terminate() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.terminated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int capacity() {
        // Байткод инструкций: 10
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.terminated, io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int maxCapacity() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.alloc
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReadOnly() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf asReadOnly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.Unpooled.unmodifiableBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirect() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.isDirect
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasArray() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] array() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasMemoryAddress() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long memoryAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf clear() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf copy() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.copy
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf discardReadBytes() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf ensureWritable(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int ensureWritable(int arg0, boolean arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBoolean(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getBoolean
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getByte
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getUnsignedByte(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getUnsignedByte
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getInt
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntLE(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getIntLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getUnsignedInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getUnsignedInt
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getUnsignedIntLE(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getUnsignedIntLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getLong
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLongLE(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getLongLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getMedium(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getMedium
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMediumLE(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getMediumLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getUnsignedMedium
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getUnsignedMediumLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getShort
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShortLE(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getShortLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedShort(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getUnsignedShort
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedShortLE(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getUnsignedShortLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char getChar(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getChar
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public float getFloat(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getFloat
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double getDouble(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getDouble
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.CharSequence getCharSequence(int arg0, int arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.getCharSequence
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Math.max, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.indexOf
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer, io.netty.handler.codec.ReplayingDecoderByteBuf.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(byte arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.bytesBefore
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer, io.netty.handler.codec.ReplayingDecoderByteBuf.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(int arg0, byte arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.ReplayingDecoderByteBuf.bytesBefore
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.bytesBefore
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer, io.netty.handler.codec.ReplayingDecoderByteBuf.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(io.netty.util.ByteProcessor arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.forEachByte
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer, io.netty.handler.codec.ReplayingDecoderByteBuf.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.forEachByte
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer, io.netty.handler.codec.ReplayingDecoderByteBuf.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(io.netty.util.ByteProcessor arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.forEachByteDesc, io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.terminated, io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.forEachByteDesc
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer, io.netty.handler.codec.ReplayingDecoderByteBuf.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf markReaderIndex() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.markReaderIndex
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf markWriterIndex() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteOrder order() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.order
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf order(java.nio.ByteOrder arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "endianness"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.codec.ReplayingDecoderByteBuf.order, io.netty.buffer.SwappedByteBuf.<init>
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.swapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReadable() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.terminated, io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReadable(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.terminated, io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int readableBytes() {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.terminated, io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean readBoolean() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readBoolean
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte readByte() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readByte
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short readUnsignedByte() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readUnsignedByte
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.writableBytes, io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf readBytes(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readSlice(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readSlice
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readRetainedSlice(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readRetainedSlice
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.io.OutputStream arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int readerIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf readerIndex(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int readInt() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readInt
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readIntLE() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readIntLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long readUnsignedInt() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readUnsignedInt
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readUnsignedIntLE() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readUnsignedIntLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readLong() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readLong
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readLongLE() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readLongLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int readMedium() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readMedium
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readMediumLE() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readMediumLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedMedium() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readUnsignedMedium
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedMediumLE() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readUnsignedMediumLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short readShort() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readShort
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short readShortLE() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readShortLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShort() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readUnsignedShort
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShortLE() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readUnsignedShortLE
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char readChar() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readChar
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public float readFloat() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readFloat
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double readDouble() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readDouble
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.CharSequence readCharSequence(int arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.readCharSequence
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf resetReaderIndex() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.resetReaderIndex
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf resetWriterIndex() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBoolean(int arg0, boolean arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf setIndex(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setChar(int arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setFloat(int arg0, float arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setDouble(int arg0, double arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf skipBytes(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkReadableBytes, io.netty.buffer.ByteBuf.skipBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.slice
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.slice
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.nioBufferCount
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.ByteBuffer nioBuffer() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.nioBuffer
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.nioBuffers
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.internalNioBuffer
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(int arg0, int arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.checkIndex, io.netty.buffer.ByteBuf.toString
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "ridx=", ", widx="
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.ReplayingDecoderByteBuf.readerIndex, io.netty.handler.codec.ReplayingDecoderByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWritable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWritable(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int writableBytes() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxWritableBytes() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf writeBoolean(boolean arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeByte(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(byte[] arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int writeBytes(java.io.InputStream arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeBytes(java.nio.channels.ScatteringByteChannel arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf writeInt(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeIntLE(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeLong(long arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeLongLE(long arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeMedium(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeMediumLE(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeZero(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int writerIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf writerIndex(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeShort(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeShortLE(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeChar(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeFloat(float arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeDouble(double arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setCharSequence(int arg0, java.lang.CharSequence arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeCharSequence(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void checkIndex(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer, io.netty.handler.codec.ReplayingDecoderByteBuf.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkReadableBytes(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer, io.netty.handler.codec.ReplayingDecoderByteBuf.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf discardSomeReadBytes() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.refCnt
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf retain() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retain(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoderByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.UnsupportedOperationException reject() {
        // Байткод инструкций: 5
        // Строковые константы: "not a replayable operation"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
