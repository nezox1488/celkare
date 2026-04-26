package io.netty.handler.traffic;

// Декомпилировано с демаппингом из: io/netty/handler/traffic/GlobalChannelTrafficCounter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class GlobalChannelTrafficCounter extends io.netty.handler.traffic.TrafficCounter {

    // ========== МЕТОДЫ ==========

    public GlobalChannelTrafficCounter(io.netty.handler.traffic.GlobalChannelTrafficShapingHandler arg0, java.util.concurrent.ScheduledExecutorService arg1, java.lang.String arg2, long arg3) {
        // Байткод инструкций: 15
        // Строковые константы: "Executor must not be null"
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.<init>, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void start() {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.handler.traffic.GlobalChannelTrafficCounter.milliSecondFromNano, java.util.concurrent.atomic.AtomicLong.set, java.util.concurrent.atomic.AtomicLong.get, io.netty.handler.traffic.GlobalChannelTrafficCounter$MixedTrafficMonitoringTask.<init>, java.util.concurrent.ScheduledExecutorService.schedule
        // Доступ к полям: io.netty.handler.traffic.GlobalChannelTrafficCounter.monitorActive, io.netty.handler.traffic.GlobalChannelTrafficCounter.lastTime, io.netty.handler.traffic.GlobalChannelTrafficCounter.checkInterval, io.netty.handler.traffic.GlobalChannelTrafficCounter.trafficShapingHandler, io.netty.handler.traffic.GlobalChannelTrafficCounter.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void stop() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.traffic.GlobalChannelTrafficCounter.milliSecondFromNano, io.netty.handler.traffic.GlobalChannelTrafficCounter.resetAccounting, io.netty.handler.traffic.AbstractTrafficShapingHandler.doAccounting, java.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: io.netty.handler.traffic.GlobalChannelTrafficCounter.monitorActive, io.netty.handler.traffic.GlobalChannelTrafficCounter.trafficShapingHandler, io.netty.handler.traffic.GlobalChannelTrafficCounter.scheduledFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetCumulativeTime() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.traffic.TrafficCounter.resetCumulativeTime
        // Доступ к полям: io.netty.handler.traffic.GlobalChannelTrafficCounter.trafficShapingHandler, io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$PerChannel.channelTrafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
