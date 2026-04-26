package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PooledDirectByteBuf extends io.netty.buffer.PooledByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;

    // ========== МЕТОДЫ ==========

    static io.netty.buffer.PooledDirectByteBuf newInstance(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.Recycler.get, io.netty.buffer.PooledDirectByteBuf.reuse
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PooledDirectByteBuf(io.netty.util.Recycler$Handle arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledByteBuf.<init>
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
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.get
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.getShort
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf._getShort, io.netty.buffer.ByteBufUtil.swapShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.get
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.get
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.getInt
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf._getInt, io.netty.buffer.ByteBufUtil.swapInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.getLong
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf._getLong, io.netty.buffer.ByteBufUtil.swapLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.PooledDirectByteBuf.checkDstIndex, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getBytes(int arg0, byte[] arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkDstIndex, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.clear
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkReadableBytes, io.netty.buffer.PooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getBytes(int arg0, java.nio.ByteBuffer arg1, boolean arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.PooledDirectByteBuf.idx
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.PooledDirectByteBuf.checkReadableBytes, io.netty.buffer.PooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getBytes(int arg0, java.io.OutputStream arg1, int arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.alloc, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.PooledDirectByteBuf.idx
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readBytes(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkReadableBytes, io.netty.buffer.PooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.clear
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.clear
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkReadableBytes, io.netty.buffer.PooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkReadableBytes, io.netty.buffer.PooledDirectByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.put
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.putShort
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBufUtil.swapShort, io.netty.buffer.PooledDirectByteBuf._setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.put
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.put
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.putInt
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil.swapInt, io.netty.buffer.PooledDirectByteBuf._setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.putLong
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil.swapLong, io.netty.buffer.PooledDirectByteBuf._setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.PooledDirectByteBuf.checkSrcIndex, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkSrcIndex, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.duplicate, io.netty.buffer.PooledDirectByteBuf.idx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, java.io.InputStream.read, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, io.netty.buffer.PooledDirectByteBuf.idx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.clear, java.nio.Buffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.alloc, io.netty.buffer.PooledDirectByteBuf.maxCapacity, io.netty.buffer.ByteBufAllocator.directBuffer, io.netty.buffer.ByteBuf.writeBytes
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

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.idx, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.position, java.nio.Buffer.limit
        // Доступ к полям: io.netty.buffer.PooledDirectByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.checkIndex, io.netty.buffer.PooledDirectByteBuf.idx, io.netty.buffer.PooledDirectByteBuf.internalNioBuffer, java.nio.ByteBuffer.clear, java.nio.Buffer.position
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

    protected java.nio.ByteBuffer newInternalNioBuffer(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.newInternalNioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PooledDirectByteBuf(io.netty.util.Recycler$Handle arg0, int arg1, io.netty.buffer.PooledDirectByteBuf$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledDirectByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
