package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2MultiplexCodec$DefaultHttp2StreamChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Http2MultiplexCodec$DefaultHttp2StreamChannel extends io.netty.util.DefaultAttributeMap implements io.netty.handler.codec.http2.Http2StreamChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig config;
    private final io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe unsafe;
    private final io.netty.channel.ChannelId channelId;
    private final io.netty.channel.ChannelPipeline pipeline;
    private final io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream stream;
    private final io.netty.channel.ChannelPromise closePromise;
    private final boolean outbound;
    private volatile boolean registered;
    private volatile boolean writable;
    private boolean outboundClosed;
    private boolean closePending;
    private boolean readInProgress;
    private java.util.Queue inboundBuffer;
    private boolean firstFrameWritten;
    private boolean streamClosedWithoutError;
    private boolean inFireChannelReadComplete;
    boolean fireChannelReadPending;
    io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel next;
    static final boolean $assertionsDisabled;
    final io.netty.handler.codec.http2.Http2MultiplexCodec this$0;

    // ========== МЕТОДЫ ==========

    Http2MultiplexCodec$DefaultHttp2StreamChannel(io.netty.handler.codec.http2.Http2MultiplexCodec arg0, io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream arg1, boolean arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.util.DefaultAttributeMap.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec.access$200, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$1.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.config, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.stream, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.outbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2FrameStream stream() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void streamClosed() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe, io.netty.channel.Channel$Unsafe.closeForcibly
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.streamClosedWithoutError, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.readInProgress, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.closePending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec.access$400
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.ChannelPromise.isDone
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.closePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWritable() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.writable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelId method10() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.channelId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.EventLoop eventLoop() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.parent, io.netty.channel.Channel.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0, io.netty.handler.codec.http2.Http2MultiplexCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRegistered() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.parent, io.netty.channel.Channel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.parent, io.netty.channel.Channel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture closeFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.closePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long bytesBeforeUnwritable() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.config, io.netty.channel.ChannelConfig.getWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long bytesBeforeWritable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.channel.Channel$Unsafe unsafe() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPipeline pipeline() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.config, io.netty.channel.ChannelConfig.getAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel read() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel flush() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture disconnect() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture deregister() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture disconnect(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture deregister(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture write(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture write(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeAndFlush(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeAndFlush(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPromise newPromise() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.newPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelProgressivePromise newProgressivePromise() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.newProgressivePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture newSucceededFuture() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.newSucceededFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture newFailedFuture(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.newFailedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPromise voidPromise() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.voidPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.id, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.id, io.netty.channel.Channel.id, io.netty.channel.ChannelId.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "(H2 - "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.parent, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void writabilityChanged(boolean arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.isActive, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.$assertionsDisabled, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.writable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.codec.http2.Http2MultiplexCodec$ReadState fireChildRead(io.netty.handler.codec.http2.Http2Frame arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.isActive, io.netty.util.ReferenceCountUtil.release и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.$assertionsDisabled, io.netty.handler.codec.http2.Http2MultiplexCodec$ReadState.READ_IGNORED_CHANNEL_INACTIVE, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.readInProgress, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.inboundBuffer, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void fireChildReadComplete() {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe, io.netty.channel.Channel$Unsafe.recvBufAllocHandle
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.$assertionsDisabled, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.readInProgress, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.inFireChannelReadComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelOutboundInvoker flush() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelOutboundInvoker read() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$500(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$502(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$600(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.outbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.channel.ChannelPromise access$800(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.closePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$902(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.closePending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1000(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.streamClosedWithoutError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Queue access$1100(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.inboundBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$1202(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.outboundClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1300(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.readInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1302(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.readInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$900(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.closePending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe access$1400(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream access$1600(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$1200(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.outboundClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1800(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.firstFrameWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1802(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.firstFrameWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig access$2100(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$2200(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.inFireChannelReadComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
