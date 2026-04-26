package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2FrameReader$3.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DefaultHttp2FrameReader$3 extends io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation {

    // ========== ПОЛЯ ==========
    final int val$pushPromiseStreamId;
    final io.netty.channel.ChannelHandlerContext val$ctx;
    final int val$promisedStreamId;
    final int val$padding;
    final io.netty.handler.codec.http2.DefaultHttp2FrameReader this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2FrameReader$3(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0, int arg1, io.netty.channel.ChannelHandlerContext arg2, int arg3, int arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.this$0, io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$pushPromiseStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$ctx, io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$promisedStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getStreamId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$pushPromiseStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void processFragment(boolean arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.headersBlockBuilder, io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.addFragment, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.headers, io.netty.handler.codec.http2.Http2FrameListener.onPushPromiseRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$ctx, io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$pushPromiseStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$promisedStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.val$padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
