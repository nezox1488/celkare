package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/AbstractUnsafeSwappedByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class AbstractUnsafeSwappedByteBuf extends io.netty.buffer.SwappedByteBuf {

    // ========== ПОЛЯ ==========
    private final boolean nativeByteOrder;
    private final io.netty.buffer.AbstractByteBuf wrapped;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    AbstractUnsafeSwappedByteBuf(io.netty.buffer.AbstractByteBuf arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.buffer.SwappedByteBuf.<init>, io.netty.util.internal.PlatformDependent.isUnaligned, java.lang.AssertionError.<init>, io.netty.buffer.AbstractUnsafeSwappedByteBuf.order
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.$assertionsDisabled, io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER, java.nio.ByteOrder.BIG_ENDIAN, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long getLong(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractUnsafeSwappedByteBuf._getLong, java.lang.Long.reverseBytes
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final float getFloat(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnsafeSwappedByteBuf.getInt, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final double getDouble(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnsafeSwappedByteBuf.getLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final char getChar(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractUnsafeSwappedByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public final long getUnsignedInt(int arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 4294967295
        // Вызовы методов: io.netty.buffer.AbstractUnsafeSwappedByteBuf.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final int getInt(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractUnsafeSwappedByteBuf._getInt, java.lang.Integer.reverseBytes
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getUnsignedShort(int arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 65535
        // Вызовы методов: io.netty.buffer.AbstractUnsafeSwappedByteBuf.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final short getShort(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractUnsafeSwappedByteBuf._getShort, java.lang.Short.reverseBytes
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, java.lang.Short.reverseBytes, io.netty.buffer.AbstractUnsafeSwappedByteBuf._setShort
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, java.lang.Integer.reverseBytes, io.netty.buffer.AbstractUnsafeSwappedByteBuf._setInt
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, java.lang.Long.reverseBytes, io.netty.buffer.AbstractUnsafeSwappedByteBuf._setLong
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf setChar(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractUnsafeSwappedByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf setFloat(int arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Float.floatToRawIntBits, io.netty.buffer.AbstractUnsafeSwappedByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf setDouble(int arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, io.netty.buffer.AbstractUnsafeSwappedByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf writeShort(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, java.lang.Short.reverseBytes, io.netty.buffer.AbstractUnsafeSwappedByteBuf._setShort
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf writeInt(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, java.lang.Integer.reverseBytes, io.netty.buffer.AbstractUnsafeSwappedByteBuf._setInt
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf writeLong(long arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, java.lang.Long.reverseBytes, io.netty.buffer.AbstractUnsafeSwappedByteBuf._setLong
        // Доступ к полям: io.netty.buffer.AbstractUnsafeSwappedByteBuf.wrapped, io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.buffer.AbstractUnsafeSwappedByteBuf.nativeByteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf writeChar(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractUnsafeSwappedByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf writeFloat(float arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Float.floatToRawIntBits, io.netty.buffer.AbstractUnsafeSwappedByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf writeDouble(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, io.netty.buffer.AbstractUnsafeSwappedByteBuf.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract short _getShort(io.netty.buffer.AbstractByteBuf arg0, int arg1);

    protected abstract int _getInt(io.netty.buffer.AbstractByteBuf arg0, int arg1);

    protected abstract long _getLong(io.netty.buffer.AbstractByteBuf arg0, int arg1);

    protected abstract void _setShort(io.netty.buffer.AbstractByteBuf arg0, int arg1, short arg2);

    protected abstract void _setInt(io.netty.buffer.AbstractByteBuf arg0, int arg1, int arg2);

    protected abstract void _setLong(io.netty.buffer.AbstractByteBuf arg0, int arg1, long arg2);

}
