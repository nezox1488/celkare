package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/UnsafeByteBufUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class UnsafeByteBufUtil {

    // ========== ПОЛЯ ==========
    private static final boolean UNALIGNED;
    private static final byte ZERO = 0;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static byte getByte(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short getShort(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getShort, java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.getByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short getShortLE(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getShort, java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.getByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getUnsignedMedium(long arg0) {
        // Байткод инструкций: 50
        // Числовые константы: 65535, 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getByte, io.netty.util.internal.PlatformDependent.getShort, java.lang.Short.reverseBytes
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getUnsignedMediumLE(long arg0) {
        // Байткод инструкций: 50
        // Числовые константы: 65535, 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getByte, io.netty.util.internal.PlatformDependent.getShort, java.lang.Short.reverseBytes
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getInt(long arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 2, 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getInt, java.lang.Integer.reverseBytes, io.netty.util.internal.PlatformDependent.getByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getIntLE(long arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 2, 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getInt, java.lang.Integer.reverseBytes, io.netty.util.internal.PlatformDependent.getByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long getLong(long arg0) {
        // Байткод инструкций: 89
        // Числовые константы: 255, 2, 255, 3, 255 и еще 8
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getLong, java.lang.Long.reverseBytes, io.netty.util.internal.PlatformDependent.getByte и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long getLongLE(long arg0) {
        // Байткод инструкций: 89
        // Числовые константы: 255, 255, 2, 255, 3 и еще 8
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getLong, java.lang.Long.reverseBytes, io.netty.util.internal.PlatformDependent.getByte и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void setByte(long arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setShort(long arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.putShort, io.netty.util.internal.PlatformDependent.putByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setShortLE(long arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.putShort, io.netty.util.internal.PlatformDependent.putByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setMedium(long arg0, int arg1) {
        // Байткод инструкций: 40
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.putByte, java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.putShort
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setMediumLE(long arg0, int arg1) {
        // Байткод инструкций: 44
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.putByte, java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.putShort
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setInt(long arg0, int arg1) {
        // Байткод инструкций: 44
        // Числовые константы: 2, 3
        // Вызовы методов: java.lang.Integer.reverseBytes, io.netty.util.internal.PlatformDependent.putInt, io.netty.util.internal.PlatformDependent.putByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setIntLE(long arg0, int arg1) {
        // Байткод инструкций: 44
        // Числовые константы: 2, 3
        // Вызовы методов: java.lang.Integer.reverseBytes, io.netty.util.internal.PlatformDependent.putInt, io.netty.util.internal.PlatformDependent.putByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setLong(long arg0, long arg1) {
        // Байткод инструкций: 84
        // Числовые константы: 2, 3, 4, 5, 6 и еще 1
        // Вызовы методов: java.lang.Long.reverseBytes, io.netty.util.internal.PlatformDependent.putLong, io.netty.util.internal.PlatformDependent.putByte и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setLongLE(long arg0, long arg1) {
        // Байткод инструкций: 84
        // Числовые константы: 2, 3, 4, 5, 6 и еще 1
        // Вызовы методов: java.lang.Long.reverseBytes, io.netty.util.internal.PlatformDependent.putLong, io.netty.util.internal.PlatformDependent.putByte и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static byte getByte(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short getShort(byte[] arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getShort, java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.getByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short getShortLE(byte[] arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getShort, java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.getByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getUnsignedMedium(byte[] arg0, int arg1) {
        // Байткод инструкций: 56
        // Числовые константы: 65535
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getByte, io.netty.util.internal.PlatformDependent.getShort, java.lang.Short.reverseBytes и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getUnsignedMediumLE(byte[] arg0, int arg1) {
        // Байткод инструкций: 56
        // Числовые константы: 65535
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getByte, io.netty.util.internal.PlatformDependent.getShort, java.lang.Short.reverseBytes и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getInt(byte[] arg0, int arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getInt, java.lang.Integer.reverseBytes, io.netty.util.internal.PlatformDependent.getByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getIntLE(byte[] arg0, int arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getInt, java.lang.Integer.reverseBytes, io.netty.util.internal.PlatformDependent.getByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long getLong(byte[] arg0, int arg1) {
        // Байткод инструкций: 98
        // Числовые константы: 255, 255, 255, 255, 255 и еще 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getLong, java.lang.Long.reverseBytes, io.netty.util.internal.PlatformDependent.getByte и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long getLongLE(byte[] arg0, int arg1) {
        // Байткод инструкций: 98
        // Числовые константы: 255, 255, 255, 255, 255 и еще 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getLong, java.lang.Long.reverseBytes, io.netty.util.internal.PlatformDependent.getByte и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void setByte(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.PlatformDependent.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setShort(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.putShort, io.netty.util.internal.PlatformDependent.putByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setShortLE(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.putShort, io.netty.util.internal.PlatformDependent.putByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setMedium(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.util.internal.PlatformDependent.putByte, java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.putShort
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setMediumLE(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.util.internal.PlatformDependent.putByte, java.lang.Short.reverseBytes, io.netty.util.internal.PlatformDependent.putShort
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setInt(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Integer.reverseBytes, io.netty.util.internal.PlatformDependent.putInt, io.netty.util.internal.PlatformDependent.putByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setIntLE(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Integer.reverseBytes, io.netty.util.internal.PlatformDependent.putInt, io.netty.util.internal.PlatformDependent.putByte
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setLong(byte[] arg0, int arg1, long arg2) {
        // Байткод инструкций: 93
        // Вызовы методов: java.lang.Long.reverseBytes, io.netty.util.internal.PlatformDependent.putLong, io.netty.util.internal.PlatformDependent.putByte и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setLongLE(byte[] arg0, int arg1, long arg2) {
        // Байткод инструкций: 93
        // Вызовы методов: java.lang.Long.reverseBytes, io.netty.util.internal.PlatformDependent.putLong, io.netty.util.internal.PlatformDependent.putByte и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.UNALIGNED, io.netty.util.internal.PlatformDependent.BIG_ENDIAN_NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setZero(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.setMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.buffer.ByteBuf copy(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, int arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf.alloc, io.netty.buffer.AbstractByteBuf.maxCapacity, io.netty.buffer.ByteBufAllocator.directBuffer, io.netty.buffer.ByteBuf.hasMemoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int setBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, java.io.InputStream arg3, int arg4) throws java.io.IOException {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.buffer.AbstractByteBuf.alloc, io.netty.buffer.ByteBufAllocator.heapBuffer, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void getBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, io.netty.buffer.ByteBuf arg3, int arg4, int arg5) {
        // Байткод инструкций: 65
        // Строковые константы: "dst", "dstIndex: "
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.buffer.ByteBuf.capacity, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void getBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, byte[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 37
        // Строковые константы: "dst", "dstIndex: "
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void getBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 76
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.buffer.AbstractByteBuf.checkIndex, java.nio.ByteBuffer.isDirect, java.nio.ByteBuffer.isReadOnly, java.nio.ReadOnlyBufferException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, io.netty.buffer.ByteBuf arg3, int arg4, int arg5) {
        // Байткод инструкций: 67
        // Строковые константы: "src", "srcIndex: "
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.buffer.ByteBuf.capacity, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, byte[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.util.internal.PlatformDependent.copyMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 95
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.isDirect, io.netty.buffer.AbstractByteBuf.checkIndex, io.netty.util.internal.PlatformDependent.directBufferAddress, java.nio.ByteBuffer.position и другие...
        // Доступ к полям: io.netty.buffer.UnsafeByteBufUtil.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setSingleBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, java.nio.ByteBuffer arg3, int arg4) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, java.nio.ByteBuffer.position, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.get, io.netty.util.internal.PlatformDependent.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void getBytes(io.netty.buffer.AbstractByteBuf arg0, long arg1, int arg2, java.io.OutputStream arg3, int arg4) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.checkIndex, java.lang.Math.min, io.netty.buffer.AbstractByteBuf.alloc, io.netty.buffer.ByteBufAllocator.isDirectBufferPooled, io.netty.buffer.ByteBufAllocator.heapBuffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void getBytes(long arg0, byte[] arg1, int arg2, int arg3, java.io.OutputStream arg4, int arg5) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Math.min, io.netty.util.internal.PlatformDependent.copyMemory, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setZero(long arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.internal.PlatformDependent.setMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.buffer.UnpooledUnsafeDirectByteBuf newUnsafeDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.internal.PlatformDependent.useDirectBufferNoCleaner, io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf.<init>, io.netty.buffer.UnpooledUnsafeDirectByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private UnsafeByteBufUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
