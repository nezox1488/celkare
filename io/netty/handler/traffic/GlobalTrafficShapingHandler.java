package io.netty.handler.traffic;

// Декомпилировано с демаппингом из: io/netty/handler/traffic/GlobalTrafficShapingHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class GlobalTrafficShapingHandler extends io.netty.handler.traffic.AbstractTrafficShapingHandler {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentMap channelQueues;
    private final java.util.concurrent.atomic.AtomicLong queuesSize;
    long maxGlobalWriteSize;

    // ========== МЕТОДЫ ==========

    void createGlobalTrafficCounter(java.util.concurrent.ScheduledExecutorService arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "executor", "GlobalTC"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.traffic.TrafficCounter.<init>, io.netty.handler.traffic.GlobalTrafficShapingHandler.setTrafficCounter, io.netty.handler.traffic.TrafficCounter.start
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.checkInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int userDefinedWritabilityIndex() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public GlobalTrafficShapingHandler(java.util.concurrent.ScheduledExecutorService arg0, long arg1, long arg2, long arg3, long arg4) {
        // Байткод инструкций: 21
        // Числовые константы: 419430400
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, java.util.concurrent.atomic.AtomicLong.<init>, io.netty.handler.traffic.GlobalTrafficShapingHandler.createGlobalTrafficCounter
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler.queuesSize, io.netty.handler.traffic.GlobalTrafficShapingHandler.maxGlobalWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GlobalTrafficShapingHandler(java.util.concurrent.ScheduledExecutorService arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 20
        // Числовые константы: 419430400
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, java.util.concurrent.atomic.AtomicLong.<init>, io.netty.handler.traffic.GlobalTrafficShapingHandler.createGlobalTrafficCounter
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler.queuesSize, io.netty.handler.traffic.GlobalTrafficShapingHandler.maxGlobalWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GlobalTrafficShapingHandler(java.util.concurrent.ScheduledExecutorService arg0, long arg1, long arg2) {
        // Байткод инструкций: 19
        // Числовые константы: 419430400
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, java.util.concurrent.atomic.AtomicLong.<init>, io.netty.handler.traffic.GlobalTrafficShapingHandler.createGlobalTrafficCounter
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler.queuesSize, io.netty.handler.traffic.GlobalTrafficShapingHandler.maxGlobalWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GlobalTrafficShapingHandler(java.util.concurrent.ScheduledExecutorService arg0, long arg1) {
        // Байткод инструкций: 18
        // Числовые константы: 419430400
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, java.util.concurrent.atomic.AtomicLong.<init>, io.netty.handler.traffic.GlobalTrafficShapingHandler.createGlobalTrafficCounter
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler.queuesSize, io.netty.handler.traffic.GlobalTrafficShapingHandler.maxGlobalWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GlobalTrafficShapingHandler(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 419430400
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, java.util.concurrent.atomic.AtomicLong.<init>, io.netty.handler.traffic.GlobalTrafficShapingHandler.createGlobalTrafficCounter
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler.queuesSize, io.netty.handler.traffic.GlobalTrafficShapingHandler.maxGlobalWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxGlobalWriteSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.maxGlobalWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setMaxGlobalWriteSize(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.maxGlobalWriteSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long queuesSize() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.queuesSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final void release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.stop
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.trafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel getOrSetPerChannel(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, java.lang.Object.hashCode, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentMap.get, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.<init>
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.messagesQueue, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.queueSize, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.lastReadTimestamp, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.lastWriteTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.traffic.GlobalTrafficShapingHandler.getOrSetPerChannel, io.netty.handler.traffic.AbstractTrafficShapingHandler.handlerAdded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 123
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, java.lang.Object.hashCode, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentMap.remove, io.netty.channel.Channel.isActive и другие...
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.messagesQueue, io.netty.handler.traffic.GlobalTrafficShapingHandler$ToSend.toSend, io.netty.handler.traffic.GlobalTrafficShapingHandler.trafficCounter, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.queueSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long checkWaitReadTime(io.netty.channel.ChannelHandlerContext arg0, long arg1, long arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, java.lang.Object.hashCode, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler.maxTime, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.lastReadTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void informReadOperation(io.netty.channel.ChannelHandlerContext arg0, long arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, java.lang.Object.hashCode, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.lastReadTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void submitWrite(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, long arg2, long arg3, long arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 153
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, java.lang.Object.hashCode, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentMap.get, io.netty.handler.traffic.GlobalTrafficShapingHandler.getOrSetPerChannel и другие...
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.messagesQueue, io.netty.handler.traffic.GlobalTrafficShapingHandler.trafficCounter, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.lastWriteTimestamp, io.netty.handler.traffic.GlobalTrafficShapingHandler.maxTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendAllValid(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel arg1, long arg2) {
        // Байткод инструкций: 86
        // Вызовы методов: java.util.ArrayDeque.pollFirst, io.netty.handler.traffic.TrafficCounter.bytesRealWriteFlowControl, java.util.concurrent.atomic.AtomicLong.addAndGet, io.netty.channel.ChannelHandlerContext.write, java.util.ArrayDeque.addFirst и другие...
        // Доступ к полям: io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.messagesQueue, io.netty.handler.traffic.GlobalTrafficShapingHandler$ToSend.relativeTimeAction, io.netty.handler.traffic.GlobalTrafficShapingHandler$ToSend.size, io.netty.handler.traffic.GlobalTrafficShapingHandler.trafficCounter, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel.queueSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.handler.traffic.GlobalTrafficShapingHandler arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.handler.traffic.GlobalTrafficShapingHandler$PerChannel arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.traffic.GlobalTrafficShapingHandler.sendAllValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
