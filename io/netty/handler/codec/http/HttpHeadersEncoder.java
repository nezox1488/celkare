package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpHeadersEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HttpHeadersEncoder {

    // ========== ПОЛЯ ==========
    private static final int COLON_AND_SPACE_SHORT = 14880;

    // ========== МЕТОДЫ ==========

    private HttpHeadersEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void encoderHeader(java.lang.CharSequence arg0, java.lang.CharSequence arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.CharSequence.length, io.netty.buffer.ByteBuf.ensureWritable, io.netty.buffer.ByteBuf.writerIndex, io.netty.handler.codec.http.HttpHeadersEncoder.writeAscii, io.netty.buffer.ByteBufUtil.setShortBE и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeAscii(io.netty.buffer.ByteBuf arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.CharSequence.length, io.netty.buffer.ByteBufUtil.copy, io.netty.buffer.ByteBuf.setCharSequence
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
