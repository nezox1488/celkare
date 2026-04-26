package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/AbstractHttp2ConnectionHandlerBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractHttp2ConnectionHandlerBuilder {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector DEFAULT_HEADER_SENSITIVITY_DETECTOR;
    private io.netty.handler.codec.http2.Http2Settings initialSettings;
    private io.netty.handler.codec.http2.Http2FrameListener frameListener;
    private long gracefulShutdownTimeoutMillis;
    private java.lang.Boolean isServer;
    private java.lang.Integer maxReservedStreams;
    private io.netty.handler.codec.http2.Http2Connection connection;
    private io.netty.handler.codec.http2.Http2ConnectionDecoder decoder;
    private io.netty.handler.codec.http2.Http2ConnectionEncoder encoder;
    private java.lang.Boolean validateHeaders;
    private io.netty.handler.codec.http2.Http2FrameLogger frameLogger;
    private io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector headerSensitivityDetector;
    private java.lang.Boolean encoderEnforceMaxConcurrentStreams;
    private java.lang.Boolean encoderIgnoreMaxHeaderListSize;
    private int initialHuffmanDecodeCapacity;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public AbstractHttp2ConnectionHandlerBuilder() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.Http2Settings.defaultSettings
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialSettings, io.netty.handler.codec.http2.Http2CodecUtil.DEFAULT_GRACEFUL_SHUTDOWN_TIMEOUT_MILLIS, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.gracefulShutdownTimeoutMillis, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialHuffmanDecodeCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http2.Http2Settings initialSettings() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder initialSettings(io.netty.handler.codec.http2.Http2Settings arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "settings"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2FrameListener frameListener() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder frameListener(io.netty.handler.codec.http2.Http2FrameListener arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "frameListener"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long gracefulShutdownTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.gracefulShutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder gracefulShutdownTimeoutMillis(long arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "gracefulShutdownTimeoutMillis:...", " (expected: -1 for indefinite ..."
        // Числовые константы: -1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.gracefulShutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isServer() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Boolean.booleanValue
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.isServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder server(boolean arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "server", "connection", "server" и еще 3
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceConstraint, java.lang.Boolean.valueOf, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.connection, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.decoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.isServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int maxReservedStreams() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.intValue
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.maxReservedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder maxReservedStreams(int arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "server", "connection", "server" и еще 4
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceConstraint, io.netty.util.internal.ObjectUtil.checkPositiveOrZero, java.lang.Integer.valueOf, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.connection, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.decoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.maxReservedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2Connection connection() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder connection(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "connection", "maxReservedStreams", "connection" и еще 6
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceConstraint, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.maxReservedStreams, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.isServer, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.decoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2ConnectionDecoder decoder() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2ConnectionEncoder encoder() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder codec(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "codec", "server", "codec" и еще 14
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceConstraint, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2ConnectionDecoder.connection, io.netty.handler.codec.http2.Http2ConnectionEncoder.connection, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.isServer, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.maxReservedStreams, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.connection, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameLogger, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isValidateHeaders() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Boolean.booleanValue
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder validateHeaders(boolean arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "validateHeaders"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceNonCodecConstraints, java.lang.Boolean.valueOf, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2FrameLogger frameLogger() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder frameLogger(io.netty.handler.codec.http2.Http2FrameLogger arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "frameLogger", "frameLogger"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceNonCodecConstraints, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean encoderEnforceMaxConcurrentStreams() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Boolean.booleanValue
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoderEnforceMaxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder encoderEnforceMaxConcurrentStreams(boolean arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "encoderEnforceMaxConcurrentStr..."
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceNonCodecConstraints, java.lang.Boolean.valueOf, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoderEnforceMaxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector headerSensitivityDetector() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.headerSensitivityDetector, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.DEFAULT_HEADER_SENSITIVITY_DETECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder headerSensitivityDetector(io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "headerSensitivityDetector", "headerSensitivityDetector"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceNonCodecConstraints, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.headerSensitivityDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder encoderIgnoreMaxHeaderListSize(boolean arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "encoderIgnoreMaxHeaderListSize"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceNonCodecConstraints, java.lang.Boolean.valueOf, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoderIgnoreMaxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder initialHuffmanDecodeCapacity(int arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "initialHuffmanDecodeCapacity", "initialHuffmanDecodeCapacity"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceNonCodecConstraints, io.netty.util.internal.ObjectUtil.checkPositive, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.self
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialHuffmanDecodeCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http2.Http2ConnectionHandler build() {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.buildFromCodec, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.isServer, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.maxReservedStreams, io.netty.handler.codec.http2.DefaultHttp2Connection.<init>
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.$assertionsDisabled, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.decoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.Http2ConnectionHandler buildFromConnection(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 112
        // Строковые константы: "encoderEnforceMaxConcurrentStr...", " not supported for server"
        // Числовые константы: 8192
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.maxHeaderListSize, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.isValidateHeaders, java.lang.Long.longValue, io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameReader.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialSettings, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialHuffmanDecodeCapacity, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoderIgnoreMaxHeaderListSize, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.Http2ConnectionHandler buildFromCodec(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "failed to build a Http2Connect..."
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.build, io.netty.handler.codec.http2.Http2ConnectionEncoder.close, io.netty.handler.codec.http2.Http2ConnectionDecoder.close, java.lang.IllegalStateException.<init>, io.netty.handler.codec.http2.Http2ConnectionHandler.gracefulShutdownTimeoutMillis
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.initialSettings, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.gracefulShutdownTimeoutMillis, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.frameListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.handler.codec.http2.Http2ConnectionHandler build(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2Settings arg2) throws java.lang.Exception;

    protected final io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder self() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void enforceNonCodecConstraints(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "server/connection", "server/connection"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.enforceConstraint
        // Доступ к полям: io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.decoder, io.netty.handler.codec.http2.AbstractHttp2ConnectionHandlerBuilder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void enforceConstraint(java.lang.String arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Строковые константы: "() cannot be called because ", "() has been called already."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
