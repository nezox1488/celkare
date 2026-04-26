package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/UnpooledHeapByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class UnpooledHeapByteBuf extends io.netty.buffer.AbstractReferenceCountedByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBufAllocator alloc;
    byte[] array;
    private java.nio.ByteBuffer tmpNioBuf;

    // ========== МЕТОДЫ ==========

    public UnpooledHeapByteBuf(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Строковые константы: "alloc", "initialCapacity(%d) > maxCapac..."
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected UnpooledHeapByteBuf(io.netty.buffer.ByteBufAllocator arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 48
        // Строковые константы: "alloc", "initialArray", "initialCapacity(%d) > maxCapac..."
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] allocateArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void freeArray(byte[] arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setArray(byte[] arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array, io.netty.buffer.UnpooledHeapByteBuf.tmpNioBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.alloc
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

    public boolean isDirect() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int capacity() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.checkNewCapacity, io.netty.buffer.UnpooledHeapByteBuf.allocateArray, java.lang.System.arraycopy, io.netty.buffer.UnpooledHeapByteBuf.setArray, io.netty.buffer.UnpooledHeapByteBuf.freeArray и другие...
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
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
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 2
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

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.UnpooledHeapByteBuf.checkDstIndex, io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.memoryAddress, io.netty.util.internal.PlatformDependent.copyMemory
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.checkDstIndex, java.lang.System.arraycopy
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.UnpooledHeapByteBuf.checkIndex, java.nio.ByteBuffer.put
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, java.io.OutputStream.write
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf.internalNioBuffer, java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf.internalNioBuffer, java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.checkReadableBytes, io.netty.buffer.UnpooledHeapByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.checkReadableBytes, io.netty.buffer.UnpooledHeapByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.UnpooledHeapByteBuf.checkSrcIndex, io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.memoryAddress, io.netty.util.internal.PlatformDependent.copyMemory
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.checkSrcIndex, java.lang.System.arraycopy
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.get
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, java.io.InputStream.read
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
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

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.slice
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.checkIndex, io.netty.buffer.UnpooledHeapByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position, java.nio.Buffer.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getByte
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getShort
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShortLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getShortLE
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getUnsignedMedium
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getUnsignedMediumLE
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getInt
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getIntLE
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getLong
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLongLE(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.getLongLE
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setByte
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setShort
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setShortLE
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setMedium
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setMediumLE
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setInt
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setIntLE
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setLong
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.ensureAccessible, io.netty.buffer.UnpooledHeapByteBuf._setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.HeapByteBufUtil.setLongLE
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.checkIndex, java.lang.System.arraycopy, io.netty.buffer.UnpooledHeapByteBuf.alloc, io.netty.buffer.UnpooledHeapByteBuf.maxCapacity, io.netty.buffer.UnpooledHeapByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.ByteBuffer internalNioBuffer() {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.wrap
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.tmpNioBuf, io.netty.buffer.UnpooledHeapByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.UnpooledHeapByteBuf.freeArray
        // Доступ к полям: io.netty.buffer.UnpooledHeapByteBuf.array, io.netty.util.internal.EmptyArrays.EMPTY_BYTES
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
