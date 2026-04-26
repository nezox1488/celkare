package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaderBlockEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class SpdyHeaderBlockEncoder {

    // ========== МЕТОДЫ ==========

    SpdyHeaderBlockEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder newInstance(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.<init>, io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.spdy.SpdyHeadersFrame arg1) throws java.lang.Exception;

    abstract void end();

}
