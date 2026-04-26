package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameCodecBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2FrameCodecBuilder extends io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.http2.Http2FrameWriter frameWriter;

    // ========== МЕТОДЫ ==========

    Http2FrameCodecBuilder(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.<init>, io.netty.handler.codec.http2.Http2FrameCodecBuilder.server
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.http2.Http2FrameCodecBuilder forClient() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2FrameCodecBuilder forServer() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.codec.http2.Http2FrameCodecBuilder frameWriter(io.netty.handler.codec.http2.Http2FrameWriter arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "frameWriter"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodecBuilder.frameWriter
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

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder initialSettings(io.netty.handler.codec.http2.Http2Settings arg0) {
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

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder gracefulShutdownTimeoutMillis(long arg0) {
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

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder maxReservedStreams(int arg0) {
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

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder validateHeaders(boolean arg0) {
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

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder frameLogger(io.netty.handler.codec.http2.Http2FrameLogger arg0) {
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

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder encoderEnforceMaxConcurrentStreams(boolean arg0) {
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

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder headerSensitivityDetector(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.headerSensitivityDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder encoderIgnoreMaxHeaderListSize(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoderIgnoreMaxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameCodecBuilder initialHuffmanDecodeCapacity(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialHuffmanDecodeCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameCodec build() {
        // Байткод инструкций: 88
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.isServer, io.netty.handler.codec.http2.Http2FrameCodecBuilder.maxReservedStreams, io.netty.handler.codec.http2.DefaultHttp2Connection.<init>, io.netty.handler.codec.http2.Http2FrameCodecBuilder.initialSettings, io.netty.handler.codec.http2.Http2Settings.maxHeaderListSize и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodecBuilder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2FrameCodec build(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2Settings arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2ConnectionHandler build(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2Settings arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2ConnectionHandler build() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder initialHuffmanDecodeCapacity(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.initialHuffmanDecodeCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder encoderIgnoreMaxHeaderListSize(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.encoderIgnoreMaxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder headerSensitivityDetector(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.headerSensitivityDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder encoderEnforceMaxConcurrentStreams(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.encoderEnforceMaxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder frameLogger(io.netty.handler.codec.http2.Http2FrameLogger arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.frameLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder validateHeaders(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder maxReservedStreams(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.maxReservedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder gracefulShutdownTimeoutMillis(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.gracefulShutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder initialSettings(io.netty.handler.codec.http2.Http2Settings arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodecBuilder.initialSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
