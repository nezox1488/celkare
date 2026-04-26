package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/StreamBufferingEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StreamBufferingEncoder extends io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder {

    // ========== ПОЛЯ ==========
    private final java.util.TreeMap pendingStreams;
    private int maxConcurrentStreams;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public StreamBufferingEncoder(io.netty.handler.codec.http2.Http2ConnectionEncoder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StreamBufferingEncoder(io.netty.handler.codec.http2.Http2ConnectionEncoder arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.<init>, java.util.TreeMap.<init>, io.netty.handler.codec.http2.StreamBufferingEncoder.connection, io.netty.handler.codec.http2.StreamBufferingEncoder$1.<init>, io.netty.handler.codec.http2.Http2Connection.addListener
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.pendingStreams, io.netty.handler.codec.http2.StreamBufferingEncoder.maxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int numBufferedStreams() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.TreeMap.size
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.pendingStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.writeHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7, io.netty.channel.ChannelPromise arg8) {
        // Байткод инструкций: 88
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder$Http2ChannelClosedException.<init>, io.netty.channel.ChannelPromise.setFailure, io.netty.handler.codec.http2.StreamBufferingEncoder.isExistingStream, io.netty.handler.codec.http2.StreamBufferingEncoder.connection, io.netty.handler.codec.http2.Http2Connection.goAwayReceived и другие...
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.closed, io.netty.handler.codec.http2.StreamBufferingEncoder.pendingStreams, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.frames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeRstStream(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 45
        // Строковые константы: "Stream does not exist %d"
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.isExistingStream, io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.writeRstStream, java.lang.Integer.valueOf, java.util.TreeMap.remove, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.close
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.pendingStreams, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeData(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 55
        // Строковые константы: "Stream does not exist %d"
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.isExistingStream, io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.writeData, java.lang.Integer.valueOf, java.util.TreeMap.get, io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.pendingStreams, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.frames, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remoteSettings(io.netty.handler.codec.http2.Http2Settings arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.remoteSettings, io.netty.handler.codec.http2.StreamBufferingEncoder.connection, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.maxActiveStreams, io.netty.handler.codec.http2.StreamBufferingEncoder.tryCreatePendingStreams
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.maxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder$Http2ChannelClosedException.<init>, java.util.TreeMap.isEmpty, java.util.TreeMap.pollFirstEntry, java.util.Map$Entry.getValue, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.close
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.closed, io.netty.handler.codec.http2.StreamBufferingEncoder.pendingStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCreatePendingStreams() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.TreeMap.isEmpty, io.netty.handler.codec.http2.StreamBufferingEncoder.canCreateStream, java.util.TreeMap.pollFirstEntry, java.util.Map$Entry.getValue, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.sendFrames
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.pendingStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cancelGoAwayStreams(int arg0, long arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.TreeMap.values, java.util.Collection.iterator, io.netty.buffer.ByteBufUtil.getBytes, io.netty.handler.codec.http2.StreamBufferingEncoder$Http2GoAwayException.<init>, java.util.Iterator.hasNext
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.pendingStreams, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean canCreateStream() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.connection, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.numActiveStreams
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder.maxConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isExistingStream(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.connection, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.lastStreamCreated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$000(io.netty.handler.codec.http2.StreamBufferingEncoder arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.cancelGoAwayStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.handler.codec.http2.StreamBufferingEncoder arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.tryCreatePendingStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
