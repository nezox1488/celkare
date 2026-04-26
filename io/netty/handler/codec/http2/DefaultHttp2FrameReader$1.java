package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2FrameReader$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DefaultHttp2FrameReader$1 extends io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation {

    // ========== ПОЛЯ ==========
    final int val$headersStreamId;
    final io.netty.channel.ChannelHandlerContext val$ctx;
    final int val$streamDependency;
    final short val$weight;
    final boolean val$exclusive;
    final int val$padding;
    final io.netty.handler.codec.http2.Http2Flags val$headersFlags;
    final io.netty.handler.codec.http2.DefaultHttp2FrameReader this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2FrameReader$1(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0, int arg1, io.netty.channel.ChannelHandlerContext arg2, int arg3, short arg4, boolean arg5, int arg6, io.netty.handler.codec.http2.Http2Flags arg7) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.this$0, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$headersStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$ctx, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$streamDependency, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$weight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getStreamId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$headersStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void processFragment(boolean arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.headersBlockBuilder, io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.addFragment, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.headers, io.netty.handler.codec.http2.Http2Flags.endOfStream
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$ctx, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$headersStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$streamDependency, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$weight, io.netty.handler.codec.http2.DefaultHttp2FrameReader$1.val$exclusive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
