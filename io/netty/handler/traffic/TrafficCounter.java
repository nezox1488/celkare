package io.netty.handler.traffic;

// Декомпилировано с демаппингом из: io/netty/handler/traffic/TrafficCounter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TrafficCounter {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.util.concurrent.atomic.AtomicLong currentWrittenBytes;
    private final java.util.concurrent.atomic.AtomicLong currentReadBytes;
    private long writingTime;
    private long readingTime;
    private final java.util.concurrent.atomic.AtomicLong cumulativeWrittenBytes;
    private final java.util.concurrent.atomic.AtomicLong cumulativeReadBytes;
    private long lastCumulativeTime;
    private long lastWriteThroughput;
    private long lastReadThroughput;
    final java.util.concurrent.atomic.AtomicLong lastTime;
    private volatile long lastWrittenBytes;
    private volatile long lastReadBytes;
    private volatile long lastWritingTime;
    private volatile long lastReadingTime;
    private final java.util.concurrent.atomic.AtomicLong realWrittenBytes;
    private long realWriteThroughput;
    final java.util.concurrent.atomic.AtomicLong checkInterval;
    final java.lang.String name;
    final io.netty.handler.traffic.AbstractTrafficShapingHandler trafficShapingHandler;
    final java.util.concurrent.ScheduledExecutorService executor;
    java.lang.Runnable monitor;
    volatile java.util.concurrent.ScheduledFuture scheduledFuture;
    volatile boolean monitorActive;

    // ========== МЕТОДЫ ==========

    public static long milliSecondFromNano() {
        // Байткод инструкций: 4
        // Числовые константы: 1000000
        // Вызовы методов: java.lang.System.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void start() {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, java.util.concurrent.atomic.AtomicLong.set, java.util.concurrent.atomic.AtomicLong.get, io.netty.handler.traffic.TrafficCounter$TrafficMonitoringTask.<init>, java.util.concurrent.ScheduledExecutorService.schedule
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.monitorActive, io.netty.handler.traffic.TrafficCounter.lastTime, io.netty.handler.traffic.TrafficCounter.checkInterval, io.netty.handler.traffic.TrafficCounter.executor, io.netty.handler.traffic.TrafficCounter.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void stop() {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.resetAccounting, io.netty.handler.traffic.AbstractTrafficShapingHandler.doAccounting, java.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.monitorActive, io.netty.handler.traffic.TrafficCounter.trafficShapingHandler, io.netty.handler.traffic.TrafficCounter.scheduledFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void resetAccounting(long arg0) {
        // Байткод инструкций: 97
        // Строковые константы: "Acct schedule not ok: ", " > 2*", " from "
        // Числовые константы: 1000, 1000, 1000
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.getAndSet, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, io.netty.handler.traffic.TrafficCounter.checkInterval, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastTime, io.netty.handler.traffic.TrafficCounter.logger, io.netty.handler.traffic.TrafficCounter.name, io.netty.handler.traffic.TrafficCounter.currentReadBytes, io.netty.handler.traffic.TrafficCounter.lastReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TrafficCounter(java.util.concurrent.ScheduledExecutorService arg0, java.lang.String arg1, long arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "name"
        // Числовые константы: 1000
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicLong.<init>, java.lang.NullPointerException.<init>, io.netty.handler.traffic.TrafficCounter.init и другие...
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.currentWrittenBytes, io.netty.handler.traffic.TrafficCounter.currentReadBytes, io.netty.handler.traffic.TrafficCounter.cumulativeWrittenBytes, io.netty.handler.traffic.TrafficCounter.cumulativeReadBytes, io.netty.handler.traffic.TrafficCounter.lastTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TrafficCounter(io.netty.handler.traffic.AbstractTrafficShapingHandler arg0, java.util.concurrent.ScheduledExecutorService arg1, java.lang.String arg2, long arg3) {
        // Байткод инструкций: 67
        // Строковые константы: "trafficShapingHandler", "name"
        // Числовые константы: 1000
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicLong.<init>, java.lang.IllegalArgumentException.<init>, java.lang.NullPointerException.<init>, io.netty.handler.traffic.TrafficCounter.init и другие...
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.currentWrittenBytes, io.netty.handler.traffic.TrafficCounter.currentReadBytes, io.netty.handler.traffic.TrafficCounter.cumulativeWrittenBytes, io.netty.handler.traffic.TrafficCounter.cumulativeReadBytes, io.netty.handler.traffic.TrafficCounter.lastTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.System.currentTimeMillis, io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.configure
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastCumulativeTime, io.netty.handler.traffic.TrafficCounter.writingTime, io.netty.handler.traffic.TrafficCounter.readingTime, io.netty.handler.traffic.TrafficCounter.lastWritingTime, io.netty.handler.traffic.TrafficCounter.lastReadingTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void configure(long arg0) {
        // Байткод инструкций: 29
        // Числовые константы: 10, 10
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.getAndSet, io.netty.handler.traffic.TrafficCounter.stop, io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, java.util.concurrent.atomic.AtomicLong.set, io.netty.handler.traffic.TrafficCounter.start
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.checkInterval, io.netty.handler.traffic.TrafficCounter.lastTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void bytesRecvFlowControl(long arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.addAndGet
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.currentReadBytes, io.netty.handler.traffic.TrafficCounter.cumulativeReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void bytesWriteFlowControl(long arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.addAndGet
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.currentWrittenBytes, io.netty.handler.traffic.TrafficCounter.cumulativeWrittenBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void bytesRealWriteFlowControl(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.addAndGet
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.realWrittenBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long checkInterval() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.checkInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastReadThroughput() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastReadThroughput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastWriteThroughput() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastWriteThroughput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastReadBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastWrittenBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastWrittenBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long currentReadBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.currentReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long currentWrittenBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.currentWrittenBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastTime() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long cumulativeWrittenBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.cumulativeWrittenBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long cumulativeReadBytes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.cumulativeReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastCumulativeTime() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastCumulativeTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.concurrent.atomic.AtomicLong getRealWrittenBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.realWrittenBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getRealWriteThroughput() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.realWriteThroughput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void resetCumulativeTime() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.concurrent.atomic.AtomicLong.set
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastCumulativeTime, io.netty.handler.traffic.TrafficCounter.cumulativeReadBytes, io.netty.handler.traffic.TrafficCounter.cumulativeWrittenBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long readTimeToWait(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.readTimeToWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long readTimeToWait(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 199
        // Строковые константы: "Time: ", "Time: "
        // Числовые константы: 10, 1000, 10, 1000, 10
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.bytesRecvFlowControl, java.util.concurrent.atomic.AtomicLong.get, java.lang.Math.max, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastTime, io.netty.handler.traffic.TrafficCounter.currentReadBytes, io.netty.handler.traffic.TrafficCounter.readingTime, io.netty.handler.traffic.TrafficCounter.lastReadBytes, io.netty.handler.traffic.TrafficCounter.lastReadingTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long writeTimeToWait(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.writeTimeToWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long writeTimeToWait(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 199
        // Строковые константы: "Time: ", "Time: "
        // Числовые константы: 10, 1000, 10, 1000, 10
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.bytesWriteFlowControl, java.util.concurrent.atomic.AtomicLong.get, java.lang.Math.max, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.lastTime, io.netty.handler.traffic.TrafficCounter.currentWrittenBytes, io.netty.handler.traffic.TrafficCounter.lastWrittenBytes, io.netty.handler.traffic.TrafficCounter.writingTime, io.netty.handler.traffic.TrafficCounter.lastWritingTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 68
        // Строковые константы: "Monitor ", " Current Speed Read: ", " KB/s, " и еще 10
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.concurrent.atomic.AtomicLong.get, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.traffic.TrafficCounter.name, io.netty.handler.traffic.TrafficCounter.lastReadThroughput, io.netty.handler.traffic.TrafficCounter.lastWriteThroughput, io.netty.handler.traffic.TrafficCounter.realWriteThroughput, io.netty.handler.traffic.TrafficCounter.currentReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
