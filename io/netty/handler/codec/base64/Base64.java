package io.netty.handler.codec.base64;

// Декомпилировано с демаппингом из: io/netty/handler/codec/base64/Base64.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Base64 {

    // ========== ПОЛЯ ==========
    private static final int MAX_LINE_LENGTH = 76;
    private static final byte EQUALS_SIGN = 61;
    private static final byte NEW_LINE = 10;
    private static final byte WHITE_SPACE_ENC = -5;
    private static final byte EQUALS_SIGN_ENC = -1;

    // ========== МЕТОДЫ ==========

    private static byte[] alphabet(io.netty.handler.codec.base64.Base64Dialect arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "dialect"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.alphabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] decodabet(io.netty.handler.codec.base64.Base64Dialect arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "dialect"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.decodabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean breakLines(io.netty.handler.codec.base64.Base64Dialect arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "dialect"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.breakLinesByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.base64.Base64.encode
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.base64.Base64Dialect arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.base64.Base64.breakLines, io.netty.handler.codec.base64.Base64.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.base64.Base64.encode
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0, boolean arg1, io.netty.handler.codec.base64.Base64Dialect arg2) {
        // Байткод инструкций: 24
        // Строковые константы: "src"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.base64.Base64.encode, io.netty.buffer.ByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.base64.Base64.encode
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, io.netty.handler.codec.base64.Base64Dialect arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.base64.Base64.breakLines, io.netty.handler.codec.base64.Base64.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.base64.Base64.encode
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, boolean arg3, io.netty.handler.codec.base64.Base64Dialect arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.ByteBuf.alloc, io.netty.handler.codec.base64.Base64.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, boolean arg3, io.netty.handler.codec.base64.Base64Dialect arg4, io.netty.buffer.ByteBufAllocator arg5) {
        // Байткод инструкций: 105
        // Строковые константы: "src", "dialect"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.codec.base64.Base64.encodedBufferSize, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.base64.Base64.alphabet и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void encode3to4(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, io.netty.buffer.ByteBuf arg3, int arg4, byte[] arg5) {
        // Байткод инструкций: 78
        // Вызовы методов: io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.getByte, io.netty.handler.codec.base64.Base64.toInt, io.netty.buffer.ByteBuf.getShort, io.netty.handler.codec.base64.Base64.toIntBE и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int encodedBufferSize(int arg0, boolean arg1) {
        // Байткод инструкций: 33
        // Числовые константы: 3, 3, -4, 76, 2147483647 и еще 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int toInt(byte arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int toIntBE(short arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 65280
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int toIntLE(short arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 65280
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int toIntBE(int arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 16711680, 65280
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int toIntLE(int arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 65280, 16711680
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void encode3to4BigEndian(int arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, byte[] arg4) {
        // Байткод инструкций: 105
        // Вызовы методов: io.netty.buffer.ByteBuf.setInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encode3to4LittleEndian(int arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, byte[] arg4) {
        // Байткод инструкций: 101
        // Числовые константы: 1023410176, 3997696, 1023410176
        // Вызовы методов: io.netty.buffer.ByteBuf.setInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.buffer.ByteBuf decode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.base64.Base64.decode
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf decode(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.base64.Base64Dialect arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "src"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.base64.Base64.decode, io.netty.buffer.ByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf decode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.base64.Base64.decode
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf decode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, io.netty.handler.codec.base64.Base64Dialect arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.alloc, io.netty.handler.codec.base64.Base64.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf decode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, io.netty.handler.codec.base64.Base64Dialect arg3, io.netty.buffer.ByteBufAllocator arg4) {
        // Байткод инструкций: 27
        // Строковые константы: "src", "dialect"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.codec.base64.Base64$Decoder.<init>, io.netty.handler.codec.base64.Base64$Decoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int decodedBufferSize(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private Base64() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static byte[] access$100(io.netty.handler.codec.base64.Base64Dialect arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.base64.Base64.decodabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
