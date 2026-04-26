package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ByteBufUtil {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.util.concurrent.FastThreadLocal CHAR_BUFFERS;
    private static final byte WRITE_UTF_UNKNOWN = 63;
    private static final int MAX_CHAR_BUFFER_SIZE;
    private static final int THREAD_LOCAL_BUFFER_SIZE;
    private static final int MAX_BYTES_PER_CHAR_UTF8;
    static final int WRITE_CHUNK_SIZE = 8192;
    static final io.netty.buffer.ByteBufAllocator DEFAULT_ALLOCATOR;
    private static final io.netty.util.ByteProcessor FIND_NON_ASCII;

    // ========== МЕТОДЫ ==========

    public static java.lang.String hexDump(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufUtil.hexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hexDump(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufUtil$HexUtil.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hexDump(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil.hexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hexDump(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufUtil$HexUtil.access$100
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte decodeHexByte(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.StringUtil.decodeHexByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte[] decodeHexDump(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.internal.StringUtil.decodeHexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] decodeHexDump(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.StringUtil.decodeHexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean ensureWritableSuccess(int arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int hashCode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.getInt, io.netty.buffer.ByteBufUtil.swapInt и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBufUtil.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean equals(io.netty.buffer.ByteBuf arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, int arg4) {
        // Байткод инструкций: 109
        // Строковые константы: "All indexes and lengths must b..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.getLong, io.netty.buffer.ByteBufUtil.swapLong и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean equals(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBufUtil.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int compare(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 134
        // Числовые константы: 2147483647, -2147483648
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, java.lang.Math.min, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBufUtil.compareUintBigEndian и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long compareUintBigEndian(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.getUnsignedInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long compareUintLittleEndian(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.getUnsignedIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long compareUintBigEndianA(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.getUnsignedInt, io.netty.buffer.ByteBuf.getUnsignedIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long compareUintBigEndianB(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.getUnsignedIntLE, io.netty.buffer.ByteBuf.getUnsignedInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int indexOf(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, byte arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.ByteBufUtil.firstIndexOf, io.netty.buffer.ByteBufUtil.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short swapShort(short arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Short.reverseBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int swapMedium(int arg0) {
        // Байткод инструкций: 27
        // Числовые константы: 16711680, 65280, 8388608, -16777216
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int swapInt(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Integer.reverseBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long swapLong(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Long.reverseBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static io.netty.buffer.ByteBuf writeShortBE(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.writeShort, io.netty.buffer.ByteBuf.writeShortLE
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf setShortBE(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.setShort, io.netty.buffer.ByteBuf.setShortLE
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf writeMediumBE(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.writeMedium, io.netty.buffer.ByteBuf.writeMediumLE
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.readBytes, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int firstIndexOf(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, byte arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Math.max, io.netty.buffer.ByteBuf.capacity, io.netty.util.ByteProcessor$IndexOfProcessor.<init>, io.netty.buffer.ByteBuf.forEachByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int lastIndexOf(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, byte arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, java.lang.Math.min, io.netty.util.ByteProcessor$IndexOfProcessor.<init>, io.netty.buffer.ByteBuf.forEachByteDesc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static io.netty.buffer.ByteBuf writeUtf8(io.netty.buffer.ByteBufAllocator arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBufUtil.utf8MaxBytes, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBufUtil.writeUtf8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int writeUtf8(io.netty.buffer.ByteBuf arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil.utf8MaxBytes, io.netty.buffer.ByteBufUtil.reserveAndWriteUtf8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int reserveAndWriteUtf8(io.netty.buffer.ByteBuf arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.buffer.AbstractByteBuf.ensureWritable0, java.lang.CharSequence.length, io.netty.buffer.ByteBufUtil.writeUtf8, io.netty.buffer.ByteBuf.unwrap, java.lang.CharSequence.toString
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int writeUtf8(io.netty.buffer.AbstractByteBuf arg0, int arg1, java.lang.CharSequence arg2, int arg3) {
        // Байткод инструкций: 189
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.buffer.AbstractByteBuf._setByte, io.netty.util.internal.StringUtil.isSurrogate, java.lang.Character.isHighSurrogate, java.lang.Character.isLowSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int utf8MaxBytes(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.buffer.ByteBufUtil.MAX_BYTES_PER_CHAR_UTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int utf8MaxBytes(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.CharSequence.length, io.netty.buffer.ByteBufUtil.utf8MaxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int utf8Bytes(java.lang.CharSequence arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.buffer.ByteBufUtil.utf8Bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int utf8Bytes(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.util.internal.StringUtil.isSurrogate, java.lang.Character.isHighSurrogate, java.lang.Character.isLowSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static io.netty.buffer.ByteBuf writeAscii(io.netty.buffer.ByteBufAllocator arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.CharSequence.length, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBufUtil.writeAscii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int writeAscii(io.netty.buffer.ByteBuf arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.array, io.netty.util.AsciiString.arrayOffset, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.AbstractByteBuf.ensureWritable0 и другие...
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.writerIndex, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int writeAscii(io.netty.buffer.AbstractByteBuf arg0, int arg1, java.lang.CharSequence arg2, int arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.util.AsciiString.c2b, io.netty.buffer.AbstractByteBuf._setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static io.netty.buffer.ByteBuf encodeString(io.netty.buffer.ByteBufAllocator arg0, java.nio.CharBuffer arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBufUtil.encodeString0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encodeString(io.netty.buffer.ByteBufAllocator arg0, java.nio.CharBuffer arg1, java.nio.charset.Charset arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBufUtil.encodeString0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.ByteBuf encodeString0(io.netty.buffer.ByteBufAllocator arg0, boolean arg1, java.nio.CharBuffer arg2, java.nio.charset.Charset arg3, int arg4) {
        // Байткод инструкций: 101
        // Вызовы методов: io.netty.util.CharsetUtil.encoder, java.nio.CharBuffer.remaining, java.nio.charset.CharsetEncoder.maxBytesPerChar, io.netty.buffer.ByteBufAllocator.heapBuffer, io.netty.buffer.ByteBufAllocator.buffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String decodeString(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, java.nio.charset.Charset arg3) {
        // Байткод инструкций: 90
        // Строковые константы: ""
        // Вызовы методов: io.netty.util.CharsetUtil.decoder, java.nio.charset.CharsetDecoder.maxCharsPerByte, io.netty.util.concurrent.FastThreadLocal.get, java.nio.CharBuffer.length, java.nio.CharBuffer.allocate и другие...
        // Доступ к полям: io.netty.buffer.ByteBufUtil.CHAR_BUFFERS, io.netty.buffer.ByteBufUtil.MAX_CHAR_BUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void decodeString(java.nio.charset.CharsetDecoder arg0, java.nio.ByteBuffer arg1, java.nio.CharBuffer arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.nio.charset.CharsetDecoder.decode, java.nio.charset.CoderResult.isUnderflow, java.nio.charset.CoderResult.throwException, java.nio.charset.CharsetDecoder.flush, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.buffer.ByteBuf threadLocalDirectBuffer() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.newInstance, io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf.newInstance
        // Доступ к полям: io.netty.buffer.ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 70
        // Строковые константы: "expected: 0 <= start(", ") <= start + length(", ") <= buf.capacity("
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void copy(io.netty.util.AsciiString arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.buffer.ByteBufUtil.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(io.netty.util.AsciiString arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, int arg4) {
        // Байткод инструкций: 45
        // Строковые константы: "expected: 0 <= srcIdx(", ") <= srcIdx + length(", ") <= srcLen(" и еще 1
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(io.netty.util.AsciiString arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3) {
        // Байткод инструкций: 44
        // Строковые константы: "expected: 0 <= srcIdx(", ") <= srcIdx + length(", ") <= srcLen(" и еще 1
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String prettyHexDump(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufUtil.prettyHexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String prettyHexDump(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufUtil$HexUtil.access$200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void appendPrettyHexDump(java.lang.StringBuilder arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufUtil.appendPrettyHexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void appendPrettyHexDump(java.lang.StringBuilder arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil$HexUtil.access$300
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isText(io.netty.buffer.ByteBuf arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufUtil.isText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isText(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, java.nio.charset.Charset arg3) {
        // Байткод инструкций: 121
        // Строковые константы: "buf", "charset", "index: " и еще 1
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8, io.netty.util.CharsetUtil.US_ASCII, java.nio.charset.CodingErrorAction.REPORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAscii(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.forEachByte
        // Доступ к полям: io.netty.buffer.ByteBufUtil.FIND_NON_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isUtf8(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 197
        // Вызовы методов: io.netty.buffer.ByteBuf.getByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void readBytes(io.netty.buffer.ByteBufAllocator arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, java.io.OutputStream arg4) throws java.io.IOException {
        // Байткод инструкций: 70
        // Вызовы методов: java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset, java.io.OutputStream.write, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void getBytes(java.nio.ByteBuffer arg0, byte[] arg1, int arg2, int arg3, java.io.OutputStream arg4, int arg5) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Math.min, java.nio.ByteBuffer.get, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ByteBufUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.buffer.ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
