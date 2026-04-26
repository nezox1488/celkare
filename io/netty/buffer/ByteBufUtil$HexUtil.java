package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufUtil$HexUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ByteBufUtil$HexUtil {

    // ========== ПОЛЯ ==========
    private static final char[] BYTE2CHAR;
    private static final char[] HEXDUMP_TABLE;
    private static final java.lang.String[] HEXPADDING;
    private static final java.lang.String[] HEXDUMP_ROWPREFIXES;
    private static final java.lang.String[] BYTE2HEX;
    private static final java.lang.String[] BYTEPADDING;

    // ========== МЕТОДЫ ==========

    private ByteBufUtil$HexUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String hexDump(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 56
        // Строковые константы: "length: ", ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.getUnsignedByte и другие...
        // Доступ к полям: io.netty.buffer.ByteBufUtil$HexUtil.HEXDUMP_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String hexDump(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 58
        // Строковые константы: "length: ", ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: io.netty.buffer.ByteBufUtil$HexUtil.HEXDUMP_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String prettyHexDump(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 36
        // Строковые константы: ""
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.buffer.ByteBufUtil$HexUtil.appendPrettyHexDump, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void appendPrettyHexDump(java.lang.StringBuilder arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 209
        // Строковые константы: "expected: 0 <= offset(", ") <= offset + length(", ") <= buf.capacity(" и еще 6
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE, io.netty.buffer.ByteBufUtil$HexUtil.BYTE2HEX, io.netty.buffer.ByteBufUtil$HexUtil.BYTE2CHAR, io.netty.buffer.ByteBufUtil$HexUtil.HEXPADDING, io.netty.buffer.ByteBufUtil$HexUtil.BYTEPADDING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendHexDumpRowPrefix(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 39
        // Числовые константы: 4294967295, 4294967296
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.Long.toHexString, java.lang.StringBuilder.length, java.lang.StringBuilder.setCharAt
        // Доступ к полям: io.netty.buffer.ByteBufUtil$HexUtil.HEXDUMP_ROWPREFIXES, io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String access$000(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufUtil$HexUtil.hexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$100(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufUtil$HexUtil.hexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$200(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufUtil$HexUtil.prettyHexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(java.lang.StringBuilder arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil$HexUtil.appendPrettyHexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
