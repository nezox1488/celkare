package io.netty.handler.traffic;

// Декомпилировано с демаппингом из: io/netty/handler/traffic/AbstractTrafficShapingHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractTrafficShapingHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    public static final long DEFAULT_CHECK_INTERVAL = 1000;
    public static final long DEFAULT_MAX_TIME = 15000;
    static final long DEFAULT_MAX_SIZE = 4194304;
    static final long MINIMAL_WAIT = 10;
    protected io.netty.handler.traffic.TrafficCounter trafficCounter;
    private volatile long writeLimit;
    private volatile long readLimit;
    protected volatile long maxTime;
    protected volatile long checkInterval;
    static final io.netty.util.AttributeKey READ_SUSPENDED;
    static final io.netty.util.AttributeKey REOPEN_TASK;
    volatile long maxWriteDelay;
    volatile long maxWriteSize;
    final int userDefinedWritabilityIndex;
    static final int CHANNEL_DEFAULT_USER_DEFINED_WRITABILITY_INDEX = 1;
    static final int GLOBAL_DEFAULT_USER_DEFINED_WRITABILITY_INDEX = 2;
    static final int GLOBALCHANNEL_DEFAULT_USER_DEFINED_WRITABILITY_INDEX = 3;

    // ========== МЕТОДЫ ==========

    void setTrafficCounter(io.netty.handler.traffic.TrafficCounter arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int userDefinedWritabilityIndex() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected AbstractTrafficShapingHandler(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 41
        // Строковые константы: "maxTime must be positive"
        // Числовые константы: 15000, 1000, 4000, 4194304
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, java.lang.IllegalArgumentException.<init>, io.netty.handler.traffic.AbstractTrafficShapingHandler.userDefinedWritabilityIndex
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.maxTime, io.netty.handler.traffic.AbstractTrafficShapingHandler.checkInterval, io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteDelay, io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteSize, io.netty.handler.traffic.AbstractTrafficShapingHandler.userDefinedWritabilityIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractTrafficShapingHandler(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 15000
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractTrafficShapingHandler(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Числовые константы: 1000, 15000
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractTrafficShapingHandler() {
        // Байткод инструкций: 7
        // Числовые константы: 1000, 15000
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractTrafficShapingHandler(long arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 15000
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void configure(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.configure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void configure(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.resetAccounting
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.writeLimit, io.netty.handler.traffic.AbstractTrafficShapingHandler.readLimit, io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void configure(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.configure
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.checkInterval, io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getWriteLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.writeLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setWriteLimit(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.resetAccounting
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.writeLimit, io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getReadLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.readLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setReadLimit(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.resetAccounting
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.readLimit, io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getCheckInterval() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.checkInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setCheckInterval(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.configure
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.checkInterval, io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaxTimeWait(long arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "maxTime must be positive"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.maxTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxTimeWait() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.maxTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getMaxWriteDelay() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setMaxWriteDelay(long arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "maxWriteDelay must be positive"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxWriteSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setMaxWriteSize(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doAccounting(io.netty.handler.traffic.TrafficCounter arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void releaseReadSuspended(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.attr, java.lang.Boolean.valueOf, io.netty.util.Attribute.set, io.netty.channel.Channel.config
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.READ_SUSPENDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 135
        // Строковые константы: "Read suspend: ", "Suspend final status => ", " will reopened at: "
        // Числовые константы: 10
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.calculateSize, io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.readTimeToWait, io.netty.handler.traffic.AbstractTrafficShapingHandler.checkWaitReadTime, io.netty.channel.ChannelHandlerContext.channel и другие...
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter, io.netty.handler.traffic.AbstractTrafficShapingHandler.readLimit, io.netty.handler.traffic.AbstractTrafficShapingHandler.maxTime, io.netty.handler.traffic.AbstractTrafficShapingHandler.logger, io.netty.handler.traffic.AbstractTrafficShapingHandler.READ_SUSPENDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long checkWaitReadTime(io.netty.channel.ChannelHandlerContext arg0, long arg1, long arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void informReadOperation(io.netty.channel.ChannelHandlerContext arg0, long arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static boolean isHandlerActive(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.attr, io.netty.util.Attribute.get, java.lang.Boolean.equals
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.READ_SUSPENDED, java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void read(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.isHandlerActive, io.netty.channel.ChannelHandlerContext.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 69
        // Строковые константы: "Write suspend: "
        // Числовые константы: 10
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.calculateSize, io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.writeTimeToWait, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter, io.netty.handler.traffic.AbstractTrafficShapingHandler.writeLimit, io.netty.handler.traffic.AbstractTrafficShapingHandler.maxTime, io.netty.handler.traffic.AbstractTrafficShapingHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void submitWrite(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.calculateSize, io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.AbstractTrafficShapingHandler.submitWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void submitWrite(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, long arg2, long arg3, long arg4, io.netty.channel.ChannelPromise arg5);

    public void channelRegistered(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.setUserDefinedWritability, io.netty.channel.ChannelDuplexHandler.channelRegistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setUserDefinedWritability(io.netty.channel.ChannelHandlerContext arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.ChannelOutboundBuffer.setUserDefinedWritability
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.userDefinedWritabilityIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkWriteSuspend(io.netty.channel.ChannelHandlerContext arg0, long arg1, long arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.setUserDefinedWritability
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteSize, io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void releaseWriteSuspended(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.setUserDefinedWritability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.traffic.TrafficCounter trafficCounter() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.trafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 50
        // Строковые константы: "TrafficShaping with Write Limi...", " Read Limit: ", " CheckInterval: " и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.writeLimit, io.netty.handler.traffic.AbstractTrafficShapingHandler.readLimit, io.netty.handler.traffic.AbstractTrafficShapingHandler.checkInterval, io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteDelay, io.netty.handler.traffic.AbstractTrafficShapingHandler.maxWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long calculateSize(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Числовые константы: -1
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufHolder.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
