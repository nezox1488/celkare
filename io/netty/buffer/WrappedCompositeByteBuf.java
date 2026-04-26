package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/WrappedCompositeByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class WrappedCompositeByteBuf extends io.netty.buffer.CompositeByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.CompositeByteBuf wrapped;

    // ========== МЕТОДЫ ==========

    WrappedCompositeByteBuf(io.netty.buffer.CompositeByteBuf arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.alloc, io.netty.buffer.CompositeByteBuf.<init>
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.release
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.release
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int maxCapacity() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.maxCapacity
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int readerIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readerIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int writerIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writerIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isReadable() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.isReadable
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isReadable(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.isReadable
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isWritable() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.isWritable
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isWritable(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.isWritable
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int readableBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readableBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int writableBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writableBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int maxWritableBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.maxWritableBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int ensureWritable(int arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureWritable
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf order(java.nio.ByteOrder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.order
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBoolean(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBoolean
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getUnsignedByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getUnsignedByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getShort
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getShortLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getUnsignedShort
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getUnsignedShortLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getUnsignedMedium
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getUnsignedMediumLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getMedium
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getMediumLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getInt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getIntLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getUnsignedInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getUnsignedInt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getUnsignedIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getUnsignedIntLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getLong
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLongLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getLongLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public char getChar(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getChar
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public float getFloat(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getFloat
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double getDouble(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getDouble
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setShortLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setMediumLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setIntLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setLongLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte readByte() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean readBoolean() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBoolean
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short readUnsignedByte() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readUnsignedByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short readShort() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readShort
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short readShortLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readShortLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShort() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readUnsignedShort
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShortLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readUnsignedShortLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readMedium() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readMedium
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readMediumLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readMediumLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedMedium() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readUnsignedMedium
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedMediumLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readUnsignedMediumLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readInt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readInt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readIntLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readIntLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long readUnsignedInt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readUnsignedInt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readUnsignedIntLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readUnsignedIntLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readLong() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readLong
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readLongLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readLongLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public char readChar() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readChar
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public float readFloat() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readFloat
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double readDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readDouble
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public io.netty.buffer.ByteBuf readBytes(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.slice
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retainedSlice
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.slice
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retainedSlice
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.nioBuffer
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.toString
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(int arg0, int arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.toString
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.indexOf
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(byte arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.bytesBefore
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(int arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.bytesBefore
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytesBefore(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.bytesBefore
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(io.netty.util.ByteProcessor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.forEachByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.forEachByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(io.netty.util.ByteProcessor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.forEachByteDesc
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.forEachByteDesc
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.hashCode
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.equals
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int compareTo(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.compareTo
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.refCnt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.duplicate
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retainedDuplicate
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readSlice(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readSlice
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readRetainedSlice(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readRetainedSlice
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf writeShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeShortLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeMediumLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeIntLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeLongLE(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeLongLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int writeBytes(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeBytes(java.nio.channels.ScatteringByteChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf copy() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.copy
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponent(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponent
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(io.netty.buffer.ByteBuf[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponent(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponent
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(int arg0, io.netty.buffer.ByteBuf[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(int arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponent(boolean arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponent
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(boolean arg0, io.netty.buffer.ByteBuf[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(boolean arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponent(boolean arg0, int arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponent
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf removeComponent(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.removeComponent
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf removeComponents(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.removeComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.iterator
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List decompose(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.decompose
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isDirect() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.isDirect
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean hasArray() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.hasArray
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final byte[] array() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.array
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int arrayOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.arrayOffset
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean hasMemoryAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.hasMemoryAddress
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final long memoryAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.memoryAddress
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final int capacity() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.capacity
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.CompositeByteBuf capacity(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.capacity
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.alloc
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.nio.ByteOrder order() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.order
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int numComponents() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.numComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int maxNumComponents() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.maxNumComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int toComponentIndex(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.toComponentIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int toByteIndex(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.toByteIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final byte _getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final short _getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getShort
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final short _getShortLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getShortLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getUnsignedMedium
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getUnsignedMediumLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int _getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getInt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int _getIntLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getIntLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final long _getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getLong
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final long _getLongLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getLongLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setShort
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setShort
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setShortLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setMedium
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setMedium
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setMediumLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setInt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setInt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setIntLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setLong
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setLong
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._setLongLE
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.copy
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf component(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.component
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf componentAtOffset(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.componentAtOffset
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf internalComponent(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.internalComponent
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf internalComponentAtOffset(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.internalComponentAtOffset
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.nioBufferCount
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.internalNioBuffer
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.nioBuffer
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.nioBuffers
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf consolidate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.consolidate
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf consolidate(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.consolidate
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf discardReadComponents() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.discardReadComponents
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf discardReadBytes() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.discardReadBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.toString
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.CompositeByteBuf readerIndex(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readerIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.CompositeByteBuf writerIndex(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writerIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.CompositeByteBuf setIndex(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.CompositeByteBuf clear() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.clear
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.CompositeByteBuf markReaderIndex() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.markReaderIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.CompositeByteBuf resetReaderIndex() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.resetReaderIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.CompositeByteBuf markWriterIndex() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.markWriterIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.CompositeByteBuf resetWriterIndex() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.resetWriterIndex
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf ensureWritable(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureWritable
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBoolean(int arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBoolean
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setChar(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setChar
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setFloat(int arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setFloat
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setDouble(int arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setDouble
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setZero
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isReadOnly() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.isReadOnly
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf asReadOnly() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.asReadOnly
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.SwappedByteBuf newSwappedByteBuf() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.newSwappedByteBuf
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence getCharSequence(int arg0, int arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getCharSequence
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence readCharSequence(int arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readCharSequence
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setCharSequence(int arg0, java.lang.CharSequence arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setCharSequence
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeCharSequence(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeCharSequence
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.CompositeByteBuf skipBytes(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.skipBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBoolean(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBoolean
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeByte(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeByte
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeShort(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeShort
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeMedium(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeMedium
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeInt(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeInt
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeLong(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeLong
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeChar(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeChar
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeFloat(float arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeFloat
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeDouble(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeDouble
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeZero(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeZero
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retain
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retain
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.touch
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.touch
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.nioBuffers
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf discardSomeReadBytes() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.discardSomeReadBytes
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void deallocate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.deallocate
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.WrappedCompositeByteBuf.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeZero(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeDouble(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeFloat(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeChar(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeLong(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeMedium(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeShort(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeByte(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBoolean(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf skipBytes(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setDouble(int arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setFloat(int arg0, float arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setChar(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBoolean(int arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf ensureWritable(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.ensureWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf discardSomeReadBytes() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.discardSomeReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf discardReadBytes() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.discardReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf resetWriterIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.resetWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf markWriterIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.markWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf resetReaderIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.resetReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf markReaderIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.markReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf clear() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setIndex(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writerIndex(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readerIndex(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
