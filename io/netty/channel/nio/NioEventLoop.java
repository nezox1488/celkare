package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/NioEventLoop.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class NioEventLoop extends io.netty.channel.SingleThreadEventLoop {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int CLEANUP_INTERVAL = 256;
    private static final boolean DISABLE_KEYSET_OPTIMIZATION;
    private static final int MIN_PREMATURE_SELECTOR_RETURNS = 3;
    private static final int SELECTOR_AUTO_REBUILD_THRESHOLD;
    private final io.netty.util.IntSupplier selectNowSupplier;
    private final java.util.concurrent.Callable pendingTasksCallable;
    static final long MAX_SCHEDULED_DAYS = 1095;
    private java.nio.channels.Selector selector;
    private java.nio.channels.Selector unwrappedSelector;
    private io.netty.channel.nio.SelectedSelectionKeySet selectedKeys;
    private final java.nio.channels.spi.SelectorProvider provider;
    private final java.util.concurrent.atomic.AtomicBoolean wakenUp;
    private final io.netty.channel.SelectStrategy selectStrategy;
    private volatile int ioRatio;
    private int cancelledKeys;
    private boolean needsToSelectAgain;

    // ========== МЕТОДЫ ==========

    NioEventLoop(io.netty.channel.nio.NioEventLoopGroup arg0, java.util.concurrent.Executor arg1, java.nio.channels.spi.SelectorProvider arg2, io.netty.channel.SelectStrategy arg3, io.netty.util.concurrent.RejectedExecutionHandler arg4) {
        // Байткод инструкций: 61
        // Строковые константы: "selectorProvider", "selectStrategy"
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.<init>, io.netty.channel.nio.NioEventLoop$1.<init>, io.netty.channel.nio.NioEventLoop$2.<init>, java.util.concurrent.atomic.AtomicBoolean.<init>, java.lang.NullPointerException.<init> и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.DEFAULT_MAX_PENDING_TASKS, io.netty.channel.nio.NioEventLoop.selectNowSupplier, io.netty.channel.nio.NioEventLoop.pendingTasksCallable, io.netty.channel.nio.NioEventLoop.wakenUp, io.netty.channel.nio.NioEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.nio.NioEventLoop$SelectorTuple openSelector() {
        // Байткод инструкций: 111
        // Строковые константы: "failed to open a new selector", "failed to instrument a special...", "failed to instrument a special..." и еще 1
        // Вызовы методов: java.nio.channels.spi.SelectorProvider.openSelector, io.netty.channel.ChannelException.<init>, io.netty.channel.nio.NioEventLoop$SelectorTuple.<init>, io.netty.channel.nio.SelectedSelectionKeySet.<init>, io.netty.channel.nio.NioEventLoop$4.<init> и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.provider, io.netty.channel.nio.NioEventLoop.DISABLE_KEYSET_OPTIMIZATION, io.netty.channel.nio.NioEventLoop.logger, io.netty.channel.nio.NioEventLoop.selectedKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.channels.spi.SelectorProvider selectorProvider() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Queue newTaskQueue(int arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.util.internal.PlatformDependent.newMpscQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int pendingTasks() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.nio.NioEventLoop.inEventLoop, io.netty.channel.SingleThreadEventLoop.pendingTasks, io.netty.channel.nio.NioEventLoop.submit, io.netty.util.concurrent.Future.syncUninterruptibly, io.netty.util.concurrent.Future.getNow
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.pendingTasksCallable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void register(java.nio.channels.SelectableChannel arg0, int arg1, io.netty.channel.nio.NioTask arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "ch", "interestOps must be non-zero.", "invalid interestOps: " и еще 4
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, java.nio.channels.SelectableChannel.validOps, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIoRatio() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIoRatio(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "ioRatio: ", " (expected: 0 < ioRatio <= 100..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rebuildSelector() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.nio.NioEventLoop.inEventLoop, io.netty.channel.nio.NioEventLoop$6.<init>, io.netty.channel.nio.NioEventLoop.execute, io.netty.channel.nio.NioEventLoop.rebuildSelector0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rebuildSelector0() {
        // Байткод инструкций: 140
        // Строковые константы: "Failed to create a new Selecto...", "Failed to re-register a Channe...", "Failed to close the old Select..." и еще 2
        // Вызовы методов: io.netty.channel.nio.NioEventLoop.openSelector, io.netty.util.internal.logging.InternalLogger.warn, java.nio.channels.Selector.keys, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selector, io.netty.channel.nio.NioEventLoop.logger, io.netty.channel.nio.NioEventLoop$SelectorTuple.unwrappedSelector, io.netty.channel.nio.AbstractNioChannel.selectionKey, io.netty.channel.nio.NioEventLoop$SelectorTuple.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void run() {
        // Байткод инструкций: 125
        // Вызовы методов: io.netty.channel.nio.NioEventLoop.hasTasks, io.netty.channel.SelectStrategy.calculateStrategy, java.util.concurrent.atomic.AtomicBoolean.getAndSet, io.netty.channel.nio.NioEventLoop.select, java.util.concurrent.atomic.AtomicBoolean.get и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selectStrategy, io.netty.channel.nio.NioEventLoop.selectNowSupplier, io.netty.channel.nio.NioEventLoop.wakenUp, io.netty.channel.nio.NioEventLoop.selector, io.netty.channel.nio.NioEventLoop.cancelledKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void handleLoopException(java.lang.Throwable arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Unexpected exception in the se..."
        // Числовые константы: 1000
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.warn, java.lang.Thread.sleep
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processSelectedKeys() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.nio.NioEventLoop.processSelectedKeysOptimized, java.nio.channels.Selector.selectedKeys, io.netty.channel.nio.NioEventLoop.processSelectedKeysPlain
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selectedKeys, io.netty.channel.nio.NioEventLoop.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void cleanup() {
        // Байткод инструкций: 14
        // Строковые константы: "Failed to close a selector."
        // Вызовы методов: java.nio.channels.Selector.close, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selector, io.netty.channel.nio.NioEventLoop.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void cancel(java.nio.channels.SelectionKey arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.channels.SelectionKey.cancel
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.cancelledKeys, io.netty.channel.nio.NioEventLoop.needsToSelectAgain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Runnable pollTask() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.pollTask, io.netty.channel.nio.NioEventLoop.selectAgain
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.needsToSelectAgain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processSelectedKeysPlain(java.util.Set arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Set.isEmpty, java.util.Set.iterator, java.util.Iterator.next, java.nio.channels.SelectionKey.attachment, java.util.Iterator.remove и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.needsToSelectAgain, io.netty.channel.nio.NioEventLoop.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processSelectedKeysOptimized() {
        // Байткод инструкций: 58
        // Вызовы методов: java.nio.channels.SelectionKey.attachment, io.netty.channel.nio.NioEventLoop.processSelectedKey, io.netty.channel.nio.SelectedSelectionKeySet.reset, io.netty.channel.nio.NioEventLoop.selectAgain и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selectedKeys, io.netty.channel.nio.SelectedSelectionKeySet.size, io.netty.channel.nio.SelectedSelectionKeySet.keys, io.netty.channel.nio.NioEventLoop.needsToSelectAgain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processSelectedKey(java.nio.channels.SelectionKey arg0, io.netty.channel.nio.AbstractNioChannel arg1) {
        // Байткод инструкций: 78
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.unsafe, java.nio.channels.SelectionKey.isValid, io.netty.channel.nio.AbstractNioChannel.eventLoop, io.netty.channel.nio.AbstractNioChannel$NioUnsafe.voidPromise, io.netty.channel.nio.AbstractNioChannel$NioUnsafe.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void processSelectedKey(java.nio.channels.SelectionKey arg0, io.netty.channel.nio.NioTask arg1) {
        // Байткод инструкций: 88
        // Вызовы методов: java.nio.channels.SelectionKey.channel, io.netty.channel.nio.NioTask.channelReady, java.nio.channels.SelectionKey.cancel, io.netty.channel.nio.NioEventLoop.invokeChannelUnregistered, java.nio.channels.SelectionKey.isValid и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeAll() {
        // Байткод инструкций: 68
        // Вызовы методов: io.netty.channel.nio.NioEventLoop.selectAgain, java.nio.channels.Selector.keys, java.util.Set.size, java.util.ArrayList.<init>, java.util.Set.iterator и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void invokeChannelUnregistered(io.netty.channel.nio.NioTask arg0, java.nio.channels.SelectionKey arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 16
        // Строковые константы: "Unexpected exception while run..."
        // Вызовы методов: java.nio.channels.SelectionKey.channel, io.netty.channel.nio.NioTask.channelUnregistered, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void wakeup(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.compareAndSet, java.nio.channels.Selector.wakeup
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.wakenUp, io.netty.channel.nio.NioEventLoop.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.nio.channels.Selector unwrappedSelector() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.unwrappedSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int selectNow() throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: java.nio.channels.Selector.selectNow, java.util.concurrent.atomic.AtomicBoolean.get, java.nio.channels.Selector.wakeup
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selector, io.netty.channel.nio.NioEventLoop.wakenUp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void select(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 163
        // Строковые константы: "Selector.select() returned pre...", "Selector.select() returned pre...", "Selector.select() returned pre..." и еще 1
        // Числовые константы: 500000, 1000000
        // Вызовы методов: java.lang.System.nanoTime, io.netty.channel.nio.NioEventLoop.delayNanos, java.nio.channels.Selector.selectNow, io.netty.channel.nio.NioEventLoop.hasTasks, java.util.concurrent.atomic.AtomicBoolean.compareAndSet и другие...
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.selector, io.netty.channel.nio.NioEventLoop.wakenUp, io.netty.channel.nio.NioEventLoop.logger, java.util.concurrent.TimeUnit.MILLISECONDS, io.netty.channel.nio.NioEventLoop.SELECTOR_AUTO_REBUILD_THRESHOLD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void selectAgain() {
        // Байткод инструкций: 18
        // Строковые константы: "Failed to update SelectionKeys..."
        // Вызовы методов: java.nio.channels.Selector.selectNow, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.nio.NioEventLoop.needsToSelectAgain, io.netty.channel.nio.NioEventLoop.selector, io.netty.channel.nio.NioEventLoop.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void validateScheduled(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "days: ", " (expected: < "
        // Числовые константы: 1095, 1095
        // Вызовы методов: java.util.concurrent.TimeUnit.toDays, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$001(io.netty.channel.nio.NioEventLoop arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.pendingTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$100(io.netty.channel.nio.NioEventLoop arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.nio.NioEventLoop.rebuildSelector0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
