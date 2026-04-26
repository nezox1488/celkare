package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameLogger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2FrameLogger extends io.netty.channel.ChannelHandlerAdapter {

    // ========== ПОЛЯ ==========
    private static final int BUFFER_LENGTH_THRESHOLD = 64;
    private final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.util.internal.logging.InternalLogLevel level;

    // ========== МЕТОДЫ ==========

    public Http2FrameLogger(io.netty.handler.logging.LogLevel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.logging.LogLevel.toInternalLevel, io.netty.util.internal.logging.InternalLoggerFactory.getInstance, io.netty.handler.codec.http2.Http2FrameLogger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2FrameLogger(io.netty.handler.logging.LogLevel arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.logging.LogLevel.toInternalLevel, io.netty.util.internal.logging.InternalLoggerFactory.getInstance, io.netty.handler.codec.http2.Http2FrameLogger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2FrameLogger(io.netty.handler.logging.LogLevel arg0, java.lang.Class arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.logging.LogLevel.toInternalLevel, io.netty.util.internal.logging.InternalLoggerFactory.getInstance, io.netty.handler.codec.http2.Http2FrameLogger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Http2FrameLogger(io.netty.util.internal.logging.InternalLogLevel arg0, io.netty.util.internal.logging.InternalLogger arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "level", "logger"
        // Вызовы методов: io.netty.channel.ChannelHandlerAdapter.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.level, io.netty.handler.codec.http2.Http2FrameLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logData(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, int arg2, io.netty.buffer.ByteBuf arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 46
        // Строковые константы: "{} {} DATA: streamId={} paddin..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, java.lang.Boolean.valueOf, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logHeaders(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 38
        // Строковые константы: "{} {} HEADERS: streamId={} hea..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, java.lang.Boolean.valueOf, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logHeaders(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4, short arg5, boolean arg6, int arg7, boolean arg8) {
        // Байткод инструкций: 53
        // Строковые константы: "{} {} HEADERS: streamId={} hea..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, java.lang.Short.valueOf, java.lang.Boolean.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logPriority(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, int arg2, int arg3, short arg4, boolean arg5) {
        // Байткод инструкций: 39
        // Строковые константы: "{} {} PRIORITY: streamId={} st..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, java.lang.Short.valueOf, java.lang.Boolean.valueOf
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logRstStream(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, int arg2, long arg3) {
        // Байткод инструкций: 29
        // Строковые константы: "{} {} RST_STREAM: streamId={} ..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, java.lang.Long.valueOf, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logSettingsAck(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "{} {} SETTINGS: ack=true"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logSettings(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.handler.codec.http2.Http2Settings arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "{} {} SETTINGS: ack=false sett..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logPing(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, long arg2) {
        // Байткод инструкций: 24
        // Строковые константы: "{} {} PING: ack=false bytes={}"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Long.valueOf, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logPingAck(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, long arg2) {
        // Байткод инструкций: 24
        // Строковые константы: "{} {} PING: ack=true bytes={}"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Long.valueOf, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logPushPromise(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, int arg2, int arg3, io.netty.handler.codec.http2.Http2Headers arg4, int arg5) {
        // Байткод инструкций: 38
        // Строковые константы: "{} {} PUSH_PROMISE: streamId={..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logGoAway(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, int arg2, long arg3, io.netty.buffer.ByteBuf arg4) {
        // Байткод инструкций: 41
        // Строковые константы: "{} {} GO_AWAY: lastStreamId={}..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, java.lang.Long.valueOf, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logWindowsUpdate(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // Строковые константы: "{} {} WINDOW_UPDATE: streamId=..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logUnknownFrame(io.netty.handler.codec.http2.Http2FrameLogger$Direction arg0, io.netty.channel.ChannelHandlerContext arg1, byte arg2, int arg3, io.netty.handler.codec.http2.Http2Flags arg4, io.netty.buffer.ByteBuf arg5) {
        // Байткод инструкций: 49
        // Строковые константы: "{} {} UNKNOWN: frameType={} st..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http2.Http2FrameLogger$Direction.name, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Flags.value, java.lang.Short.valueOf
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String toString(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "", "..."
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.isEnabled, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufUtil.hexDump, java.lang.Math.min, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameLogger.logger, io.netty.handler.codec.http2.Http2FrameLogger.level, io.netty.util.internal.logging.InternalLogLevel.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
