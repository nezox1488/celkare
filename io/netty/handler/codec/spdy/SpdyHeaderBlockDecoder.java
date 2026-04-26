package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaderBlockDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class SpdyHeaderBlockDecoder {

    // ========== МЕТОДЫ ==========

    SpdyHeaderBlockDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder newInstance(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void decode(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.spdy.SpdyHeadersFrame arg2) throws java.lang.Exception;

    abstract void endHeaderBlock(io.netty.handler.codec.spdy.SpdyHeadersFrame arg0) throws java.lang.Exception;

    abstract void end();

}
