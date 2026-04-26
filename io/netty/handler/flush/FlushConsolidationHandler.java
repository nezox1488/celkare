package io.netty.handler.flush;

// Декомпилировано с демаппингом из: io/netty/handler/flush/FlushConsolidationHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FlushConsolidationHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private final int explicitFlushAfterFlushes;
    private final boolean consolidateWhenNoReadInProgress;
    private final java.lang.Runnable flushTask;
    private int flushPendingCount;
    private boolean readInProgress;
    private io.netty.channel.ChannelHandlerContext ctx;
    private java.util.concurrent.Future nextScheduledFlush;

    // ========== МЕТОДЫ ==========

    public FlushConsolidationHandler() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlushConsolidationHandler(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlushConsolidationHandler(int arg0, boolean arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "explicitFlushAfterFlushes: ", " (expected: > 0)"
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.explicitFlushAfterFlushes, io.netty.handler.flush.FlushConsolidationHandler.consolidateWhenNoReadInProgress, io.netty.handler.flush.FlushConsolidationHandler.flushTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.flushNow, io.netty.handler.flush.FlushConsolidationHandler.scheduleFlush
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.readInProgress, io.netty.handler.flush.FlushConsolidationHandler.flushPendingCount, io.netty.handler.flush.FlushConsolidationHandler.explicitFlushAfterFlushes, io.netty.handler.flush.FlushConsolidationHandler.consolidateWhenNoReadInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.resetReadAndFlushIfNeeded, io.netty.channel.ChannelHandlerContext.fireChannelReadComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.readInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.resetReadAndFlushIfNeeded, io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disconnect(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.resetReadAndFlushIfNeeded, io.netty.channel.ChannelHandlerContext.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.resetReadAndFlushIfNeeded, io.netty.channel.ChannelHandlerContext.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelWritabilityChanged(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isWritable, io.netty.handler.flush.FlushConsolidationHandler.flushIfNeeded, io.netty.channel.ChannelHandlerContext.fireChannelWritabilityChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.flushIfNeeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetReadAndFlushIfNeeded(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.flushIfNeeded
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.readInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushIfNeeded(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.flushNow
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.flushPendingCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushNow(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.flush.FlushConsolidationHandler.cancelScheduledFlush, io.netty.channel.ChannelHandlerContext.flush
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.flushPendingCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scheduleFlush(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.submit
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.nextScheduledFlush, io.netty.handler.flush.FlushConsolidationHandler.flushTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cancelScheduledFlush() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.Future.cancel
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.nextScheduledFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$000(io.netty.handler.flush.FlushConsolidationHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.flushPendingCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$100(io.netty.handler.flush.FlushConsolidationHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.readInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$002(io.netty.handler.flush.FlushConsolidationHandler arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.flushPendingCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.channel.ChannelHandlerContext access$200(io.netty.handler.flush.FlushConsolidationHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.Future access$302(io.netty.handler.flush.FlushConsolidationHandler arg0, java.util.concurrent.Future arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.flush.FlushConsolidationHandler.nextScheduledFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
