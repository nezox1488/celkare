package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/PendingWriteQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PendingWriteQueue {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int PENDING_WRITE_OVERHEAD;
    private final io.netty.channel.ChannelHandlerContext ctx;
    private final io.netty.channel.PendingBytesTracker tracker;
    private io.netty.channel.PendingWriteQueue$PendingWrite head;
    private io.netty.channel.PendingWriteQueue$PendingWrite tail;
    private int size;
    private long bytes;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public PendingWriteQueue(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.PendingBytesTracker.newTracker
        // Доступ к полям: io.netty.channel.PendingWriteQueue.tracker, io.netty.channel.PendingWriteQueue.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long bytes() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int size(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.PendingBytesTracker.size
        // Доступ к полям: io.netty.channel.PendingWriteQueue.tracker, io.netty.channel.PendingWriteQueue.PENDING_WRITE_OVERHEAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "msg", "promise"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.lang.NullPointerException.<init>, io.netty.channel.PendingWriteQueue.size и другие...
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.tail, io.netty.channel.PendingWriteQueue.head, io.netty.channel.PendingWriteQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture removeAndWriteAll() {
        // Байткод инструкций: 99
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.PendingWriteQueue.isEmpty, io.netty.channel.ChannelHandlerContext.newPromise и другие...
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.head, io.netty.channel.PendingWriteQueue.tail, io.netty.channel.PendingWriteQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeAndFailAll(java.lang.Throwable arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "cause"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.lang.NullPointerException.<init>, io.netty.channel.PendingWriteQueue$PendingWrite.access$000 и другие...
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.head, io.netty.channel.PendingWriteQueue.tail, io.netty.channel.PendingWriteQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAndFail(java.lang.Throwable arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "cause"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.lang.NullPointerException.<init>, io.netty.channel.PendingWriteQueue$PendingWrite.access$200
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void assertEmpty() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.tail, io.netty.channel.PendingWriteQueue.head, io.netty.channel.PendingWriteQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture removeAndWrite() {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.PendingWriteQueue$PendingWrite.access$200, io.netty.channel.PendingWriteQueue$PendingWrite.access$300
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPromise remove() {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.PendingWriteQueue$PendingWrite.access$300, io.netty.channel.PendingWriteQueue$PendingWrite.access$200
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object current() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.PendingWriteQueue$PendingWrite.access$200
        // Доступ к полям: io.netty.channel.PendingWriteQueue.$assertionsDisabled, io.netty.channel.PendingWriteQueue.ctx, io.netty.channel.PendingWriteQueue.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void recycle(io.netty.channel.PendingWriteQueue$PendingWrite arg0, boolean arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.channel.PendingWriteQueue$PendingWrite.access$000, io.netty.channel.PendingWriteQueue$PendingWrite.access$100, java.lang.AssertionError.<init>, io.netty.channel.PendingWriteQueue$PendingWrite.access$400, io.netty.channel.PendingBytesTracker.decrementPendingOutboundBytes и другие...
        // Доступ к полям: io.netty.channel.PendingWriteQueue.tail, io.netty.channel.PendingWriteQueue.head, io.netty.channel.PendingWriteQueue.size, io.netty.channel.PendingWriteQueue.bytes, io.netty.channel.PendingWriteQueue.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeFail(io.netty.channel.ChannelPromise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Failed to mark a promise as fa..."
        // Вызовы методов: io.netty.channel.ChannelPromise.tryFailure, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.PendingWriteQueue.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
