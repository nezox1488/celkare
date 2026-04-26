package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2ConnectionDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2ConnectionDecoder implements io.netty.handler.codec.http2.Http2ConnectionDecoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private io.netty.handler.codec.http2.Http2FrameListener internalFrameListener;
    private final io.netty.handler.codec.http2.Http2Connection connection;
    private io.netty.handler.codec.http2.Http2LifecycleManager lifecycleManager;
    private final io.netty.handler.codec.http2.Http2ConnectionEncoder encoder;
    private final io.netty.handler.codec.http2.Http2FrameReader frameReader;
    private io.netty.handler.codec.http2.Http2FrameListener listener;
    private final io.netty.handler.codec.http2.Http2PromisedRequestVerifier requestVerifier;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2ConnectionDecoder(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2FrameReader arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2PromisedRequestVerifier.ALWAYS_VERIFY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2ConnectionDecoder(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2FrameReader arg2, io.netty.handler.codec.http2.Http2PromisedRequestVerifier arg3) {
        // Байткод инструкций: 54
        // Строковые константы: "connection", "frameReader", "encoder" и еще 1
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$PrefaceFrameListener.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.flowController и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.internalFrameListener, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.connection, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.frameReader, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.encoder, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.requestVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lifecycleManager(io.netty.handler.codec.http2.Http2LifecycleManager arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "lifecycleManager"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.lifecycleManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Connection connection() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.handler.codec.http2.Http2LocalFlowController flowController() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.flowController
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void frameListener(io.netty.handler.codec.http2.Http2FrameListener arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "listener"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2FrameListener frameListener() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.codec.http2.Http2FrameListener internalFrameListener() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.internalFrameListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean prefaceReceived() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.getClass
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.internalFrameListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void decodeFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameReader.readFrame
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.frameReader, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.internalFrameListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Settings localSettings() {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.<init>, io.netty.handler.codec.http2.Http2FrameReader.configuration, io.netty.handler.codec.http2.Http2FrameReader$Configuration.headersConfiguration, io.netty.handler.codec.http2.Http2FrameReader$Configuration.frameSizePolicy, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.flowController и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.frameReader, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameReader.close
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.frameReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected long calculateMaxHeaderListSizeGoAway(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil.calculateMaxHeaderListSizeGoAway
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int unconsumedBytes(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.flowController, io.netty.handler.codec.http2.Http2LocalFlowController.unconsumedBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void onGoAwayRead0(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 44
        // Строковые константы: "lastStreamId MUST NOT increase..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.goAwayReceived, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.lastStreamKnownByPeer, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.connection, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void onUnknownFrame0(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameListener.onUnknownFrame
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.Http2Connection access$100(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.unconsumedBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.handler.codec.http2.Http2FrameListener access$300(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2LifecycleManager access$400(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.lifecycleManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2ConnectionEncoder access$500(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2FrameReader access$600(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.frameReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2PromisedRequestVerifier access$700(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.requestVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$800() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2FrameListener access$900(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.internalFrameListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2FrameListener access$902(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2FrameListener arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.internalFrameListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
