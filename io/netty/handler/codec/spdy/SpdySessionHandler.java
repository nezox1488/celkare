package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdySessionHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdySessionHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.spdy.SpdyProtocolException PROTOCOL_EXCEPTION;
    private static final io.netty.handler.codec.spdy.SpdyProtocolException STREAM_CLOSED;
    private static final int DEFAULT_WINDOW_SIZE = 65536;
    private int initialSendWindowSize;
    private int initialReceiveWindowSize;
    private volatile int initialSessionReceiveWindowSize;
    private final io.netty.handler.codec.spdy.SpdySession spdySession;
    private int lastGoodStreamId;
    private static final int DEFAULT_MAX_CONCURRENT_STREAMS = 2147483647;
    private int remoteConcurrentStreams;
    private int localConcurrentStreams;
    private final java.util.concurrent.atomic.AtomicInteger pings;
    private boolean sentGoAwayFrame;
    private boolean receivedGoAwayFrame;
    private io.netty.channel.ChannelFutureListener closeSessionFutureListener;
    private final boolean server;
    private final int minorVersion;

    // ========== МЕТОДЫ ==========

    public SpdySessionHandler(io.netty.handler.codec.spdy.SpdyVersion arg0, boolean arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "version"
        // Числовые константы: 65536, 65536, 65536, 2147483647, 2147483647
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, io.netty.handler.codec.spdy.SpdySession.<init>, java.util.concurrent.atomic.AtomicInteger.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.spdy.SpdyVersion.getMinorVersion
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.initialSendWindowSize, io.netty.handler.codec.spdy.SpdySessionHandler.initialReceiveWindowSize, io.netty.handler.codec.spdy.SpdySessionHandler.initialSessionReceiveWindowSize, io.netty.handler.codec.spdy.SpdySessionHandler.spdySession, io.netty.handler.codec.spdy.SpdySessionHandler.remoteConcurrentStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSessionReceiveWindowSize(int arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "sessionReceiveWindowSize"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.initialSessionReceiveWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 540
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyDataFrame.streamId, io.netty.handler.codec.spdy.SpdyDataFrame.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.spdy.SpdySession.updateReceiveWindowSize, io.netty.handler.codec.spdy.SpdySessionHandler.issueSessionError и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.spdySession, io.netty.handler.codec.spdy.SpdySessionStatus.PROTOCOL_ERROR, io.netty.handler.codec.spdy.SpdySessionHandler.initialSessionReceiveWindowSize, io.netty.handler.codec.spdy.SpdySessionHandler.lastGoodStreamId, io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySession.activeStreams, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.spdySession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionHandler.issueSessionError, io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionStatus.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionHandler.sendGoAwayFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionHandler.handleOutboundMessage, io.netty.channel.ChannelHandlerContext.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleOutboundMessage(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 383
        // Строковые константы: "invalid PING ID: "
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyDataFrame.streamId, io.netty.handler.codec.spdy.SpdySession.isLocalSideClosed, io.netty.handler.codec.spdy.SpdyDataFrame.release, io.netty.channel.ChannelPromise.setFailure, io.netty.handler.codec.spdy.SpdyDataFrame.content и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.spdySession, io.netty.handler.codec.spdy.SpdySessionHandler.PROTOCOL_EXCEPTION, io.netty.handler.codec.spdy.SpdySessionHandler.minorVersion, io.netty.handler.codec.spdy.SpdySessionHandler.localConcurrentStreams, io.netty.handler.codec.spdy.SpdySessionHandler.pings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void issueSessionError(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.spdy.SpdySessionStatus arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionHandler.sendGoAwayFrame, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.spdy.SpdySessionHandler$ClosingChannelFutureListener.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void issueStreamError(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.spdy.SpdyStreamStatus arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySession.isRemoteSideClosed, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.spdy.SpdySessionHandler.removeStream, io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.<init>, io.netty.channel.ChannelHandlerContext.writeAndFlush
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.spdySession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isRemoteInitiatedId(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyCodecUtil.isServerId
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.server
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void updateInitialSendWindowSize(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySession.updateAllSendWindowSizes
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.initialSendWindowSize, io.netty.handler.codec.spdy.SpdySessionHandler.spdySession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateInitialReceiveWindowSize(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySession.updateAllReceiveWindowSizes
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.initialReceiveWindowSize, io.netty.handler.codec.spdy.SpdySessionHandler.spdySession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean acceptStream(int arg0, byte arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionHandler.isRemoteInitiatedId, io.netty.handler.codec.spdy.SpdySession.numActiveStreams, io.netty.handler.codec.spdy.SpdySession.acceptStream и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.receivedGoAwayFrame, io.netty.handler.codec.spdy.SpdySessionHandler.sentGoAwayFrame, io.netty.handler.codec.spdy.SpdySessionHandler.localConcurrentStreams, io.netty.handler.codec.spdy.SpdySessionHandler.remoteConcurrentStreams, io.netty.handler.codec.spdy.SpdySessionHandler.spdySession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void halfCloseStream(int arg0, boolean arg1, io.netty.channel.ChannelFuture arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionHandler.isRemoteInitiatedId, io.netty.handler.codec.spdy.SpdySession.closeRemoteSide, io.netty.handler.codec.spdy.SpdySession.closeLocalSide, io.netty.handler.codec.spdy.SpdySession.noActiveStreams, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.spdySession, io.netty.handler.codec.spdy.SpdySessionHandler.closeSessionFutureListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeStream(int arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionHandler.isRemoteInitiatedId, io.netty.handler.codec.spdy.SpdySession.removeStream, io.netty.handler.codec.spdy.SpdySession.noActiveStreams, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.spdySession, io.netty.handler.codec.spdy.SpdySessionHandler.STREAM_CLOSED, io.netty.handler.codec.spdy.SpdySessionHandler.closeSessionFutureListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateSendWindowSize(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2) {
        // Байткод инструкций: 129
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySession.updateSendWindowSize, io.netty.handler.codec.spdy.SpdySession.getPendingWrite, io.netty.handler.codec.spdy.SpdyDataFrame.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.spdy.SpdyDataFrame.streamId и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.spdySession, io.netty.handler.codec.spdy.SpdySession$PendingWrite.spdyDataFrame, io.netty.handler.codec.spdy.SpdySession$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendGoAwayFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.channel.ChannelHandlerContext.close, io.netty.handler.codec.spdy.SpdySessionHandler.sendGoAwayFrame, io.netty.handler.codec.spdy.SpdySession.noActiveStreams
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionStatus.OK, io.netty.handler.codec.spdy.SpdySessionHandler.spdySession, io.netty.handler.codec.spdy.SpdySessionHandler.closeSessionFutureListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelFuture sendGoAwayFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.spdy.SpdySessionStatus arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.<init>, io.netty.channel.ChannelHandlerContext.writeAndFlush, io.netty.channel.ChannelHandlerContext.newSucceededFuture
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySessionHandler.sentGoAwayFrame, io.netty.handler.codec.spdy.SpdySessionHandler.lastGoodStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.handler.codec.spdy.SpdySessionHandler arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.handler.codec.spdy.SpdySessionStatus arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionHandler.issueSessionError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
