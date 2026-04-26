package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2FrameWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2FrameWriter implements io.netty.handler.codec.http2.Http2FrameWriter, io.netty.handler.codec.http2.Http2FrameSizePolicy, io.netty.handler.codec.http2.Http2FrameWriter$Configuration {

    // ========== ПОЛЯ ==========
    private static final java.lang.String STREAM_ID = "Stream ID";
    private static final java.lang.String STREAM_DEPENDENCY = "Stream Dependency";
    private static final io.netty.buffer.ByteBuf ZERO_BUFFER;
    private final io.netty.handler.codec.http2.Http2HeadersEncoder headersEncoder;
    private int maxFrameSize;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2FrameWriter() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2FrameWriter(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2FrameWriter(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2FrameWriter(io.netty.handler.codec.http2.Http2HeadersEncoder arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.headersEncoder, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.maxFrameSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2FrameWriter$Configuration configuration() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2HeadersEncoder$Configuration headersConfiguration() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2HeadersEncoder.configuration
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.headersEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameSizePolicy frameSizePolicy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void maxFrameSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Строковые константы: "Invalid MAX_FRAME_SIZE specifi..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil.isMaxFrameSizeValid, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.maxFrameSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int maxFrameSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.maxFrameSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture writeData(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 338
        // Строковые константы: "Stream ID"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamId, io.netty.handler.codec.http2.Http2CodecUtil.verifyPadding и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.maxFrameSize, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.ZERO_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.writeHeadersInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7, io.netty.channel.ChannelPromise arg8) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.writeHeadersInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePriority(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 54
        // Строковые константы: "Stream ID", "Stream Dependency"
        // Числовые константы: 2147483648
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyWeight, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.http2.Http2Flags.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeRstStream(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 36
        // Строковые константы: "Stream ID"
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyErrorCode, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.http2.Http2Flags.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeSettings(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "settings"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2Settings.size, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.http2.Http2Flags.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeSettingsAck(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.http2.Http2Flags.<init>, io.netty.handler.codec.http2.Http2Flags.ack, io.netty.handler.codec.http2.Http2CodecUtil.writeFrameHeaderInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePing(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.codec.http2.Http2Flags.<init>, io.netty.handler.codec.http2.Http2Flags.ack, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.http2.Http2CodecUtil.writeFrameHeaderInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePushPromise(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 182
        // Строковые константы: "Stream ID", "Promised Stream ID"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamId, io.netty.handler.codec.http2.Http2CodecUtil.verifyPadding и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.headersEncoder, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.maxFrameSize, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.ZERO_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeGoAway(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3, io.netty.channel.ChannelPromise arg4) {
        // Байткод инструкций: 99
        // Строковые константы: "Last Stream ID"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamOrConnectionId, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyErrorCode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeWindowUpdate(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 35
        // Строковые константы: "Stream ID"
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamOrConnectionId, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyWindowSizeIncrement, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.http2.Http2Flags.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 82
        // Строковые константы: "Stream ID"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamOrConnectionId, io.netty.channel.ChannelHandlerContext.alloc и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture writeHeadersInternal(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4, boolean arg5, int arg6, short arg7, boolean arg8, io.netty.channel.ChannelPromise arg9) {
        // Байткод инструкций: 211
        // Строковые константы: "Stream ID", "Stream Dependency"
        // Числовые константы: 2147483648
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamId, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.verifyStreamOrConnectionId и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.headersEncoder, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.maxFrameSize, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.ZERO_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture writeContinuationFrames(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator arg4) {
        // Байткод инструкций: 147
        // Строковые константы: "Padding [", "] is too large for max frame s...", "]"
        // Вызовы методов: io.netty.handler.codec.http2.Http2Flags.<init>, io.netty.handler.codec.http2.Http2Flags.paddingPresent, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameWriter.maxFrameSize, io.netty.handler.codec.http2.DefaultHttp2FrameWriter.ZERO_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int paddingBytes(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void writePaddingLength(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void verifyStreamId(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Строковые константы: " must be > 0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void verifyStreamOrConnectionId(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Строковые константы: " must be >= 0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void verifyWeight(short arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Invalid weight: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void verifyErrorCode(long arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Invalid errorCode: "
        // Числовые константы: 4294967295
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void verifyWindowSizeIncrement(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "WindowSizeIncrement must be >=..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void verifyPingPayload(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Opaque data must be 8 bytes"
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
