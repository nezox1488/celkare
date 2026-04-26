package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ReadOnlyByteBufferBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ReadOnlyByteBufferBuf extends io.netty.buffer.AbstractReferenceCountedByteBuf {

    // ========== ПОЛЯ ==========
    protected final java.nio.ByteBuffer buffer;
    private final io.netty.buffer.ByteBufAllocator allocator;
    private java.nio.ByteBuffer tmpNioBuf;

    // ========== МЕТОДЫ ==========

    ReadOnlyByteBufferBuf(io.netty.buffer.ByteBufAllocator arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "must be a readonly buffer: "
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, java.nio.ByteBuffer.isReadOnly, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.allocator, java.nio.ByteOrder.BIG_ENDIAN, io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void deallocate() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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

    public io.netty.buffer.ByteBuf ensureWritable(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int ensureWritable(int arg0, boolean arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.get
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.getShort
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShortLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.getShort, io.netty.buffer.ByteBufUtil.swapShort
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.getInt
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.getInt, io.netty.buffer.ByteBufUtil.swapInt
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.getLong
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLongLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf._getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.getLong, io.netty.buffer.ByteBufUtil.swapLong
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.ReadOnlyByteBufferBuf.checkDstIndex, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 61
        // Строковые константы: "dstIndex: %d, length: %d (expe..."
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.checkDstIndex, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>, io.netty.buffer.ReadOnlyByteBufferBuf.internalNioBuffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "dst"
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.checkIndex, java.lang.NullPointerException.<init>, io.netty.buffer.ReadOnlyByteBufferBuf.capacity, java.nio.ByteBuffer.remaining, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int capacity() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.maxCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteOrder order() {
        // Байткод инструкций: 2
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReadOnly() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ByteBuffer.isReadOnly
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDirect() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ByteBuffer.isDirect
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset, java.io.OutputStream.write
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final java.nio.ByteBuffer internalNioBuffer() {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.duplicate
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.tmpNioBuf, io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "Too many bytes to read - Need "
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.position, java.nio.Buffer.limit
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ReadOnlyByteBufferBuf.ensureAccessible, io.netty.buffer.ReadOnlyByteBufferBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasArray() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ByteBuffer.hasArray
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] array() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ByteBuffer.array
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ByteBuffer.arrayOffset
        // Доступ к полям: io.netty.buffer.ReadOnlyByteBufferBuf.buffer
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

}
