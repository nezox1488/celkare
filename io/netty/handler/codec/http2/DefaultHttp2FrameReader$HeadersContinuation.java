package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2FrameReader$HeadersContinuation.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class DefaultHttp2FrameReader$HeadersContinuation {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder builder;
    final io.netty.handler.codec.http2.DefaultHttp2FrameReader this$0;

    // ========== МЕТОДЫ ==========

    private DefaultHttp2FrameReader$HeadersContinuation(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.this$0, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract int getStreamId();

    abstract void processFragment(boolean arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception;

    final io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder headersBlockBuilder() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.close
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultHttp2FrameReader$HeadersContinuation(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
