package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2Connection$DefaultEndpoint.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2Connection$DefaultEndpoint implements io.netty.handler.codec.http2.Http2Connection$Endpoint {

    // ========== ПОЛЯ ==========
    private final boolean server;
    private int nextStreamIdToCreate;
    private int nextReservationStreamId;
    private int lastStreamKnownByPeer;
    private boolean pushToAllowed;
    private io.netty.handler.codec.http2.Http2FlowController flowController;
    private int maxStreams;
    private int maxActiveStreams;
    private final int maxReservedStreams;
    int numActiveStreams;
    int numStreams;
    static final boolean $assertionsDisabled;
    final io.netty.handler.codec.http2.DefaultHttp2Connection this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2Connection$DefaultEndpoint(io.netty.handler.codec.http2.DefaultHttp2Connection arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "maxReservedStreams"
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkPositiveOrZero, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.updateMaxStreams и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.lastStreamKnownByPeer, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.pushToAllowed, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.server, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.nextStreamIdToCreate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int incrementAndGetNextStreamId() {
        // Байткод инструкций: 16
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.nextReservationStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void incrementExpectedStreamId(int arg0) {
        // Байткод инструкций: 23
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.nextReservationStreamId, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.nextStreamIdToCreate, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.numStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValidStreamId(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.server
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean mayHaveCreatedStream(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.isValidStreamId, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.lastStreamCreated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canOpenStream() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.numActiveStreams, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.maxActiveStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream createStream(int arg0, boolean arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.isLocal, io.netty.handler.codec.http2.DefaultHttp2Connection.activeState, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.checkNewStreamAllowed, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.<init>, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.incrementExpectedStreamId
        // Доступ к полям: io.netty.handler.codec.http2.Http2Stream$State.IDLE, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean created(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.createdBy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isServer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.server
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream reservePushStream(int arg0, io.netty.handler.codec.http2.Http2Stream arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 76
        // Строковые константы: "Parent stream missing", "Stream %d is not open for send...", "Server push not allowed to opp..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.isLocal, io.netty.handler.codec.http2.Http2Stream.state, io.netty.handler.codec.http2.Http2Stream$State.localSideOpen, io.netty.handler.codec.http2.Http2Stream$State.remoteSideOpen и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.Http2Stream$State.RESERVED_LOCAL, io.netty.handler.codec.http2.Http2Stream$State.RESERVED_REMOTE, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addStream(io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "Caught Throwable from listener..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.id, io.netty.util.collection.IntObjectMap.put, java.util.List.size, java.util.List.get, io.netty.handler.codec.http2.Http2Connection$Listener.onStreamAdded
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.streamMap, io.netty.handler.codec.http2.DefaultHttp2Connection.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void allowPushTo(boolean arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Servers do not allow push"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.server, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.pushToAllowed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean allowPushTo() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.pushToAllowed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int numActiveStreams() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.numActiveStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxActiveStreams() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.maxActiveStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void maxActiveStreams(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.updateMaxStreams
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.maxActiveStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int lastStreamCreated() {
        // Байткод инструкций: 13
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.nextStreamIdToCreate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastStreamKnownByPeer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.lastStreamKnownByPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lastStreamKnownByPeer(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.lastStreamKnownByPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2FlowController flowController() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flowController(io.netty.handler.codec.http2.Http2FlowController arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "flowController"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Connection$Endpoint opposite() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.isLocal
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.remoteEndpoint, io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateMaxStreams() {
        // Байткод инструкций: 13
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.maxActiveStreams, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.maxReservedStreams, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.maxStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkNewStreamAllowed(int arg0, io.netty.handler.codec.http2.Http2Stream$State arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 158
        // Строковые константы: "Cannot create stream %d since ...", "Request stream %d is not corre...", "server" и еще 5
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.handler.codec.http2.DefaultHttp2Connection.goAwayReceived, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.lastStreamKnownByPeer, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.$assertionsDisabled, io.netty.handler.codec.http2.Http2Stream$State.IDLE, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isLocal() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.this$0, io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2Stream reservePushStream(int arg0, io.netty.handler.codec.http2.Http2Stream arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.reservePushStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Stream createStream(int arg0, boolean arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.createStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.lastStreamKnownByPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$200(io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.lastStreamKnownByPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
