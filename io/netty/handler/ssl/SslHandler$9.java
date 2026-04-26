package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslHandler$9.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class SslHandler$9 implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.ScheduledFuture val$timeoutFuture;
    final io.netty.channel.ChannelHandlerContext val$ctx;
    final io.netty.channel.ChannelPromise val$promise;
    final io.netty.handler.ssl.SslHandler this$0;

    // ========== МЕТОДЫ ==========

    SslHandler$9(io.netty.handler.ssl.SslHandler arg0, java.util.concurrent.ScheduledFuture arg1, io.netty.channel.ChannelHandlerContext arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler$9.this$0, io.netty.handler.ssl.SslHandler$9.val$timeoutFuture, io.netty.handler.ssl.SslHandler$9.val$ctx, io.netty.handler.ssl.SslHandler$9.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 62
        // Вызовы методов: java.util.concurrent.ScheduledFuture.cancel, io.netty.handler.ssl.SslHandler.access$1400, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.channel.ChannelHandlerContext.close, io.netty.handler.ssl.SslHandler.access$1300 и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler$9.val$timeoutFuture, io.netty.handler.ssl.SslHandler$9.this$0, io.netty.handler.ssl.SslHandler$9.val$ctx, io.netty.handler.ssl.SslHandler$9.val$promise, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler$9.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
