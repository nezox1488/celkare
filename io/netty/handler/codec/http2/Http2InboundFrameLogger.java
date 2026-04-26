package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2InboundFrameLogger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2InboundFrameLogger implements io.netty.handler.codec.http2.Http2FrameReader {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2FrameReader reader;
    private final io.netty.handler.codec.http2.Http2FrameLogger logger;

    // ========== МЕТОДЫ ==========

    public Http2InboundFrameLogger(io.netty.handler.codec.http2.Http2FrameReader arg0, io.netty.handler.codec.http2.Http2FrameLogger arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "reader", "logger"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger.reader, io.netty.handler.codec.http2.Http2InboundFrameLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.<init>, io.netty.handler.codec.http2.Http2FrameReader.readFrame
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameReader.close
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2FrameReader$Configuration configuration() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameReader.configuration
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2FrameLogger access$000(io.netty.handler.codec.http2.Http2InboundFrameLogger arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
