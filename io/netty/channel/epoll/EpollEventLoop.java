package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollEventLoop.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class EpollEventLoop extends io.netty.channel.SingleThreadEventLoop {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater WAKEN_UP_UPDATER;
    private final io.netty.channel.unix.FileDescriptor epollFd;
    private final io.netty.channel.unix.FileDescriptor eventFd;
    private final io.netty.channel.unix.FileDescriptor timerFd;
    private final io.netty.util.collection.IntObjectMap channels;
    private final boolean allowGrowing;
    private final io.netty.channel.epoll.EpollEventArray events;
    private final io.netty.channel.unix.IovArray iovArray;
    private final io.netty.channel.SelectStrategy selectStrategy;
    private final io.netty.util.IntSupplier selectNowSupplier;
    private final java.util.concurrent.Callable pendingTasksCallable;
    private volatile int wakenUp;
    private volatile int ioRatio;
    static final long MAX_SCHEDULED_DAYS;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    EpollEventLoop(io.netty.channel.EventLoopGroup arg0, java.util.concurrent.Executor arg1, int arg2, io.netty.channel.SelectStrategy arg3, io.netty.util.concurrent.RejectedExecutionHandler arg4) {
        // Байткод инструкций: 198
        // Строковые константы: "strategy", "Unable to add eventFd filedesc...", "Unable to add timerFd filedesc..."
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.<init>, io.netty.util.collection.IntObjectHashMap.<init>, io.netty.channel.unix.IovArray.<init>, io.netty.channel.epoll.EpollEventLoop$1.<init>, io.netty.channel.epoll.EpollEventLoop$2.<init> и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.DEFAULT_MAX_PENDING_TASKS, io.netty.channel.epoll.EpollEventLoop.channels, io.netty.channel.epoll.EpollEventLoop.iovArray, io.netty.channel.epoll.EpollEventLoop.selectNowSupplier, io.netty.channel.epoll.EpollEventLoop.pendingTasksCallable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.channel.unix.IovArray cleanArray() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.unix.IovArray.clear
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.iovArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void wakeup(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.epoll.Native.eventFdWrite
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.WAKEN_UP_UPDATER, io.netty.channel.epoll.EpollEventLoop.eventFd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add(io.netty.channel.epoll.AbstractEpollChannel arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.epoll.EpollEventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.epoll.Native.epollCtlAdd
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.EpollEventLoop.epollFd, io.netty.channel.epoll.AbstractEpollChannel.flags, io.netty.channel.epoll.EpollEventLoop.channels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void modify(io.netty.channel.epoll.AbstractEpollChannel arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.epoll.EpollEventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.Native.epollCtlMod
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.$assertionsDisabled, io.netty.channel.epoll.EpollEventLoop.epollFd, io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.AbstractEpollChannel.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void remove(io.netty.channel.epoll.AbstractEpollChannel arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.channel.epoll.EpollEventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.epoll.AbstractEpollChannel.isOpen, io.netty.channel.epoll.LinuxSocket.intValue, io.netty.util.collection.IntObjectMap.remove
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.EpollEventLoop.channels, io.netty.channel.epoll.EpollEventLoop.epollFd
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
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.epoll.EpollEventLoop.inEventLoop, io.netty.channel.SingleThreadEventLoop.pendingTasks, io.netty.channel.epoll.EpollEventLoop.submit, io.netty.util.concurrent.Future.syncUninterruptibly, io.netty.util.concurrent.Future.getNow
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.pendingTasksCallable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIoRatio() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIoRatio(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "ioRatio: ", " (expected: 0 < ioRatio <= 100..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.ioRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int epollWait(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Числовые константы: 1000000000, 2147483647, 1000000000, 2147483647
        // Вызовы методов: io.netty.channel.epoll.EpollEventLoop.hasTasks, io.netty.channel.epoll.EpollEventLoop.epollWaitNow, java.lang.System.nanoTime, io.netty.channel.epoll.EpollEventLoop.delayNanos, java.lang.Math.min
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.epollFd, io.netty.channel.epoll.EpollEventLoop.events, io.netty.channel.epoll.EpollEventLoop.timerFd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int epollWaitNow() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.Native.epollWait
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.epollFd, io.netty.channel.epoll.EpollEventLoop.events, io.netty.channel.epoll.EpollEventLoop.timerFd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void run() {
        // Байткод инструкций: 154
        // Вызовы методов: io.netty.channel.epoll.EpollEventLoop.hasTasks, io.netty.channel.SelectStrategy.calculateStrategy, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.getAndSet, io.netty.channel.epoll.EpollEventLoop.epollWait, io.netty.channel.unix.FileDescriptor.intValue и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.selectStrategy, io.netty.channel.epoll.EpollEventLoop.selectNowSupplier, io.netty.channel.epoll.EpollEventLoop.WAKEN_UP_UPDATER, io.netty.channel.epoll.EpollEventLoop.wakenUp, io.netty.channel.epoll.EpollEventLoop.eventFd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void handleLoopException(java.lang.Throwable arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Unexpected exception in the se..."
        // Числовые константы: 1000
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.warn, java.lang.Thread.sleep
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeAll() {
        // Байткод инструкций: 55
        // Вызовы методов: io.netty.channel.epoll.EpollEventLoop.epollWaitNow, io.netty.util.collection.IntObjectMap.size, java.util.ArrayList.<init>, io.netty.util.collection.IntObjectMap.values, java.util.Collection.iterator и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.channels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processReady(io.netty.channel.epoll.EpollEventArray arg0, int arg1) {
        // Байткод инструкций: 95
        // Вызовы методов: io.netty.channel.epoll.EpollEventArray.fd, io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.epoll.Native.eventFdRead, io.netty.channel.epoll.Native.timerFdRead, io.netty.channel.epoll.EpollEventArray.events и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.eventFd, io.netty.channel.epoll.EpollEventLoop.timerFd, io.netty.channel.epoll.EpollEventLoop.channels, io.netty.channel.epoll.Native.EPOLLERR, io.netty.channel.epoll.Native.EPOLLOUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void cleanup() {
        // Байткод инструкций: 56
        // Строковые константы: "Failed to close the epoll fd.", "Failed to close the event fd.", "Failed to close the timer fd."
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.close, io.netty.util.internal.logging.InternalLogger.warn, io.netty.channel.unix.IovArray.release, io.netty.channel.epoll.EpollEventArray.free и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.epollFd, io.netty.channel.epoll.EpollEventLoop.logger, io.netty.channel.epoll.EpollEventLoop.eventFd, io.netty.channel.epoll.EpollEventLoop.timerFd, io.netty.channel.epoll.EpollEventLoop.iovArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void validateScheduled(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "days: ", " (expected: < "
        // Вызовы методов: java.util.concurrent.TimeUnit.toDays, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollEventLoop.MAX_SCHEDULED_DAYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$000(io.netty.channel.epoll.EpollEventLoop arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollEventLoop.epollWaitNow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$101(io.netty.channel.epoll.EpollEventLoop arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.SingleThreadEventLoop.pendingTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
