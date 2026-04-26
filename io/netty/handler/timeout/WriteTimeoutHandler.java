package io.netty.handler.timeout;

// Декомпилировано с демаппингом из: io/netty/handler/timeout/WriteTimeoutHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WriteTimeoutHandler extends io.netty.channel.ChannelOutboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private static final long MIN_TIMEOUT_NANOS;
    private final long timeoutNanos;
    private io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask lastTask;
    private boolean closed;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public WriteTimeoutHandler(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.timeout.WriteTimeoutHandler.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WriteTimeoutHandler(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "unit"
        // Вызовы методов: io.netty.channel.ChannelOutboundHandlerAdapter.<init>, java.lang.NullPointerException.<init>, java.util.concurrent.TimeUnit.toNanos, java.lang.Math.max
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler.timeoutNanos, io.netty.handler.timeout.WriteTimeoutHandler.MIN_TIMEOUT_NANOS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.ChannelPromise.unvoid, io.netty.handler.timeout.WriteTimeoutHandler.scheduleTimeout, io.netty.channel.ChannelHandlerContext.write
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler.timeoutNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler.lastTask, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.scheduledFuture, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.prev, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scheduleTimeout(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.<init>, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.schedule, java.util.concurrent.ScheduledFuture.isDone, io.netty.handler.timeout.WriteTimeoutHandler.addWriteTimeoutTask
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler.timeoutNanos, java.util.concurrent.TimeUnit.NANOSECONDS, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.scheduledFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addWriteTimeoutTask(io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler.lastTask, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.next, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeWriteTimeoutTask(io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler.lastTask, io.netty.handler.timeout.WriteTimeoutHandler.$assertionsDisabled, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.next, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeTimedOut(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.channel.ChannelHandlerContext.close
        // Доступ к полям: io.netty.handler.timeout.WriteTimeoutHandler.closed, io.netty.handler.timeout.WriteTimeoutException.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(io.netty.handler.timeout.WriteTimeoutHandler arg0, io.netty.handler.timeout.WriteTimeoutHandler$WriteTimeoutTask arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.timeout.WriteTimeoutHandler.removeWriteTimeoutTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
