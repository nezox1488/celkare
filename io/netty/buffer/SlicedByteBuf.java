package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/SlicedByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SlicedByteBuf extends io.netty.buffer.AbstractUnpooledSlicedByteBuf {

    // ========== ПОЛЯ ==========
    private int length;

    // ========== МЕТОДЫ ==========

    public SlicedByteBuf(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void initLength(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.buffer.SlicedByteBuf.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int length() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.SlicedByteBuf.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int capacity() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.SlicedByteBuf.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.forEachByteDesc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.forEachByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.nioBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.nioBufferCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence getCharSequence(int arg0, int arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getCharSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.slice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getLongLE(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getIntLE(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getUnsignedMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getUnsignedMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShortLE(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getShortLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long memoryAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean hasMemoryAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.hasMemoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int arrayOffset() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.arrayOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] array() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasArray() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.hasArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirect() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.isDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.nio.ByteOrder order() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.AbstractUnpooledSlicedByteBuf.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
