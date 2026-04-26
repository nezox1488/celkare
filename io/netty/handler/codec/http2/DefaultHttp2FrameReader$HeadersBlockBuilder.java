package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2FrameReader$HeadersBlockBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2FrameReader$HeadersBlockBuilder {

    // ========== ПОЛЯ ==========
    private io.netty.buffer.ByteBuf headerBlock;
    final io.netty.handler.codec.http2.DefaultHttp2FrameReader this$0;

    // ========== МЕТОДЫ ==========

    protected DefaultHttp2FrameReader$HeadersBlockBuilder(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void headerSizeExceeded() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.close, io.netty.handler.codec.http2.DefaultHttp2FrameReader.access$100, io.netty.handler.codec.http2.Http2HeadersDecoder.configuration, io.netty.handler.codec.http2.Http2HeadersDecoder$Configuration.maxHeaderListSizeGoAway, io.netty.handler.codec.http2.Http2CodecUtil.headerListSizeExceeded
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void addFragment(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBufAllocator arg1, boolean arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 96
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http2.DefaultHttp2FrameReader.access$100, io.netty.handler.codec.http2.Http2HeadersDecoder.configuration, io.netty.handler.codec.http2.Http2HeadersDecoder$Configuration.maxHeaderListSizeGoAway, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.headerSizeExceeded и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.headerBlock, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.codec.http2.Http2Headers headers() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.access$100, io.netty.handler.codec.http2.DefaultHttp2FrameReader.access$200, io.netty.handler.codec.http2.Http2HeadersDecoder.decodeHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.close
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.this$0, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.headerBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void close() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.release, io.netty.handler.codec.http2.DefaultHttp2FrameReader.access$302
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.headerBlock, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersBlockBuilder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
