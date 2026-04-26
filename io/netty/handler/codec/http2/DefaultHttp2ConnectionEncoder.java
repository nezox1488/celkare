package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2ConnectionEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2ConnectionEncoder implements io.netty.handler.codec.http2.Http2ConnectionEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2FrameWriter frameWriter;
    private final io.netty.handler.codec.http2.Http2Connection connection;
    private io.netty.handler.codec.http2.Http2LifecycleManager lifecycleManager;
    private final java.util.ArrayDeque outstandingLocalSettingsQueue;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2ConnectionEncoder(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.Http2FrameWriter arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "connection", "frameWriter"
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.flowController
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.outstandingLocalSettingsQueue, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lifecycleManager(io.netty.handler.codec.http2.Http2LifecycleManager arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "lifecycleManager"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.lifecycleManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2FrameWriter frameWriter() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Connection connection() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.handler.codec.http2.Http2RemoteFlowController flowController() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remoteSettings(io.netty.handler.codec.http2.Http2Settings arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 96
        // Строковые константы: "Client received a value of ENA..."
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.pushEnabled, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.configuration, io.netty.handler.codec.http2.Http2FrameWriter$Configuration.headersConfiguration, io.netty.handler.codec.http2.Http2FrameWriter$Configuration.frameSizePolicy, io.netty.handler.codec.http2.Http2Connection.isServer и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture writeData(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 59
        // Строковые константы: "Stream ", " in unexpected state "
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.requireStream, io.netty.handler.codec.http2.Http2Stream.state, io.netty.handler.codec.http2.Http2Stream$State.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$3.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.writeHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean validateHeadersSentState(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.handler.codec.http2.Http2Headers arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 46
        // Строковые константы: "Stream ", " sent too many headers EOS: "
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers.status, io.netty.handler.codec.http.HttpStatusClass.valueOf, io.netty.handler.codec.http2.Http2Stream.isHeadersSent, io.netty.handler.codec.http2.Http2Stream.isTrailersSent, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.INFORMATIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7, io.netty.channel.ChannelPromise arg8) {
        // Байткод инструкций: 190
        // Строковые константы: "Stream no longer exists: ", "Stream ", " in unexpected state "
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.createStream, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.mayHaveCreatedStream и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$3.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.lifecycleManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePriority(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameWriter.writePriority
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeRstStream(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2LifecycleManager.resetStream
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.lifecycleManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeSettings(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 37
        // Строковые константы: "Server sending SETTINGS frame ..."
        // Вызовы методов: java.util.ArrayDeque.add, io.netty.handler.codec.http2.Http2Settings.pushEnabled, io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.outstandingLocalSettingsQueue, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeSettingsAck(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameWriter.writeSettingsAck
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePing(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameWriter.writePing
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writePushPromise(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 74
        // Строковые константы: "Sending PUSH_PROMISE after GO_..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.goAwayReceived, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.requireStream, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.reservePushStream и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.lifecycleManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeGoAway(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3, io.netty.channel.ChannelPromise arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.Http2LifecycleManager.goAway
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.lifecycleManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeWindowUpdate(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 7
        // Строковые константы: "Use the Http2[Inbound|Outbound..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameWriter.writeFrame
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameWriter.close
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Settings pollSentSettings() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.ArrayDeque.poll
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.outstandingLocalSettingsQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameWriter$Configuration configuration() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameWriter.configuration
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.Http2Stream requireStream(int arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "Stream no longer exists: ", "Stream does not exist: "
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Connection.streamMayHaveExisted, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void notifyLifecycleManagerOnError(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelHandlerContext arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$2.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.Http2LifecycleManager access$000(io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.lifecycleManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2Connection access$100(io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$200(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.handler.codec.http2.Http2Headers arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.validateHeadersSentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.handler.codec.http2.Http2FrameWriter access$300(io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
