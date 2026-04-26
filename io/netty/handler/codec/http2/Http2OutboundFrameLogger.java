package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2OutboundFrameLogger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2OutboundFrameLogger implements io.netty.handler.codec.http2.Http2FrameWriter {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2FrameWriter writer;
    private final io.netty.handler.codec.http2.Http2FrameLogger logger;

    // ========== МЕТОДЫ ==========

    public Http2OutboundFrameLogger(io.netty.handler.codec.http2.Http2FrameWriter arg0, io.netty.handler.codec.http2.Http2FrameLogger arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "writer", "logger"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer, io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture writeData(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logData, io.netty.handler.codec.http2.Http2FrameWriter.writeData
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logHeaders, io.netty.handler.codec.http2.Http2FrameWriter.writeHeaders
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7, io.netty.channel.ChannelPromise arg8) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logHeaders, io.netty.handler.codec.http2.Http2FrameWriter.writeHeaders
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePriority(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logPriority, io.netty.handler.codec.http2.Http2FrameWriter.writePriority
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeRstStream(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logRstStream, io.netty.handler.codec.http2.Http2FrameWriter.writeRstStream
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeSettings(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logSettings, io.netty.handler.codec.http2.Http2FrameWriter.writeSettings
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeSettingsAck(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logSettingsAck, io.netty.handler.codec.http2.Http2FrameWriter.writeSettingsAck
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePing(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logPingAck, io.netty.handler.codec.http2.Http2FrameLogger.logPing, io.netty.handler.codec.http2.Http2FrameWriter.writePing
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePushPromise(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logPushPromise, io.netty.handler.codec.http2.Http2FrameWriter.writePushPromise
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeGoAway(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3, io.netty.channel.ChannelPromise arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logGoAway, io.netty.handler.codec.http2.Http2FrameWriter.writeGoAway
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeWindowUpdate(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logWindowsUpdate, io.netty.handler.codec.http2.Http2FrameWriter.writeWindowUpdate
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameLogger.logUnknownFrame, io.netty.handler.codec.http2.Http2FrameWriter.writeFrame
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger$Direction.OUTBOUND, io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameWriter.close
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2FrameWriter$Configuration configuration() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameWriter.configuration
        // Доступ к полям: io.netty.handler.codec.http2.Http2OutboundFrameLogger.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
