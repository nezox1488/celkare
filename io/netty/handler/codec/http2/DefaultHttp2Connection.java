package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2Connection.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2Connection implements io.netty.handler.codec.http2.Http2Connection {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    final io.netty.util.collection.IntObjectMap streamMap;
    final io.netty.handler.codec.http2.DefaultHttp2Connection$PropertyKeyRegistry propertyKeyRegistry;
    final io.netty.handler.codec.http2.DefaultHttp2Connection$ConnectionStream connectionStream;
    final io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint localEndpoint;
    final io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint remoteEndpoint;
    final java.util.List listeners;
    final io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams activeStreams;
    io.netty.util.concurrent.Promise closePromise;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2Connection(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2Connection(boolean arg0, int arg1) {
        // Байткод инструкций: 72
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.collection.IntObjectHashMap.<init>, io.netty.handler.codec.http2.DefaultHttp2Connection$PropertyKeyRegistry.<init>, io.netty.handler.codec.http2.DefaultHttp2Connection$ConnectionStream.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.streamMap, io.netty.handler.codec.http2.DefaultHttp2Connection.propertyKeyRegistry, io.netty.handler.codec.http2.DefaultHttp2Connection.connectionStream, io.netty.handler.codec.http2.DefaultHttp2Connection.listeners, io.netty.handler.codec.http2.DefaultHttp2Connection.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isClosed() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.closePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Future close(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 118
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.ChannelPromise.isVoid, io.netty.util.concurrent.UnaryPromiseNotifier.<init>, io.netty.util.concurrent.Promise.addListener, io.netty.handler.codec.http2.DefaultHttp2Connection.isStreamMapEmpty и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.closePromise, io.netty.handler.codec.http2.DefaultHttp2Connection.streamMap, io.netty.handler.codec.http2.DefaultHttp2Connection.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addListener(io.netty.handler.codec.http2.Http2Connection$Listener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(io.netty.handler.codec.http2.Http2Connection$Listener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isServer() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.isServer
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2Stream connectionStream() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.connectionStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Stream stream(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.IntObjectMap.get
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.streamMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean streamMayHaveExisted(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.mayHaveCreatedStream
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.remoteEndpoint, io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int numActiveStreams() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.size
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http2.Http2Stream forEachActiveStream(io.netty.handler.codec.http2.Http2StreamVisitor arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$ActiveStreams.forEachActiveStream
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.activeStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Connection$Endpoint local() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Connection$Endpoint remote() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.remoteEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean goAwayReceived() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.access$100
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void goAwayReceived(int arg0, long arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 50
        // Строковые константы: "Caught Throwable from listener..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.access$200, java.util.List.size, java.util.List.get, io.netty.handler.codec.http2.Http2Connection$Listener.onGoAwayReceived, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.localEndpoint, io.netty.handler.codec.http2.DefaultHttp2Connection.listeners, io.netty.handler.codec.http2.DefaultHttp2Connection.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean goAwaySent() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.access$100
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.remoteEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void goAwaySent(int arg0, long arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 50
        // Строковые константы: "Caught Throwable from listener..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultEndpoint.access$200, java.util.List.size, java.util.List.get, io.netty.handler.codec.http2.Http2Connection$Listener.onGoAwaySent, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.remoteEndpoint, io.netty.handler.codec.http2.DefaultHttp2Connection.listeners, io.netty.handler.codec.http2.DefaultHttp2Connection.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isStreamMapEmpty() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.collection.IntObjectMap.size
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.streamMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void removeStream(io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 64
        // Строковые константы: "Caught Throwable from listener..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream.id, io.netty.util.collection.IntObjectMap.remove, java.util.Iterator.remove, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.streamMap, io.netty.handler.codec.http2.DefaultHttp2Connection.listeners, io.netty.handler.codec.http2.DefaultHttp2Connection.logger, io.netty.handler.codec.http2.DefaultHttp2Connection.closePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.Http2Stream$State activeState(int arg0, io.netty.handler.codec.http2.Http2Stream$State arg1, boolean arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 40
        // Строковые константы: "Attempting to open a stream in..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream$State.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection$3.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State, io.netty.handler.codec.http2.Http2Stream$State.HALF_CLOSED_LOCAL, io.netty.handler.codec.http2.Http2Stream$State.HALF_CLOSED_REMOTE, io.netty.handler.codec.http2.Http2Stream$State.OPEN, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void notifyHalfClosed(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Caught Throwable from listener..."
        // Вызовы методов: java.util.List.size, java.util.List.get, io.netty.handler.codec.http2.Http2Connection$Listener.onStreamHalfClosed, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.listeners, io.netty.handler.codec.http2.DefaultHttp2Connection.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void notifyClosed(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Caught Throwable from listener..."
        // Вызовы методов: java.util.List.size, java.util.List.get, io.netty.handler.codec.http2.Http2Connection$Listener.onStreamClosed, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.listeners, io.netty.handler.codec.http2.DefaultHttp2Connection.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Connection$PropertyKey newKey() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Connection$PropertyKeyRegistry.newKey
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.propertyKeyRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultPropertyKey verifyKey(io.netty.handler.codec.http2.Http2Connection$PropertyKey arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "key"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultPropertyKey.verifyConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Connection.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
