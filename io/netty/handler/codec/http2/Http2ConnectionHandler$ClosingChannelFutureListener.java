package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ConnectionHandler$ClosingChannelFutureListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Http2ConnectionHandler$ClosingChannelFutureListener implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.ChannelHandlerContext ctx;
    private final io.netty.channel.ChannelPromise promise;
    private final io.netty.util.concurrent.ScheduledFuture timeoutTask;

    // ========== МЕТОДЫ ==========

    Http2ConnectionHandler$ClosingChannelFutureListener(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.ctx, io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.promise, io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.timeoutTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Http2ConnectionHandler$ClosingChannelFutureListener(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener$1.<init>, io.netty.util.concurrent.EventExecutor.schedule
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.ctx, io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.promise, io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.timeoutTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.concurrent.ScheduledFuture.cancel, io.netty.channel.ChannelHandlerContext.close
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.timeoutTask, io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.ctx, io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
