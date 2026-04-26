package io.netty.handler.traffic;

// Декомпилировано с демаппингом из: io/netty/handler/traffic/GlobalChannelTrafficCounter$MixedTrafficMonitoringTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class GlobalChannelTrafficCounter$MixedTrafficMonitoringTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.traffic.GlobalChannelTrafficShapingHandler trafficShapingHandler1;
    private final io.netty.handler.traffic.TrafficCounter counter;

    // ========== МЕТОДЫ ==========

    GlobalChannelTrafficCounter$MixedTrafficMonitoringTask(io.netty.handler.traffic.GlobalChannelTrafficShapingHandler arg0, io.netty.handler.traffic.TrafficCounter arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.traffic.GlobalChannelTrafficCounter$MixedTrafficMonitoringTask.trafficShapingHandler1, io.netty.handler.traffic.GlobalChannelTrafficCounter$MixedTrafficMonitoringTask.counter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.milliSecondFromNano, io.netty.handler.traffic.TrafficCounter.resetAccounting, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.handler.traffic.GlobalChannelTrafficCounter$MixedTrafficMonitoringTask.counter, io.netty.handler.traffic.TrafficCounter.monitorActive, io.netty.handler.traffic.GlobalChannelTrafficCounter$MixedTrafficMonitoringTask.trafficShapingHandler1, io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.channelQueues, io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$PerChannel.channelTrafficCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
