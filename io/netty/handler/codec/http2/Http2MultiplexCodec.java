package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2MultiplexCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2MultiplexCodec extends io.netty.handler.codec.http2.Http2FrameCodec {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelFutureListener CHILD_CHANNEL_REGISTRATION_LISTENER;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.nio.channels.ClosedChannelException CLOSED_CHANNEL_EXCEPTION;
    private static final int MIN_HTTP2_FRAME_SIZE = 9;
    private final io.netty.channel.ChannelHandler inboundStreamHandler;
    private int initialOutboundStreamWindow;
    private boolean parentReadInProgress;
    private int idCount;
    private io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel head;
    private io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel tail;
    volatile io.netty.channel.ChannelHandlerContext ctx;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    Http2MultiplexCodec(io.netty.handler.codec.http2.Http2ConnectionEncoder arg0, io.netty.handler.codec.http2.Http2ConnectionDecoder arg1, io.netty.handler.codec.http2.Http2Settings arg2, io.netty.channel.ChannelHandler arg3) {
        // Байткод инструкций: 12
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.initialOutboundStreamWindow, io.netty.handler.codec.http2.Http2MultiplexCodec.inboundStreamHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void registerDone(io.netty.channel.ChannelFuture arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.ChannelFuture.channel, io.netty.channel.Channel.isRegistered, io.netty.channel.Channel.close, io.netty.channel.Channel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void handlerAdded0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Строковые константы: "EventExecutor must be EventLoo..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.eventLoop, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void handlerRemoved0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.handlerRemoved0
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.head, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.next, io.netty.handler.codec.http2.Http2MultiplexCodec.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.codec.http2.Http2MultiplexCodec$Http2MultiplexCodecStream newStream() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$Http2MultiplexCodecStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void onHttp2Frame(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Frame arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.handler.codec.http2.Http2StreamFrame.stream, io.netty.handler.codec.http2.Http2MultiplexCodec.onHttp2StreamFrame, io.netty.handler.codec.http2.Http2MultiplexCodec.onHttp2GoAwayFrame, io.netty.channel.ChannelHandlerContext.fireChannelRead, io.netty.handler.codec.http2.Http2SettingsFrame.settings и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$Http2MultiplexCodecStream.channel, io.netty.handler.codec.http2.Http2MultiplexCodec.initialOutboundStreamWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void onHttp2StreamStateChanged(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2FrameStream arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameStream.state, io.netty.handler.codec.http2.Http2Stream$State.ordinal, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.eventLoop, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$3.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State, io.netty.handler.codec.http2.Http2MultiplexCodec$Http2MultiplexCodecStream.channel, io.netty.handler.codec.http2.Http2MultiplexCodec.CHILD_CHANNEL_REGISTRATION_LISTENER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void onHttp2StreamWritabilityChanged(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2FrameStream arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.writabilityChanged
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$Http2MultiplexCodecStream.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final io.netty.handler.codec.http2.Http2StreamChannel newOutboundStream() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec.newStream, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void onHttp2FrameStreamException(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2FrameStreamException arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameStreamException.stream, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.handler.codec.http2.Http2FrameStreamException.getCause, io.netty.channel.ChannelPipeline.fireExceptionCaught, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$Http2MultiplexCodecStream.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void onHttp2StreamFrame(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0, io.netty.handler.codec.http2.Http2StreamFrame arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.fireChildRead, io.netty.handler.codec.http2.Http2MultiplexCodec$ReadState.ordinal, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.fireChildReadComplete, io.netty.handler.codec.http2.Http2MultiplexCodec.addChildChannelToReadPendingQueue, java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$3.$SwitchMap$io$netty$handler$codec$http2$Http2MultiplexCodec$ReadState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void addChildChannelToReadPendingQueue(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.fireChannelReadPending, io.netty.handler.codec.http2.Http2MultiplexCodec.$assertionsDisabled, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.next, io.netty.handler.codec.http2.Http2MultiplexCodec.tail, io.netty.handler.codec.http2.Http2MultiplexCodec.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void onHttp2GoAwayFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2GoAwayFrame arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$2.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec.forEachActiveStream, io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.channel.ChannelHandlerContext.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec.onChannelReadComplete, io.netty.handler.codec.http2.Http2MultiplexCodec.channelReadComplete0
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.parentReadInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.channelRead
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.parentReadInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void onChannelReadComplete(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.fireChildReadComplete, io.netty.handler.codec.http2.Http2MultiplexCodec.flush0 и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.head, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.fireChannelReadPending, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.next, io.netty.handler.codec.http2.Http2MultiplexCodec.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void flush0(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean onBytesConsumed(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2FrameStream arg1, int arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameStream.id, io.netty.handler.codec.http2.Http2MultiplexCodec.consumeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean initialWritability(io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream.id, io.netty.handler.codec.http2.Http2CodecUtil.isStreamIdValid, io.netty.handler.codec.http2.Http2MultiplexCodec.isWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream newStream() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec.newStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.ChannelFuture arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec.registerDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$200(io.netty.handler.codec.http2.Http2MultiplexCodec arg0, io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec.initialWritability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$304(io.netty.handler.codec.http2.Http2MultiplexCodec arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.idCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.channel.ChannelMetadata access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandler access$700(io.netty.handler.codec.http2.Http2MultiplexCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.inboundStreamHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$1500(io.netty.handler.codec.http2.Http2MultiplexCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.parentReadInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.nio.channels.ClosedChannelException access$1700() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$2400(io.netty.handler.codec.http2.Http2MultiplexCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec.initialOutboundStreamWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
