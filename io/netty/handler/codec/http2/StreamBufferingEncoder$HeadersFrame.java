package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/StreamBufferingEncoder$HeadersFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class StreamBufferingEncoder$HeadersFrame extends io.netty.handler.codec.http2.StreamBufferingEncoder$Frame {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.Http2Headers headers;
    final int streamDependency;
    final short weight;
    final boolean exclusive;
    final int padding;
    final boolean endOfStream;
    final io.netty.handler.codec.http2.StreamBufferingEncoder this$0;

    // ========== МЕТОДЫ ==========

    StreamBufferingEncoder$HeadersFrame(io.netty.handler.codec.http2.StreamBufferingEncoder arg0, io.netty.handler.codec.http2.Http2Headers arg1, int arg2, short arg3, boolean arg4, int arg5, boolean arg6, io.netty.channel.ChannelPromise arg7) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder$Frame.<init>
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.this$0, io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.headers, io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.streamDependency, io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.weight, io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.exclusive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void send(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.writeHeaders
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.this$0, io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.headers, io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.streamDependency, io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.weight, io.netty.handler.codec.http2.StreamBufferingEncoder$HeadersFrame.exclusive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
