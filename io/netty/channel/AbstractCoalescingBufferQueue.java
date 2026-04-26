package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AbstractCoalescingBufferQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractCoalescingBufferQueue {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.util.ArrayDeque bufAndListenerPairs;
    private final io.netty.channel.PendingBytesTracker tracker;
    private int readableBytes;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected AbstractCoalescingBufferQueue(io.netty.channel.Channel arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>, io.netty.channel.PendingBytesTracker.newTracker
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs, io.netty.channel.AbstractCoalescingBufferQueue.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addFirst(io.netty.buffer.ByteBuf arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractCoalescingBufferQueue.toChannelFutureListener, io.netty.channel.AbstractCoalescingBufferQueue.addFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addFirst(io.netty.buffer.ByteBuf arg0, io.netty.channel.ChannelFutureListener arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.ArrayDeque.addFirst, io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.AbstractCoalescingBufferQueue.incrementReadableBytes
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void add(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractCoalescingBufferQueue.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void add(io.netty.buffer.ByteBuf arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractCoalescingBufferQueue.toChannelFutureListener, io.netty.channel.AbstractCoalescingBufferQueue.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void add(io.netty.buffer.ByteBuf arg0, io.netty.channel.ChannelFutureListener arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.ArrayDeque.add, io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.AbstractCoalescingBufferQueue.incrementReadableBytes
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.buffer.ByteBuf removeFirst(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.ArrayDeque.poll, java.lang.AssertionError.<init>, io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.AbstractCoalescingBufferQueue.decrementReadableBytes, java.util.ArrayDeque.peek
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs, io.netty.channel.AbstractCoalescingBufferQueue.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.buffer.ByteBuf remove(io.netty.buffer.ByteBufAllocator arg0, int arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 127
        // Строковые константы: "bytes", "aggregatePromise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositiveOrZero, io.netty.util.internal.ObjectUtil.checkNotNull, java.util.ArrayDeque.isEmpty, io.netty.channel.AbstractCoalescingBufferQueue.removeEmptyValue, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs, io.netty.channel.AbstractCoalescingBufferQueue.readableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int readableBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.readableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ArrayDeque.isEmpty
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void releaseAndFailAll(io.netty.channel.ChannelOutboundInvoker arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelOutboundInvoker.newFailedFuture, io.netty.channel.AbstractCoalescingBufferQueue.releaseAndCompleteAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void copyTo(io.netty.channel.AbstractCoalescingBufferQueue arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.ArrayDeque.addAll, io.netty.channel.AbstractCoalescingBufferQueue.incrementReadableBytes
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs, io.netty.channel.AbstractCoalescingBufferQueue.readableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeAndRemoveAll(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 93
        // Строковые константы: "Throwable being suppressed bec..."
        // Вызовы методов: io.netty.channel.AbstractCoalescingBufferQueue.decrementReadableBytes, java.util.ArrayDeque.poll, io.netty.channel.ChannelHandlerContext.voidPromise, io.netty.channel.ChannelHandlerContext.write, io.netty.channel.ChannelFuture.addListener и другие...
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.readableBytes, io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs, io.netty.channel.AbstractCoalescingBufferQueue.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract io.netty.buffer.ByteBuf compose(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2);

    protected final io.netty.buffer.ByteBuf composeIntoComposite(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.AbstractCoalescingBufferQueue.size, io.netty.buffer.ByteBufAllocator.compositeBuffer, io.netty.buffer.CompositeByteBuf.addComponent, io.netty.buffer.CompositeByteBuf.release, io.netty.util.ReferenceCountUtil.safeRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.buffer.ByteBuf copyAndCompose(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.release, io.netty.util.ReferenceCountUtil.safeRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBuf composeFirst(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.buffer.ByteBuf removeEmptyValue();

    protected final int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ArrayDeque.size
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void releaseAndCompleteAll(io.netty.channel.ChannelFuture arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "Throwable being suppressed bec..."
        // Вызовы методов: io.netty.channel.AbstractCoalescingBufferQueue.decrementReadableBytes, java.util.ArrayDeque.poll, io.netty.util.ReferenceCountUtil.safeRelease, io.netty.channel.ChannelFutureListener.operationComplete, io.netty.util.internal.logging.InternalLogger.info и другие...
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.readableBytes, io.netty.channel.AbstractCoalescingBufferQueue.bufAndListenerPairs, io.netty.channel.AbstractCoalescingBufferQueue.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void incrementReadableBytes(int arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "buffer queue length overflow: ", " + "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>, io.netty.channel.PendingBytesTracker.incrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.readableBytes, io.netty.channel.AbstractCoalescingBufferQueue.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decrementReadableBytes(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.PendingBytesTracker.decrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.AbstractCoalescingBufferQueue.readableBytes, io.netty.channel.AbstractCoalescingBufferQueue.$assertionsDisabled, io.netty.channel.AbstractCoalescingBufferQueue.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.channel.ChannelFutureListener toChannelFutureListener(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelPromise.isVoid, io.netty.channel.DelegatingChannelPromiseNotifier.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
