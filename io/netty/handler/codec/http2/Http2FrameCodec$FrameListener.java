package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameCodec$FrameListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Http2FrameCodec$FrameListener implements io.netty.handler.codec.http2.Http2FrameListener {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.Http2FrameCodec this$0;

    // ========== МЕТОДЫ ==========

    private Http2FrameCodec$FrameListener(io.netty.handler.codec.http2.Http2FrameCodec arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onUnknownFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2UnknownFrame.<init>, io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.requireStream, io.netty.handler.codec.http2.DefaultHttp2UnknownFrame.stream, io.netty.handler.codec.http2.DefaultHttp2UnknownFrame.retain, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsRead(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2SettingsFrame.<init>, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPingRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2PingFrame.<init>, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPingAckRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2PingFrame.<init>, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRstStreamRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.<init>, io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.requireStream, io.netty.handler.codec.http2.DefaultHttp2ResetFrame.stream, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onWindowUpdateRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2WindowUpdateFrame.<init>, io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.requireStream, io.netty.handler.codec.http2.DefaultHttp2WindowUpdateFrame.stream, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.onHeadersRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.<init>, io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.requireStream, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.stream, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int onDataRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2DataFrame.<init>, io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.requireStream, io.netty.handler.codec.http2.DefaultHttp2DataFrame.stream, io.netty.handler.codec.http2.DefaultHttp2DataFrame.retain, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void onGoAwayRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2GoAwayFrame.<init>, io.netty.handler.codec.http2.DefaultHttp2GoAwayFrame.retain, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2Frame
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPriorityRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsAckRead(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPushPromiseRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http2.Http2FrameStream requireStream(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Stream object required for ide..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2FrameCodec.access$300, io.netty.handler.codec.http2.Http2Stream.getProperty, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Http2FrameCodec$FrameListener(io.netty.handler.codec.http2.Http2FrameCodec arg0, io.netty.handler.codec.http2.Http2FrameCodec$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
