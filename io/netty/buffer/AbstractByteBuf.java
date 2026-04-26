package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/AbstractByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractByteBuf extends io.netty.buffer.ByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.lang.String PROP_MODE = "io.netty.buffer.bytebuf.checkAccessible";
    private static final boolean checkAccessible;
    static final io.netty.util.ResourceLeakDetector leakDetector;
    int readerIndex;
    int writerIndex;
    private int markedReaderIndex;
    private int markedWriterIndex;
    private int maxCapacity;

    // ========== МЕТОДЫ ==========

    protected AbstractByteBuf(int arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "maxCapacity: ", " (expected: >= 0)"
        // Вызовы методов: io.netty.buffer.ByteBuf.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.maxCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isReadOnly() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf asReadOnly() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.isReadOnly, io.netty.buffer.Unpooled.unmodifiableBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int maxCapacity() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.maxCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void maxCapacity(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.maxCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int readerIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf readerIndex(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "readerIndex: %d (expected: 0 <..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int writerIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf writerIndex(int arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "writerIndex: %d (expected: rea..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.capacity, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setIndex(int arg0, int arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "readerIndex: %d, writerIndex: ..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.capacity, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>, io.netty.buffer.AbstractByteBuf.setIndex0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf clear() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReadable() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReadable(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWritable() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.capacity
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWritable(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.capacity
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int readableBytes() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writableBytes() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.capacity
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxWritableBytes() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.maxCapacity
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf markReaderIndex() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.markedReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf resetReaderIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readerIndex
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.markedReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf markWriterIndex() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.markedWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf resetWriterIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.writerIndex
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.markedWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf discardReadBytes() {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.AbstractByteBuf.setBytes, io.netty.buffer.AbstractByteBuf.adjustMarkers и другие...
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf discardSomeReadBytes() {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.AbstractByteBuf.adjustMarkers, io.netty.buffer.AbstractByteBuf.capacity, io.netty.buffer.AbstractByteBuf.setBytes и другие...
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void adjustMarkers(int arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.markedReaderIndex, io.netty.buffer.AbstractByteBuf.markedWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf ensureWritable(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "minWritableBytes: %d (expected..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>, io.netty.buffer.AbstractByteBuf.ensureWritable0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void ensureWritable0(int arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "writerIndex(%d) + minWritableB..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.AbstractByteBuf.writableBytes, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init> и другие...
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.maxCapacity, io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int ensureWritable(int arg0, boolean arg1) {
        // Байткод инструкций: 67
        // Строковые константы: "minWritableBytes: %d (expected..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>, io.netty.buffer.AbstractByteBuf.writableBytes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf order(java.nio.ByteOrder arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "endianness"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.AbstractByteBuf.order, io.netty.buffer.AbstractByteBuf.newSwappedByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.SwappedByteBuf newSwappedByteBuf() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.SwappedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract byte _getByte(int arg0);

    public boolean getBoolean(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getUnsignedByte(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract short _getShort(int arg0);

    public short getShortLE(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract short _getShortLE(int arg0);

    public int getUnsignedShort(int arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 65535
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedShortLE(int arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 65535
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int _getUnsignedMedium(int arg0);

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int _getUnsignedMediumLE(int arg0);

    public int getMedium(int arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 8388608, -16777216
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMediumLE(int arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 8388608, -16777216
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int _getInt(int arg0);

    public int getIntLE(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int _getIntLE(int arg0);

    public long getUnsignedInt(int arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 4294967295
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getUnsignedIntLE(int arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 4294967295
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected abstract long _getLong(int arg0);

    public long getLongLE(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected abstract long _getLongLE(int arg0);

    public char getChar(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public float getFloat(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getInt, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double getDouble(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.ByteBuf.writableBytes, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence getCharSequence(int arg0, int arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence readCharSequence(int arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.getCharSequence
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setByte(int arg0, int arg1);

    public io.netty.buffer.ByteBuf setBoolean(int arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setShort(int arg0, int arg1);

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setShortLE(int arg0, int arg1);

    public io.netty.buffer.ByteBuf setChar(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setMedium(int arg0, int arg1);

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setMediumLE(int arg0, int arg1);

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setInt(int arg0, int arg1);

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setIntLE(int arg0, int arg1);

    public io.netty.buffer.ByteBuf setFloat(int arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Float.floatToRawIntBits, io.netty.buffer.AbstractByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setLong(int arg0, long arg1);

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void _setLongLE(int arg0, long arg1);

    public io.netty.buffer.ByteBuf setDouble(int arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, io.netty.buffer.AbstractByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.AbstractByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 57
        // Строковые константы: "src", "length(%d) exceeds src.readabl..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.readableBytes, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 79
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf._setLong, io.netty.buffer.AbstractByteBuf._setInt, io.netty.buffer.AbstractByteBuf._setByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setCharSequence(int arg0, java.lang.CharSequence arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.setCharSequence0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setCharSequence0(int arg0, java.lang.CharSequence arg1, java.nio.charset.Charset arg2, boolean arg3) {
        // Байткод инструкций: 86
        // Вызовы методов: java.nio.charset.Charset.equals, io.netty.buffer.ByteBufUtil.utf8MaxBytes, io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf.checkIndex0, io.netty.buffer.AbstractByteBuf.checkIndex и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8, io.netty.util.CharsetUtil.US_ASCII, io.netty.util.CharsetUtil.ISO_8859_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte readByte() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getByte
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean readBoolean() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short readUnsignedByte() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short readShort() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getShort
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short readShortLE() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getShortLE
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShort() {
        // Байткод инструкций: 5
        // Числовые константы: 65535
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShortLE() {
        // Байткод инструкций: 5
        // Числовые константы: 65535
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readMedium() {
        // Байткод инструкций: 14
        // Числовые константы: 8388608, -16777216
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readMediumLE() {
        // Байткод инструкций: 14
        // Числовые константы: 8388608, -16777216
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedMedium() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getUnsignedMedium
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedMediumLE() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getUnsignedMediumLE
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readInt() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getInt
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readIntLE() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getIntLE
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long readUnsignedInt() {
        // Байткод инструкций: 6
        // Числовые константы: 4294967295
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readUnsignedIntLE() {
        // Байткод инструкций: 6
        // Числовые константы: 4294967295
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readLong() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getLong
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readLongLE() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes0, io.netty.buffer.AbstractByteBuf._getLongLE
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public char readChar() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public float readFloat() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readInt, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double readDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public io.netty.buffer.ByteBuf readBytes(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.buffer.AbstractByteBuf.maxCapacity, io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readSlice(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.slice
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readRetainedSlice(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.retainedSlice
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.writableBytes, io.netty.buffer.AbstractByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "length(%d) exceeds dst.writabl..."
        // Вызовы методов: io.netty.buffer.ByteBuf.writableBytes, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>, io.netty.buffer.ByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf readBytes(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf skipBytes(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBoolean(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeByte(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setByte
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeShort(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setShort
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeShortLE(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setShortLE
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeMedium(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setMedium
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeMediumLE(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setMediumLE
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeInt(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setInt
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeIntLE(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setIntLE
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeLong(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setLong
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeLongLE(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf._setLongLE
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeChar(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeFloat(float arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Float.floatToRawIntBits, io.netty.buffer.AbstractByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeDouble(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, io.netty.buffer.AbstractByteBuf.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable, io.netty.buffer.AbstractByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(byte[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.AbstractByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "length(%d) exceeds src.readabl..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>, io.netty.buffer.ByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable, io.netty.buffer.AbstractByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.AbstractByteBuf.ensureWritable0, io.netty.buffer.AbstractByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int writeBytes(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable, io.netty.buffer.AbstractByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeBytes(java.nio.channels.ScatteringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable, io.netty.buffer.AbstractByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable, io.netty.buffer.AbstractByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf writeZero(int arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable, io.netty.buffer.AbstractByteBuf.checkIndex0, io.netty.buffer.AbstractByteBuf._setLong, io.netty.buffer.AbstractByteBuf._setInt, io.netty.buffer.AbstractByteBuf._setByte и другие...
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int writeCharSequence(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.setCharSequence0
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf copy() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readableBytes, io.netty.buffer.AbstractByteBuf.copy
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.UnpooledDuplicatedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.duplicate, io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readableBytes, io.netty.buffer.AbstractByteBuf.slice
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.slice, io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.UnpooledSlicedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.slice, io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readableBytes, io.netty.buffer.AbstractByteBuf.nioBuffer
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readableBytes, io.netty.buffer.AbstractByteBuf.nioBuffers
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readableBytes, io.netty.buffer.AbstractByteBuf.toString
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(int arg0, int arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil.decodeString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(byte arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.readableBytes, io.netty.buffer.AbstractByteBuf.bytesBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(int arg0, byte arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkReadableBytes, io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.bytesBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(io.netty.util.ByteProcessor arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.AbstractByteBuf.forEachByteAsc0, io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf.forEachByteAsc0, io.netty.util.internal.PlatformDependent.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int forEachByteAsc0(int arg0, int arg1, io.netty.util.ByteProcessor arg2) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.AbstractByteBuf._getByte, io.netty.util.ByteProcessor.process
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(io.netty.util.ByteProcessor arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.AbstractByteBuf.forEachByteDesc0, io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf.forEachByteDesc0, io.netty.util.internal.PlatformDependent.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int forEachByteDesc0(int arg0, int arg1, io.netty.util.ByteProcessor arg2) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.AbstractByteBuf._getByte, io.netty.util.ByteProcessor.process
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBufUtil.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.ByteBufUtil.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBufUtil.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 67
        // Строковые константы: "(freed)", "(ridx: ", ", widx: " и еще 2
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.refCnt, java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractByteBuf.maxCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void checkIndex(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void checkIndex(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.AbstractByteBuf.checkIndex0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void checkIndex0(int arg0, int arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "index: %d, length: %d (expecte..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.capacity, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void checkSrcIndex(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 34
        // Строковые константы: "srcIndex: %d, length: %d (expe..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void checkDstIndex(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 34
        // Строковые константы: "dstIndex: %d, length: %d (expe..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void checkReadableBytes(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "minimumReadableBytes: ", " (expected: >= 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.buffer.AbstractByteBuf.checkReadableBytes0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void checkNewCapacity(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "newCapacity: ", " (expected: 0-"
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, io.netty.buffer.AbstractByteBuf.maxCapacity, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkReadableBytes0(int arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "readerIndex(%d) + length(%d) e..."
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureAccessible, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void ensureAccessible() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.refCnt, io.netty.util.IllegalReferenceCountException.<init>
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.checkAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setIndex0(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.readerIndex, io.netty.buffer.AbstractByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void discardMarks() {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.markedWriterIndex, io.netty.buffer.AbstractByteBuf.markedReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
