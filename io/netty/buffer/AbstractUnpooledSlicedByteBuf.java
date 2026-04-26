package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/AbstractUnpooledSlicedByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class AbstractUnpooledSlicedByteBuf extends io.netty.buffer.AbstractDerivedByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf buffer;
    private final int adjustment;

    // ========== МЕТОДЫ ==========

    AbstractUnpooledSlicedByteBuf(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.buffer.AbstractDerivedByteBuf.<init>, io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkSliceOutOfBounds, io.netty.buffer.ByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.initLength, io.netty.buffer.AbstractUnpooledSlicedByteBuf.writerIndex и другие...
        // Доступ к полям: io.netty.buffer.AbstractUnpooledSlicedByteBuf.buffer, io.netty.buffer.AbstractUnpooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initLength(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int length() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.AbstractUnpooledSlicedByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteOrder order() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirect() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.isDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "sliced buffer"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasArray() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.hasArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] array() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasMemoryAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.hasMemoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long memoryAddress() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.memoryAddress
        // Доступ к полям: io.netty.buffer.AbstractUnpooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShortLE(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntLE(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLongLE(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.duplicate, io.netty.buffer.AbstractUnpooledSlicedByteBuf.readerIndex, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.AbstractUnpooledSlicedByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.slice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence getCharSequence(int arg0, int arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getCharSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.ByteBuf.nioBufferCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.nioBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.forEachByte
        // Доступ к полям: io.netty.buffer.AbstractUnpooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkIndex0, io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractUnpooledSlicedByteBuf.idx, io.netty.buffer.ByteBuf.forEachByteDesc
        // Доступ к полям: io.netty.buffer.AbstractUnpooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final int idx(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.buffer.AbstractUnpooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void checkSliceOutOfBounds(int arg0, int arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 28
        // Строковые константы: ".slice(", ", "
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
