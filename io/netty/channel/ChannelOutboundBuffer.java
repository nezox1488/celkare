package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelOutboundBuffer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ChannelOutboundBuffer {

    // ========== ПОЛЯ ==========
    static final int CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD;
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.util.concurrent.FastThreadLocal NIO_BUFFERS;
    private final io.netty.channel.Channel channel;
    private io.netty.channel.ChannelOutboundBuffer$Entry flushedEntry;
    private io.netty.channel.ChannelOutboundBuffer$Entry unflushedEntry;
    private io.netty.channel.ChannelOutboundBuffer$Entry tailEntry;
    private int flushed;
    private int nioBufferCount;
    private long nioBufferSize;
    private boolean inFail;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater TOTAL_PENDING_SIZE_UPDATER;
    private volatile long totalPendingSize;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater UNWRITABLE_UPDATER;
    private volatile int unwritable;
    private volatile java.lang.Runnable fireChannelWritabilityChangedTask;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    ChannelOutboundBuffer(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addMessage(java.lang.Object arg0, int arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.total, io.netty.channel.ChannelOutboundBuffer$Entry.newInstance, io.netty.channel.ChannelOutboundBuffer.incrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.tailEntry, io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.next, io.netty.channel.ChannelOutboundBuffer.unflushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.pendingSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addFlush() {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.ChannelOutboundBuffer$Entry.cancel, io.netty.channel.ChannelOutboundBuffer.decrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.unflushedEntry, io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer.flushed, io.netty.channel.ChannelOutboundBuffer$Entry.promise, io.netty.channel.ChannelOutboundBuffer$Entry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void incrementPendingOutboundBytes(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.incrementPendingOutboundBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void incrementPendingOutboundBytes(long arg0, boolean arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongFieldUpdater.addAndGet, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getWriteBufferHighWaterMark, io.netty.channel.ChannelOutboundBuffer.setUnwritable
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.TOTAL_PENDING_SIZE_UPDATER, io.netty.channel.ChannelOutboundBuffer.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void decrementPendingOutboundBytes(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.decrementPendingOutboundBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decrementPendingOutboundBytes(long arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongFieldUpdater.addAndGet, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getWriteBufferLowWaterMark, io.netty.channel.ChannelOutboundBuffer.setWritable
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.TOTAL_PENDING_SIZE_UPDATER, io.netty.channel.ChannelOutboundBuffer.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long total(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Числовые константы: -1
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.FileRegion.count, io.netty.buffer.ByteBufHolder.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object current() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void progress(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.ChannelProgressivePromise.tryProgress
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer.$assertionsDisabled, io.netty.channel.ChannelOutboundBuffer$Entry.promise, io.netty.channel.ChannelOutboundBuffer$Entry.progress, io.netty.channel.ChannelOutboundBuffer$Entry.total
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove() {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.clearNioBuffers, io.netty.channel.ChannelOutboundBuffer.removeEntry, io.netty.util.ReferenceCountUtil.safeRelease, io.netty.channel.ChannelOutboundBuffer.safeSuccess, io.netty.channel.ChannelOutboundBuffer.decrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.msg, io.netty.channel.ChannelOutboundBuffer$Entry.promise, io.netty.channel.ChannelOutboundBuffer$Entry.pendingSize, io.netty.channel.ChannelOutboundBuffer$Entry.cancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.remove0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean remove0(java.lang.Throwable arg0, boolean arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.clearNioBuffers, io.netty.channel.ChannelOutboundBuffer.removeEntry, io.netty.util.ReferenceCountUtil.safeRelease, io.netty.channel.ChannelOutboundBuffer.safeFail, io.netty.channel.ChannelOutboundBuffer.decrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.msg, io.netty.channel.ChannelOutboundBuffer$Entry.promise, io.netty.channel.ChannelOutboundBuffer$Entry.pendingSize, io.netty.channel.ChannelOutboundBuffer$Entry.cancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void removeEntry(io.netty.channel.ChannelOutboundBuffer$Entry arg0) {
        // Байткод инструкций: 29
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.flushed, io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer.tailEntry, io.netty.channel.ChannelOutboundBuffer.unflushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeBytes(long arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, java.lang.AssertionError.<init>, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.writerIndex, io.netty.channel.ChannelOutboundBuffer.progress и другие...
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearNioBuffers() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, java.util.Arrays.fill
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.nioBufferCount, io.netty.channel.ChannelOutboundBuffer.NIO_BUFFERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.ByteBuffer[] nioBuffers() {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.nioBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, long arg1) {
        // Байткод инструкций: 195
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.concurrent.FastThreadLocal.get, io.netty.channel.ChannelOutboundBuffer.isFlushedEntry, io.netty.buffer.ByteBuf.readerIndex и другие...
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.$assertionsDisabled, io.netty.channel.ChannelOutboundBuffer.NIO_BUFFERS, io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.msg, io.netty.channel.ChannelOutboundBuffer$Entry.cancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer[] expandNioBufferArray(java.nio.ByteBuffer[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.nioBufferCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long nioBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.nioBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isWritable() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.unwritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getUserDefinedWritability(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.writabilityMask
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.unwritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setUserDefinedWritability(int arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.setUserDefinedWritability, io.netty.channel.ChannelOutboundBuffer.clearUserDefinedWritability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setUserDefinedWritability(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.writabilityMask, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.channel.ChannelOutboundBuffer.fireChannelWritabilityChanged
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.unwritable, io.netty.channel.ChannelOutboundBuffer.UNWRITABLE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearUserDefinedWritability(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.writabilityMask, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.channel.ChannelOutboundBuffer.fireChannelWritabilityChanged
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.unwritable, io.netty.channel.ChannelOutboundBuffer.UNWRITABLE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int writabilityMask(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "index: ", " (expected: 1~31)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setWritable(boolean arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.channel.ChannelOutboundBuffer.fireChannelWritabilityChanged
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.unwritable, io.netty.channel.ChannelOutboundBuffer.UNWRITABLE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setUnwritable(boolean arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.channel.ChannelOutboundBuffer.fireChannelWritabilityChanged
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.unwritable, io.netty.channel.ChannelOutboundBuffer.UNWRITABLE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fireChannelWritabilityChanged(boolean arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.channel.Channel.pipeline, io.netty.channel.ChannelOutboundBuffer$2.<init>, io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.execute, io.netty.channel.ChannelPipeline.fireChannelWritabilityChanged
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.channel, io.netty.channel.ChannelOutboundBuffer.fireChannelWritabilityChangedTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.flushed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.flushed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void failFlushed(java.lang.Throwable arg0, boolean arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.remove0
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.inFail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void close(java.lang.Throwable arg0, boolean arg1) {
        // Байткод инструкций: 87
        // Строковые константы: "close() must be invoked after ...", "close() must be invoked after ..."
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.channel.ChannelOutboundBuffer$3.<init>, io.netty.channel.EventLoop.execute, io.netty.channel.Channel.isOpen, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.inFail, io.netty.channel.ChannelOutboundBuffer.channel, io.netty.channel.ChannelOutboundBuffer.unflushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.pendingSize, io.netty.channel.ChannelOutboundBuffer.TOTAL_PENDING_SIZE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void close(java.nio.channels.ClosedChannelException arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeSuccess(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.PromiseNotificationUtil.trySuccess
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeFail(io.netty.channel.ChannelPromise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.PromiseNotificationUtil.tryFailure
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recycle() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long totalPendingWriteBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.totalPendingSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long bytesBeforeUnwritable() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getWriteBufferHighWaterMark, io.netty.channel.ChannelOutboundBuffer.isWritable
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.channel, io.netty.channel.ChannelOutboundBuffer.totalPendingSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long bytesBeforeWritable() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getWriteBufferLowWaterMark, io.netty.channel.ChannelOutboundBuffer.isWritable
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.totalPendingSize, io.netty.channel.ChannelOutboundBuffer.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void forEachFlushedMessage(io.netty.channel.ChannelOutboundBuffer$MessageProcessor arg0) throws java.lang.Exception {
        // Байткод инструкций: 33
        // Строковые константы: "processor"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.ChannelOutboundBuffer$MessageProcessor.processMessage, io.netty.channel.ChannelOutboundBuffer.isFlushedEntry
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.flushedEntry, io.netty.channel.ChannelOutboundBuffer$Entry.cancelled, io.netty.channel.ChannelOutboundBuffer$Entry.msg, io.netty.channel.ChannelOutboundBuffer$Entry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isFlushedEntry(io.netty.channel.ChannelOutboundBuffer$Entry arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: io.netty.channel.ChannelOutboundBuffer.unflushedEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
