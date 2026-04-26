package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2InboundFrameLogger$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Http2InboundFrameLogger$1 implements io.netty.handler.codec.http2.Http2FrameListener {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.Http2FrameListener val$listener;
    final io.netty.handler.codec.http2.Http2InboundFrameLogger this$0;

    // ========== МЕТОДЫ ==========

    Http2InboundFrameLogger$1(io.netty.handler.codec.http2.Http2InboundFrameLogger arg0, io.netty.handler.codec.http2.Http2FrameListener arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int onDataRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logData, io.netty.handler.codec.http2.Http2FrameListener.onDataRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logHeaders, io.netty.handler.codec.http2.Http2FrameListener.onHeadersRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logHeaders, io.netty.handler.codec.http2.Http2FrameListener.onHeadersRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPriorityRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logPriority, io.netty.handler.codec.http2.Http2FrameListener.onPriorityRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRstStreamRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logRstStream, io.netty.handler.codec.http2.Http2FrameListener.onRstStreamRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsAckRead(io.netty.channel.ChannelHandlerContext arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logSettingsAck, io.netty.handler.codec.http2.Http2FrameListener.onSettingsAckRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsRead(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logSettings, io.netty.handler.codec.http2.Http2FrameListener.onSettingsRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPingRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logPing, io.netty.handler.codec.http2.Http2FrameListener.onPingRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPingAckRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logPingAck, io.netty.handler.codec.http2.Http2FrameListener.onPingAckRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPushPromiseRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logPushPromise, io.netty.handler.codec.http2.Http2FrameListener.onPushPromiseRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onGoAwayRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logGoAway, io.netty.handler.codec.http2.Http2FrameListener.onGoAwayRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onWindowUpdateRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logWindowsUpdate, io.netty.handler.codec.http2.Http2FrameListener.onWindowUpdateRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onUnknownFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2InboundFrameLogger.access$000, io.netty.handler.codec.http2.Http2FrameLogger.logUnknownFrame, io.netty.handler.codec.http2.Http2FrameListener.onUnknownFrame
        // Доступ к полям: io.netty.handler.codec.http2.Http2InboundFrameLogger$1.this$0, io.netty.handler.codec.http2.Http2FrameLogger$Direction.INBOUND, io.netty.handler.codec.http2.Http2InboundFrameLogger$1.val$listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
