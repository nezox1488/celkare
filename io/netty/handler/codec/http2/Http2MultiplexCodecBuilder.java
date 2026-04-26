package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2MultiplexCodecBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2MultiplexCodecBuilder extends io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder {

    // ========== ПОЛЯ ==========
    final io.netty.channel.ChannelHandler childHandler;

    // ========== МЕТОДЫ ==========

    Http2MultiplexCodecBuilder(boolean arg0, io.netty.channel.ChannelHandler arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "childHandler"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.<init>, io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.server, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.checkSharable
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.childHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.channel.ChannelHandler checkSharable(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "The handler must be Sharable"
        // Вызовы методов: io.netty.channel.ChannelHandlerAdapter.isSharable, java.lang.Object.getClass, java.lang.Class.isAnnotationPresent, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2MultiplexCodecBuilder forClient(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2MultiplexCodecBuilder forServer(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings initialSettings() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder initialSettings(io.netty.handler.codec.http2.Http2Settings arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long gracefulShutdownTimeoutMillis() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.gracefulShutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder gracefulShutdownTimeoutMillis(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.gracefulShutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isServer() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.isServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int maxReservedStreams() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.maxReservedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder maxReservedStreams(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.maxReservedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValidateHeaders() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.isValidateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder validateHeaders(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameLogger frameLogger() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder frameLogger(io.netty.handler.codec.http2.Http2FrameLogger arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean encoderEnforceMaxConcurrentStreams() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoderEnforceMaxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder encoderEnforceMaxConcurrentStreams(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoderEnforceMaxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector headerSensitivityDetector() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.headerSensitivityDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder headerSensitivityDetector(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.headerSensitivityDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder encoderIgnoreMaxHeaderListSize(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoderIgnoreMaxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodecBuilder initialHuffmanDecodeCapacity(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialHuffmanDecodeCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2MultiplexCodec build() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2MultiplexCodec build(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2Settings arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.childHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2ConnectionHandler build(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2Settings arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2ConnectionHandler build() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder initialHuffmanDecodeCapacity(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.initialHuffmanDecodeCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder encoderIgnoreMaxHeaderListSize(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.encoderIgnoreMaxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder headerSensitivityDetector(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.headerSensitivityDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder encoderEnforceMaxConcurrentStreams(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.encoderEnforceMaxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder frameLogger(io.netty.handler.codec.http2.Http2FrameLogger arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.frameLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder validateHeaders(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder maxReservedStreams(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.maxReservedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder gracefulShutdownTimeoutMillis(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.gracefulShutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder initialSettings(io.netty.handler.codec.http2.Http2Settings arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodecBuilder.initialSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
