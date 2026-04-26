package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledUnsafeDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PooledUnsafeDirectByteBuf extends io.netty.buffer.PooledByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;
    private long memoryAddress;

    // ========== МЕТОДЫ ==========

    static io.netty.buffer.PooledUnsafeDirectByteBuf newInstance(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.Recycler.get, io.netty.buffer.PooledUnsafeDirectByteBuf.reuse
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PooledUnsafeDirectByteBuf(io.netty.util.Recycler$Handle arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void init(io.netty.buffer.PoolChunk arg0, long arg1, int arg2, int arg3, int arg4, io.netty.buffer.PoolThreadCache arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledByteBuf.init, io.netty.buffer.PooledUnsafeDirectByteBuf.initMemoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initUnpooled(io.netty.buffer.PoolChunk arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledByteBuf.initUnpooled, io.netty.buffer.PooledUnsafeDirectByteBuf.initMemoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initMemoryAddress() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.directBufferAddress
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.memory, io.netty.buffer.PooledUnsafeDirectByteBuf.offset, io.netty.buffer.PooledUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.nio.ByteBuffer newInternalNioBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.nio.ByteBuffer.duplicate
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

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.PooledUnsafeDirectByteBuf.checkReadableBytes, io.netty.buffer.PooledUnsafeDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.PooledUnsafeDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.PooledUnsafeDirectByteBuf.idx, java.nio.ByteBuffer.clear
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.PooledUnsafeDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.PooledUnsafeDirectByteBuf.idx, java.nio.ByteBuffer.clear
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkReadableBytes, io.netty.buffer.PooledUnsafeDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkReadableBytes, io.netty.buffer.PooledUnsafeDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.PooledUnsafeDirectByteBuf.internalNioBuffer, io.netty.buffer.PooledUnsafeDirectByteBuf.idx, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.PooledUnsafeDirectByteBuf.internalNioBuffer, io.netty.buffer.PooledUnsafeDirectByteBuf.idx, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.copy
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
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.PooledUnsafeDirectByteBuf.idx, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.position, java.nio.Buffer.limit
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.PooledUnsafeDirectByteBuf.idx, io.netty.buffer.PooledUnsafeDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position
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
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.ensureAccessible
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addr(int arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected io.netty.buffer.SwappedByteBuf newSwappedByteBuf() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.isUnaligned, io.netty.buffer.UnsafeDirectSwappedByteBuf.<init>, io.netty.buffer.PooledByteBuf.newSwappedByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.checkIndex, io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeZero(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.ensureWritable, io.netty.buffer.PooledUnsafeDirectByteBuf.addr, io.netty.buffer.UnsafeByteBufUtil.setZero
        // Доступ к полям: io.netty.buffer.PooledUnsafeDirectByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.nio.ByteBuffer newInternalNioBuffer(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.newInternalNioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PooledUnsafeDirectByteBuf(io.netty.util.Recycler$Handle arg0, int arg1, io.netty.buffer.PooledUnsafeDirectByteBuf$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
