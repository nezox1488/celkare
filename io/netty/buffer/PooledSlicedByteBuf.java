package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledSlicedByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PooledSlicedByteBuf extends io.netty.buffer.AbstractPooledDerivedByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;
    int adjustment;

    // ========== МЕТОДЫ ==========

    static io.netty.buffer.PooledSlicedByteBuf newInstance(io.netty.buffer.AbstractByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.checkSliceOutOfBounds, io.netty.buffer.PooledSlicedByteBuf.newInstance0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.PooledSlicedByteBuf newInstance0(io.netty.buffer.AbstractByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.Recycler.get, io.netty.buffer.PooledSlicedByteBuf.init, io.netty.buffer.PooledSlicedByteBuf.discardMarks
        // Доступ к полям: io.netty.buffer.PooledSlicedByteBuf.RECYCLER, io.netty.buffer.PooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PooledSlicedByteBuf(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int capacity() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.maxCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "sliced buffer"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.arrayOffset, io.netty.buffer.PooledSlicedByteBuf.idx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long memoryAddress() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.memoryAddress
        // Доступ к полям: io.netty.buffer.PooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.nioBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractPooledDerivedByteBuf.slice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.PooledSlicedByteBuf.newInstance0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.duplicate0, io.netty.buffer.PooledSlicedByteBuf.readerIndex, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.PooledSlicedByteBuf.writerIndex, io.netty.buffer.ByteBuf.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.readerIndex, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.PooledSlicedByteBuf.writerIndex, io.netty.buffer.PooledDuplicatedByteBuf.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShortLE(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntLE(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLongLE(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf._setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.forEachByte
        // Доступ к полям: io.netty.buffer.PooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.checkIndex0, io.netty.buffer.PooledSlicedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.idx, io.netty.buffer.AbstractByteBuf.forEachByteDesc
        // Доступ к полям: io.netty.buffer.PooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int idx(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.buffer.PooledSlicedByteBuf.adjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    PooledSlicedByteBuf(io.netty.util.Recycler$Handle arg0, io.netty.buffer.PooledSlicedByteBuf$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledSlicedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
