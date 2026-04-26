package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksCommonUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SocksCommonUtils {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.socks.SocksRequest UNKNOWN_SOCKS_REQUEST;
    public static final io.netty.handler.codec.socks.SocksResponse UNKNOWN_SOCKS_RESPONSE;
    private static final char ipv6hextetSeparator = 58;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private SocksCommonUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String ipv6toStr(byte[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.StringBuilder.<init>, io.netty.handler.codec.socks.SocksCommonUtils.ipv6toStr, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.socks.SocksCommonUtils.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void ipv6toStr(java.lang.StringBuilder arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.socks.SocksCommonUtils.appendHextet, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendHextet(java.lang.StringBuilder arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.StringUtil.toHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String readUsAscii(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.toString, io.netty.buffer.ByteBuf.skipBytes
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
