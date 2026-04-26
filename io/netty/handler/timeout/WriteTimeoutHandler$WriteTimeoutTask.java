package io.netty.handler.timeout;

// Декомпилировано с демаппингом из: io/netty/handler/timeout/WriteTimeoutHandler$WriteTimeoutTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class WriteTimeoutHandler$WriteTimeoutTask implements java.lang.Runnable, io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.ChannelHandlerContext ctx;
    private final io.netty.channel.ChannelPromise promise;
    io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask prev;
    io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask next;
    java.util.concurrent.ScheduledFuture scheduledFuture;
    final io.netty.handler.timeout.WriteTimeoutHandler this$0;

    // ========== МЕТОДЫ ==========

    WriteTimeoutHandler$WriteTimeoutTask(io.netty.handler.timeout.WriteTimeoutHandler arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.this$0, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.ctx, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.ChannelPromise.isDone, io.netty.handler.timeout.WriteTimeoutHandler.writeTimedOut, io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.handler.timeout.WriteTimeoutHandler.access$000
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.promise, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.this$0, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.ScheduledFuture.cancel, io.netty.handler.timeout.WriteTimeoutHandler.access$000
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.scheduledFuture, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
