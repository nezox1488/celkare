package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2Connection$DefaultStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DefaultHttp2Connection$DefaultStream implements io.netty.handler.codec.http2.Http2Stream {

    // ========== ПОЛЯ ==========
    private static final byte META_STATE_SENT_RST = 1;
    private static final byte META_STATE_SENT_HEADERS = 2;
    private static final byte META_STATE_SENT_TRAILERS = 4;
    private static final byte META_STATE_SENT_PUSHPROMISE = 8;
    private static final byte META_STATE_RECV_HEADERS = 16;
    private static final byte META_STATE_RECV_TRAILERS = 32;
    private final int field4;
    private final io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream$PropertyMap properties;
    private io.netty.handler.codec.http2.Http2Stream$State state;
    private byte metaState;
    final io.netty.handler.codec.http2.DefaultHttp2Connection this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2Connection$DefaultStream(io.netty.handler.codec.http2.DefaultHttp2Connection arg0, int arg1, io.netty.handler.codec.http2.Http2Stream$State arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream$PropertyMap.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.properties, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.id, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int method10() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final io.netty.handler.codec.http2.Http2Stream$State state() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isResetSent() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2Stream resetSent() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Stream headersSent(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.isHeadersSent
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isHeadersSent() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTrailersSent() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2Stream headersReceived(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.isHeadersReceived
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isHeadersReceived() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTrailersReceived() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2Stream pushPromiseSent() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPushPromiseSent() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.metaState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Object setProperty(io.netty.handler.codec.http2.Http2Connection$PropertyKey arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection.verifyKey, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream$PropertyMap.add
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.properties, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getProperty(io.netty.handler.codec.http2.Http2Connection$PropertyKey arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection.verifyKey, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream$PropertyMap.get
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.properties, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object removeProperty(io.netty.handler.codec.http2.Http2Connection$PropertyKey arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection.verifyKey, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream$PropertyMap.remove
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.properties, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Stream open(boolean arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 25
        // Строковые константы: "Maximum active streams violate..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.isLocal, io.netty.handler.codec.http2.DefaultHttp2Connection.activeState, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.createdBy, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.canOpenStream, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.id, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.state, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void activate() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.headersSent, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.headersReceived, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.activate
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.state, io.netty.handler.codec.http2.Http2Stream$State.HALF_CLOSED_LOCAL, io.netty.handler.codec.http2.Http2Stream$State.HALF_CLOSED_REMOTE, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.codec.http2.Http2Stream close(java.util.Iterator arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.createdBy, io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.deactivate
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.state, io.netty.handler.codec.http2.Http2Stream$State.CLOSED, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.numStreams, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Stream close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Stream closeLocalSide() {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream$State.ordinal, io.netty.handler.codec.http2.DefaultHttp2Connection.notifyHalfClosed, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.close
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$3.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.state, io.netty.handler.codec.http2.Http2Stream$State.HALF_CLOSED_LOCAL, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Stream closeRemoteSide() {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream$State.ordinal, io.netty.handler.codec.http2.DefaultHttp2Connection.notifyHalfClosed, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.close
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$3.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.state, io.netty.handler.codec.http2.Http2Stream$State.HALF_CLOSED_REMOTE, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint createdBy() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.isValidStreamId
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.id, io.netty.handler.codec.http2.DefaultHttp2Connection.remoteEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final boolean isLocal() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.isValidStreamId
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
