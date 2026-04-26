package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/UnpooledUnsafeDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class UnpooledUnsafeDirectByteBuf extends io.netty.buffer.AbstractReferenceCountedByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBufAllocator alloc;
    private java.nio.ByteBuffer tmpNioBuf;
    private int capacity;
    private boolean doNotFree;
    java.nio.ByteBuffer buffer;
    long memoryAddress;

    // ========== МЕТОДЫ ==========

    public UnpooledUnsafeDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2) {
        // Байткод инструкций: 73
        // Строковые константы: "alloc", "initialCapacity: ", "maxCapacity: " и еще 1
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected UnpooledUnsafeDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.slice, io.netty.buffer.UnpooledUnsafeDirectByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    UnpooledUnsafeDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, java.nio.ByteBuffer arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 85
        // Строковые константы: "alloc", "initialBuffer", "initialBuffer is not a direct ..." и еще 2
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, java.lang.NullPointerException.<init>, java.nio.ByteBuffer.isDirect, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.isReadOnly и другие...
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.alloc, io.netty.buffer.UnpooledUnsafeDirectByteBuf.doNotFree, java.nio.ByteOrder.BIG_ENDIAN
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

    final void setByteBuffer(java.nio.ByteBuffer arg0, boolean arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.freeDirect, io.netty.util.internal.PlatformDependent.directBufferAddress, java.nio.ByteBuffer.remaining
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.buffer, io.netty.buffer.UnpooledUnsafeDirectByteBuf.doNotFree, io.netty.buffer.UnpooledUnsafeDirectByteBuf.memoryAddress, io.netty.buffer.UnpooledUnsafeDirectByteBuf.tmpNioBuf, io.netty.buffer.UnpooledUnsafeDirectByteBuf.capacity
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
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.checkNewCapacity, io.netty.buffer.UnpooledUnsafeDirectByteBuf.readerIndex, io.netty.buffer.UnpooledUnsafeDirectByteBuf.writerIndex, io.netty.buffer.UnpooledUnsafeDirectByteBuf.allocateDirect, java.nio.ByteBuffer.position и другие...
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.capacity, io.netty.buffer.UnpooledUnsafeDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.alloc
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
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.ensureAccessible
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.UnpooledUnsafeDirectByteBuf.checkReadableBytes, io.netty.buffer.UnpooledUnsafeDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledUnsafeDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledUnsafeDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.checkReadableBytes, io.netty.buffer.UnpooledUnsafeDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.checkReadableBytes, io.netty.buffer.UnpooledUnsafeDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledUnsafeDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.ensureAccessible, io.netty.buffer.UnpooledUnsafeDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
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
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.UnpooledUnsafeDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.ByteBuffer internalNioBuffer() {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.duplicate
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.tmpNioBuf, io.netty.buffer.UnpooledUnsafeDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.checkIndex, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.position, java.nio.Buffer.limit, java.nio.ByteBuffer.slice
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.freeDirect
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.buffer, io.netty.buffer.UnpooledUnsafeDirectByteBuf.doNotFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long addr(int arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected io.netty.buffer.SwappedByteBuf newSwappedByteBuf() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.isUnaligned, io.netty.buffer.UnsafeDirectSwappedByteBuf.<init>, io.netty.buffer.AbstractReferenceCountedByteBuf.newSwappedByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeZero(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.ensureWritable, io.netty.buffer.UnpooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setZero
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeDirectByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
