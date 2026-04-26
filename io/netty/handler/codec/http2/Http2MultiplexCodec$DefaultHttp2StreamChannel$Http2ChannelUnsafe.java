package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe implements io.netty.channel.Channel$Unsafe {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.VoidChannelPromise unsafeVoidPromise;
    private io.netty.channel.RecvByteBufAllocator$ExtendedHandle recvHandle;
    private boolean writeDoneAndNoFlush;
    private boolean closeInitiated;
    final io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel this$1;

    // ========== МЕТОДЫ ==========

    private Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.VoidChannelPromise.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.unsafeVoidPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.RecvByteBufAllocator$ExtendedHandle recvBufAllocHandle() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.config, io.netty.channel.ChannelConfig.getRecvByteBufAllocator, io.netty.channel.RecvByteBufAllocator.newHandle
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.recvHandle, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.parent, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.localAddress
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.parent, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.remoteAddress
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void register(io.netty.channel.EventLoop arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 58
        // Строковые константы: "Re-register is not supported"
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$500, java.lang.UnsupportedOperationException.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$502, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$600 и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, java.lang.UnsupportedOperationException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disconnect(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 129
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$800, io.netty.channel.ChannelPromise.isDone, io.netty.channel.ChannelPromise.setSuccess, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe$1.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.closeInitiated, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.fireChannelReadPending, io.netty.handler.codec.http2.Http2Error.CANCEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeForcibly() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe, io.netty.channel.Channel$Unsafe.voidPromise, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.close
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deregister(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Not registered"
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$500, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$502, io.netty.channel.ChannelPromise.setSuccess, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beginRead() {
        // Байткод инструкций: 108
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$1300, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.isActive, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$1302, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.unsafe, io.netty.channel.Channel$Unsafe.recvBufAllocHandle и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doRead0(io.netty.handler.codec.http2.Http2Frame arg0, io.netty.channel.RecvByteBufAllocator$Handle arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.handler.codec.http2.Http2DataFrame.initialFlowControlledBytes, io.netty.channel.RecvByteBufAllocator$Handle.lastBytesRead, io.netty.channel.RecvByteBufAllocator$Handle.incMessagesRead, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.pipeline, io.netty.channel.ChannelPipeline.fireChannelRead и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.writeDoneAndNoFlush, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0, io.netty.handler.codec.http2.Http2MultiplexCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 193
        // Строковые константы: "The first frame must be a head...", "Message must be an ", ": "
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.util.ReferenceCountUtil.release, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.isActive, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$1200, io.netty.handler.codec.http2.Http2MultiplexCodec.access$1700 и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.writeDoneAndNoFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void firstWriteComplete(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.ChannelFuture.cause, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$1600, io.netty.handler.codec.http2.Http2MultiplexCodec.isWritable, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.writabilityChanged, io.netty.channel.ChannelPromise.setSuccess
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeComplete(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.channel.ChannelFuture.cause, io.netty.channel.ChannelPromise.setSuccess, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.wrapStreamClosedError, io.netty.channel.ChannelPromise.setFailure, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$2100
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Throwable wrapStreamClosedError(java.lang.Throwable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.error, java.nio.channels.ClosedChannelException.<init>, java.nio.channels.ClosedChannelException.initCause
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.STREAM_CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.Http2StreamFrame validateStreamFrame(io.netty.handler.codec.http2.Http2StreamFrame arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Stream ", " must not be set on the frame:..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2StreamFrame.stream, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$1600, java.lang.Object.toString, io.netty.util.ReferenceCountUtil.release, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture write0(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.http2.Http2MultiplexCodec.write
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0, io.netty.handler.codec.http2.Http2MultiplexCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flush() {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.access$2200, io.netty.handler.codec.http2.Http2MultiplexCodec.flush0
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.writeDoneAndNoFlush, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0, io.netty.handler.codec.http2.Http2MultiplexCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelPromise voidPromise() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.unsafeVoidPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelOutboundBuffer outboundBuffer() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.RecvByteBufAllocator$Handle recvBufAllocHandle() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.recvBufAllocHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0, io.netty.handler.codec.http2.Http2MultiplexCodec$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1900(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.firstWriteComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$2000(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2ChannelUnsafe.writeComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
