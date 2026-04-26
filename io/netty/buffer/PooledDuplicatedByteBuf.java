package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledDuplicatedByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PooledDuplicatedByteBuf extends io.netty.buffer.AbstractPooledDerivedByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;

    // ========== МЕТОДЫ ==========

    static io.netty.buffer.PooledDuplicatedByteBuf newInstance(io.netty.buffer.AbstractByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.Recycler.get, io.netty.buffer.AbstractByteBuf.maxCapacity, io.netty.buffer.PooledDuplicatedByteBuf.init, io.netty.buffer.PooledDuplicatedByteBuf.markReaderIndex, io.netty.buffer.PooledDuplicatedByteBuf.markWriterIndex
        // Доступ к полям: io.netty.buffer.PooledDuplicatedByteBuf.RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PooledDuplicatedByteBuf(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractPooledDerivedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int capacity() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.arrayOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long memoryAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.nioBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.PooledSlicedByteBuf.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.duplicate0, io.netty.buffer.PooledDuplicatedByteBuf.readerIndex, io.netty.buffer.PooledDuplicatedByteBuf.writerIndex, io.netty.buffer.ByteBuf.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.PooledDuplicatedByteBuf.readerIndex, io.netty.buffer.PooledDuplicatedByteBuf.writerIndex, io.netty.buffer.PooledDuplicatedByteBuf.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLongLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf._setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.forEachByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.unwrap, io.netty.buffer.AbstractByteBuf.forEachByteDesc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    PooledDuplicatedByteBuf(io.netty.util.Recycler$Handle arg0, io.netty.buffer.PooledDuplicatedByteBuf$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledDuplicatedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
