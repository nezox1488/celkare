package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/FixedCompositeByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class FixedCompositeByteBuf extends io.netty.buffer.AbstractReferenceCountedByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.buffer.ByteBuf[] EMPTY;
    private final int nioBufferCount;
    private final int capacity;
    private final io.netty.buffer.ByteBufAllocator allocator;
    private final java.nio.ByteOrder order;
    private final java.lang.Object[] buffers;
    private final boolean direct;

    // ========== МЕТОДЫ ==========

    FixedCompositeByteBuf(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf[] arg1) {
        // Байткод инструкций: 117
        // Строковые константы: "All ByteBufs need to have same..."
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.order, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.EMPTY, io.netty.buffer.FixedCompositeByteBuf.buffers, java.nio.ByteOrder.BIG_ENDIAN, io.netty.buffer.FixedCompositeByteBuf.order, io.netty.buffer.FixedCompositeByteBuf.nioBufferCount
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

    public io.netty.buffer.ByteBuf discardReadBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ReadOnlyBufferException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int capacity() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxCapacity() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.capacity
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
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteOrder order() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.order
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

    public boolean isDirect() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.direct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.buffer.FixedCompositeByteBuf$Component findComponent(int arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.FixedCompositeByteBuf$Component.<init>, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.ByteBuf buffer(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf$Component.access$000
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf._getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$200, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getShort и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$200, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getShortLE и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 65535, 65535
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$200, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getUnsignedMedium и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 65535, 65535
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$200, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getUnsignedMediumLE и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 65535, 65535, 65535, 65535
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$200, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getInt и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 65535, 65535, 65535, 65535
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$200, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getIntLE и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 60
        // Числовые константы: 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$200, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getLong и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 60
        // Числовые константы: 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$200, io.netty.buffer.FixedCompositeByteBuf$Component.access$000, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.ByteBuf.getLongLE и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.checkDstIndex, io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$300, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.FixedCompositeByteBuf$Component.access$000 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 93
        // Вызовы методов: java.nio.ByteBuffer.limit, java.nio.ByteBuffer.remaining, io.netty.buffer.FixedCompositeByteBuf.checkIndex, io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$300 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.FixedCompositeByteBuf.checkDstIndex, io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$300, io.netty.buffer.FixedCompositeByteBuf$Component.access$100 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 31
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.nioBufferCount, io.netty.buffer.FixedCompositeByteBuf.internalNioBuffer, java.nio.channels.GatheringByteChannel.write, io.netty.buffer.FixedCompositeByteBuf.nioBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 58
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.nioBufferCount, io.netty.buffer.FixedCompositeByteBuf.internalNioBuffer, java.nio.channels.FileChannel.write, io.netty.buffer.FixedCompositeByteBuf.nioBuffers и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.checkIndex, io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$300, io.netty.buffer.FixedCompositeByteBuf$Component.access$100, io.netty.buffer.FixedCompositeByteBuf$Component.access$000 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.checkIndex, io.netty.buffer.FixedCompositeByteBuf.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.nioBufferCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.checkIndex, io.netty.buffer.FixedCompositeByteBuf.buffer, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.nioBuffer, java.nio.ByteBuffer.allocate и другие...
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.buffer, io.netty.buffer.ByteBuf.internalNioBuffer, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 113
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.checkIndex, io.netty.util.internal.RecyclableArrayList.newInstance, io.netty.buffer.FixedCompositeByteBuf.findComponent, io.netty.buffer.FixedCompositeByteBuf$Component.access$300, io.netty.buffer.FixedCompositeByteBuf$Component.access$100 и другие...
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_BYTE_BUFFERS, io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasArray() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.buffer, io.netty.buffer.ByteBuf.hasArray
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] array() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.buffer, io.netty.buffer.ByteBuf.array, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers, io.netty.util.internal.EmptyArrays.EMPTY_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.buffer, io.netty.buffer.ByteBuf.arrayOffset, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasMemoryAddress() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.FixedCompositeByteBuf.buffer
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long memoryAddress() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.ByteBuf.memoryAddress, io.netty.buffer.FixedCompositeByteBuf.buffer, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void deallocate() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.FixedCompositeByteBuf.buffer, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: ", components="
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.toString, java.lang.String.length, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.buffer.FixedCompositeByteBuf.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
