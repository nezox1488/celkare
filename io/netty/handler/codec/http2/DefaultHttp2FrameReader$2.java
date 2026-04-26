package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2FrameReader$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DefaultHttp2FrameReader$2 extends io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation {

    // ========== ПОЛЯ ==========
    final int val$headersStreamId;
    final io.netty.channel.ChannelHandlerContext val$ctx;
    final int val$padding;
    final io.netty.handler.codec.http2.Http2Flags val$headersFlags;
    final io.netty.handler.codec.http2.DefaultHttp2FrameReader this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2FrameReader$2(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0, int arg1, io.netty.channel.ChannelHandlerContext arg2, int arg3, io.netty.handler.codec.http2.Http2Flags arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.this$0, io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$headersStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$ctx, io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$padding, io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$headersFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getStreamId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$headersStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void processFragment(boolean arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.headersBlockBuilder, io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.addFragment, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.headers, io.netty.handler.codec.http2.Http2Flags.endOfStream
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$ctx, io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$headersStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$padding, io.netty.handler.codec.http2.DefaultHttp2FrameReader$2.val$headersFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
