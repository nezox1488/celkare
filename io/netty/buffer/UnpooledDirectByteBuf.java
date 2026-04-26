package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/UnpooledDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class UnpooledDirectByteBuf extends io.netty.buffer.AbstractReferenceCountedByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBufAllocator alloc;
    private java.nio.ByteBuffer buffer;
    private java.nio.ByteBuffer tmpNioBuf;
    private int capacity;
    private boolean doNotFree;

    // ========== МЕТОДЫ ==========

    public UnpooledDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2) {
        // Байткод инструкций: 71
        // Строковые константы: "alloc", "initialCapacity: ", "maxCapacity: " и еще 1
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected UnpooledDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "alloc", "initialBuffer", "initialBuffer is not a direct ..." и еще 2
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, java.lang.NullPointerException.<init>, java.nio.ByteBuffer.isDirect, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.isReadOnly и другие...
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.alloc, io.netty.buffer.UnpooledDirectByteBuf.doNotFree, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.nio.ByteBuffer allocateDirect(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.nio.ByteBuffer.allocateDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void freeDirect(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent.freeDirectBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setByteBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.freeDirect, java.nio.ByteBuffer.remaining
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer, io.netty.buffer.UnpooledDirectByteBuf.doNotFree, io.netty.buffer.UnpooledDirectByteBuf.tmpNioBuf, io.netty.buffer.UnpooledDirectByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDirect() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int capacity() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkNewCapacity, io.netty.buffer.UnpooledDirectByteBuf.readerIndex, io.netty.buffer.UnpooledDirectByteBuf.writerIndex, io.netty.buffer.UnpooledDirectByteBuf.allocateDirect, java.nio.ByteBuffer.position и другие...
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.capacity, io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.alloc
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

    public boolean hasArray() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] array() {
        // Байткод инструкций: 5
        // Строковые константы: "direct buffer"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 5
        // Строковые константы: "direct buffer"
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

    public byte getByte(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.get
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.getShort
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.getShort, io.netty.buffer.ByteBufUtil.swapShort
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.getInt
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.getInt, io.netty.buffer.ByteBufUtil.swapInt
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.getLong
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.getLong, io.netty.buffer.ByteBufUtil.swapLong
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.UnpooledDirectByteBuf.checkDstIndex, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getBytes(int arg0, byte[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkDstIndex, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkReadableBytes, io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getBytes(int arg0, java.nio.ByteBuffer arg1, boolean arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.UnpooledDirectByteBuf.checkIndex, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.clear
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.UnpooledDirectByteBuf.checkReadableBytes, io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.put
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.putShort
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.ByteBufUtil.swapShort, java.nio.ByteBuffer.putShort
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.ByteBuffer.putInt
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBufUtil.swapInt, java.nio.ByteBuffer.putInt
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf._setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.ByteBuffer.putLong
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBufUtil.swapLong, java.nio.ByteBuffer.putLong
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.UnpooledDirectByteBuf.checkSrcIndex, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.nioBuffers, java.nio.ByteBuffer.remaining и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkSrcIndex, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getBytes(int arg0, java.io.OutputStream arg1, int arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf.alloc, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.ByteBufUtil.readBytes
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readBytes(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkReadableBytes, io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkReadableBytes, io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkReadableBytes, io.netty.buffer.UnpooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset, java.io.InputStream.read
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.tmpNioBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.tmpNioBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Too many bytes to read - Need "
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.ensureAccessible, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkIndex, io.netty.buffer.UnpooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.ByteBuffer internalNioBuffer() {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.duplicate
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.tmpNioBuf, io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.checkIndex, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.position, java.nio.Buffer.limit, java.nio.ByteBuffer.slice
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.freeDirect
        // Доступ к полям: io.netty.buffer.UnpooledDirectByteBuf.buffer, io.netty.buffer.UnpooledDirectByteBuf.doNotFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
