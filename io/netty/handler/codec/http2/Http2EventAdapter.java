package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2EventAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2EventAdapter implements io.netty.handler.codec.http2.Http2Connection$Listener, io.netty.handler.codec.http2.Http2FrameListener {

    // ========== МЕТОДЫ ==========

    public Http2EventAdapter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int onDataRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPriorityRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRstStreamRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsAckRead(io.netty.channel.ChannelHandlerContext arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsRead(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPingRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPingAckRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPushPromiseRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onGoAwayRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onWindowUpdateRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onUnknownFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamAdded(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamActive(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamHalfClosed(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamClosed(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamRemoved(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onGoAwaySent(int arg0, long arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onGoAwayReceived(int arg0, long arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
