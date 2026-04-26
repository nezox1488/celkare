package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaderBlockRawEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyHeaderBlockRawEncoder extends io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder {

    // ========== ПОЛЯ ==========
    private final int version;

    // ========== МЕТОДЫ ==========

    public SpdyHeaderBlockRawEncoder(io.netty.handler.codec.spdy.SpdyVersion arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "version"
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.spdy.SpdyVersion.getVersion
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setLengthField(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeLengthField(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.spdy.SpdyHeadersFrame arg1) throws java.lang.Exception {
        // Байткод инструкций: 128
        // Строковые константы: "header block contains too many...", "header exceeds allowable lengt..."
        // Числовые константы: 65535, 65535
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeadersFrame.headers, io.netty.handler.codec.spdy.SpdyHeaders.names, java.util.Set.size, java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBufAllocator.heapBuffer и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void end() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
