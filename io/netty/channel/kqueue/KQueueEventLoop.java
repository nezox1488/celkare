package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueEventLoop.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class KQueueEventLoop extends io.netty.channel.SingleThreadEventLoop {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater WAKEN_UP_UPDATER;
    private static final int KQUEUE_WAKE_UP_IDENT = 0;
    private final io.netty.channel.kqueue.NativeLongArray jniChannelPointers;
    private final boolean allowGrowing;
    private final io.netty.channel.unix.FileDescriptor kqueueFd;
    private final io.netty.channel.kqueue.KQueueEventArray changeList;
    private final io.netty.channel.kqueue.KQueueEventArray eventList;
    private final io.netty.channel.SelectStrategy selectStrategy;
    private final io.netty.channel.unix.IovArray iovArray;
    private final io.netty.util.IntSupplier selectNowSupplier;
    private final java.util.concurrent.Callable pendingTasksCallable;
    private volatile int wakenUp;
    private volatile int ioRatio;
    static final long MAX_SCHEDULED_DAYS = 1095;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    KQueueEventLoop(io.netty.channel.EventLoopGroup arg0, java.util.concurrent.Executor arg1, int arg2, io.netty.channel.SelectStrategy arg3, io.netty.util.concurrent.RejectedExecutionHandler arg4) {
        // Байткод инструкций: 92
        // Строковые константы: "strategy", "kevent failed to add user even..."
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.<init>, io.netty.channel.unix.IovArray.<init>, io.netty.channel.kqueue.KQueueEventLoop$1.<init>, io.netty.channel.kqueue.KQueueEventLoop$2.<init>, io.netty.util.internal.ObjectUtil.checkNotNull и другие...
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.DEFAULT_MAX_PENDING_TASKS, io.netty.channel.kqueue.KQueueEventLoop.iovArray, io.netty.channel.kqueue.KQueueEventLoop.selectNowSupplier, io.netty.channel.kqueue.KQueueEventLoop.pendingTasksCallable, io.netty.channel.kqueue.KQueueEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void evSet(io.netty.channel.kqueue.AbstractKQueueChannel arg0, short arg1, short arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.evSet
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.changeList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void remove(io.netty.channel.kqueue.AbstractKQueueChannel arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.kqueue.NativeLongArray.add
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.$assertionsDisabled, io.netty.channel.kqueue.AbstractKQueueChannel.jniSelfPtr, io.netty.channel.kqueue.KQueueEventLoop.jniChannelPointers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.channel.unix.IovArray cleanArray() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.unix.IovArray.clear
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.iovArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void wakeup(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.channel.kqueue.KQueueEventLoop.wakeup
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.WAKEN_UP_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void wakeup() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.kqueue.Native.keventTriggerUserEvent
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.kqueueFd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int kqueueWait(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Числовые константы: 1000000000, 2147483647, 1000000000, 2147483647
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoop.hasTasks, io.netty.channel.kqueue.KQueueEventLoop.kqueueWaitNow, java.lang.System.nanoTime, io.netty.channel.kqueue.KQueueEventLoop.delayNanos, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int kqueueWaitNow() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoop.kqueueWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int kqueueWait(int arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoop.deleteJniChannelPointers, io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.kqueue.Native.keventWait, io.netty.channel.kqueue.KQueueEventArray.clear
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.kqueueFd, io.netty.channel.kqueue.KQueueEventLoop.changeList, io.netty.channel.kqueue.KQueueEventLoop.eventList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void deleteJniChannelPointers() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.kqueue.NativeLongArray.isEmpty, io.netty.channel.kqueue.NativeLongArray.memoryAddress, io.netty.channel.kqueue.NativeLongArray.memoryAddressEnd, io.netty.channel.kqueue.KQueueEventArray.deleteGlobalRefs, io.netty.channel.kqueue.NativeLongArray.clear
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.jniChannelPointers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processReady(int arg0) {
        // Байткод инструкций: 121
        // Строковые константы: "events[{}]=[{}, {}] had no cha..."
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.filter, io.netty.channel.kqueue.KQueueEventArray.flags, io.netty.channel.kqueue.KQueueEventArray.fd, java.lang.AssertionError.<init>, io.netty.channel.kqueue.KQueueEventArray.channel и другие...
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.eventList, io.netty.channel.kqueue.Native.EVFILT_USER, io.netty.channel.kqueue.Native.EV_ERROR, io.netty.channel.kqueue.KQueueEventLoop.$assertionsDisabled, io.netty.channel.kqueue.KQueueEventLoop.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void run() {
        // Байткод инструкций: 148
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoop.hasTasks, io.netty.channel.SelectStrategy.calculateStrategy, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.getAndSet, io.netty.channel.kqueue.KQueueEventLoop.kqueueWait, io.netty.channel.kqueue.KQueueEventLoop.wakeup и другие...
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.selectStrategy, io.netty.channel.kqueue.KQueueEventLoop.selectNowSupplier, io.netty.channel.kqueue.KQueueEventLoop.WAKEN_UP_UPDATER, io.netty.channel.kqueue.KQueueEventLoop.wakenUp, io.netty.channel.kqueue.KQueueEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoop.inEventLoop, io.netty.channel.SingleThreadEventLoop.pendingTasks, io.netty.channel.kqueue.KQueueEventLoop.submit, io.netty.util.concurrent.Future.syncUninterruptibly, io.netty.util.concurrent.Future.getNow
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.pendingTasksCallable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIoRatio() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIoRatio(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "ioRatio: ", " (expected: 0 < ioRatio <= 100..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void cleanup() {
        // Байткод инструкций: 42
        // Строковые константы: "Failed to close the kqueue fd."
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.close, io.netty.util.internal.logging.InternalLogger.warn, io.netty.channel.kqueue.KQueueEventLoop.deleteJniChannelPointers, io.netty.channel.kqueue.NativeLongArray.free, io.netty.channel.kqueue.KQueueEventArray.free
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.kqueueFd, io.netty.channel.kqueue.KQueueEventLoop.logger, io.netty.channel.kqueue.KQueueEventLoop.jniChannelPointers, io.netty.channel.kqueue.KQueueEventLoop.changeList, io.netty.channel.kqueue.KQueueEventLoop.eventList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeAll() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoop.kqueueWaitNow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void handleLoopException(java.lang.Throwable arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Unexpected exception in the se..."
        // Числовые константы: 1000
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.warn, java.lang.Thread.sleep
        // Доступ к полям: io.netty.channel.kqueue.KQueueEventLoop.logger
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

    static int access$000(io.netty.channel.kqueue.KQueueEventLoop arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventLoop.kqueueWaitNow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$101(io.netty.channel.kqueue.KQueueEventLoop arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.pendingTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
