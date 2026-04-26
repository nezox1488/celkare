package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslHandler$9$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class SslHandler$9$2 implements io.netty.util.concurrent.FutureListener {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.ScheduledFuture val$closeNotifyReadTimeoutFuture;
    final io.netty.handler.ssl.SslHandler$9 this$1;

    // ========== МЕТОДЫ ==========

    SslHandler$9$2(io.netty.handler.ssl.SslHandler$9 arg0, java.util.concurrent.ScheduledFuture arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler$9$2.this$1, io.netty.handler.ssl.SslHandler$9$2.val$closeNotifyReadTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.ScheduledFuture.cancel, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.channel.ChannelHandlerContext.close, io.netty.handler.ssl.SslHandler.access$1300
        // Доступ к полям: io.netty.handler.ssl.SslHandler$9$2.val$closeNotifyReadTimeoutFuture, io.netty.handler.ssl.SslHandler$9$2.this$1, io.netty.handler.ssl.SslHandler$9.val$ctx, io.netty.handler.ssl.SslHandler$9.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
