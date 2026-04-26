package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AbstractChannelHandlerContext$AbstractWriteTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class AbstractChannelHandlerContext$AbstractWriteTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private static final boolean ESTIMATE_TASK_SIZE_ON_SUBMIT;
    private static final int WRITE_TASK_OVERHEAD;
    private final io.netty.util.Recycler$Handle handle;
    private io.netty.channel.AbstractChannelHandlerContext ctx;
    private java.lang.Object msg;
    private io.netty.channel.ChannelPromise promise;
    private int size;

    // ========== МЕТОДЫ ==========

    private AbstractChannelHandlerContext$AbstractWriteTask(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void init(io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask arg0, io.netty.channel.AbstractChannelHandlerContext arg1, java.lang.Object arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.access$1800, io.netty.channel.DefaultChannelPipeline.estimatorHandle, io.netty.channel.MessageSizeEstimator$Handle.size, io.netty.channel.DefaultChannelPipeline.incrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.ctx, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.msg, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.promise, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.ESTIMATE_TASK_SIZE_ON_SUBMIT, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.WRITE_TASK_OVERHEAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void run() {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.access$1800, io.netty.channel.DefaultChannelPipeline.decrementPendingOutboundBytes, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.write, io.netty.util.Recycler$Handle.recycle и другие...
        // Доступ к полям: io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.ESTIMATE_TASK_SIZE_ON_SUBMIT, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.ctx, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.size, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.msg, io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void write(io.netty.channel.AbstractChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.access$1900
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractChannelHandlerContext$AbstractWriteTask(io.netty.util.Recycler$Handle arg0, io.netty.channel.AbstractChannelHandlerContext$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext$AbstractWriteTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
