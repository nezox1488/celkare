package io.netty.handler.traffic;

// Декомпилировано с демаппингом из: io/netty/handler/traffic/ChannelTrafficShapingHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChannelTrafficShapingHandler extends io.netty.handler.traffic.AbstractTrafficShapingHandler {

    // ========== ПОЛЯ ==========
    private final java.util.ArrayDeque messagesQueue;
    private long queueSize;

    // ========== МЕТОДЫ ==========

    public ChannelTrafficShapingHandler(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.messagesQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChannelTrafficShapingHandler(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.messagesQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChannelTrafficShapingHandler(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.messagesQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChannelTrafficShapingHandler(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.traffic.AbstractTrafficShapingHandler.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.messagesQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Строковые константы: "ChannelTC"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.channel.ChannelHandlerContext.channel, java.lang.Object.hashCode
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.checkInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 99
        // Вызовы методов: io.netty.handler.traffic.TrafficCounter.stop, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, java.util.ArrayDeque.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.trafficCounter, io.netty.handler.traffic.ChannelTrafficShapingHandler.messagesQueue, io.netty.handler.traffic.ChannelTrafficShapingHandler$ToSend.toSend, io.netty.handler.traffic.ChannelTrafficShapingHandler.queueSize, io.netty.handler.traffic.ChannelTrafficShapingHandler$ToSend.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void submitWrite(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, long arg2, long arg3, long arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 81
        // Вызовы методов: java.util.ArrayDeque.isEmpty, io.netty.handler.traffic.TrafficCounter.bytesRealWriteFlowControl, io.netty.channel.ChannelHandlerContext.write, io.netty.handler.traffic.ChannelTrafficShapingHandler$ToSend.<init>, java.util.ArrayDeque.addLast и другие...
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.messagesQueue, io.netty.handler.traffic.ChannelTrafficShapingHandler.trafficCounter, io.netty.handler.traffic.ChannelTrafficShapingHandler.queueSize, io.netty.handler.traffic.ChannelTrafficShapingHandler$ToSend.relativeTimeAction, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendAllValid(io.netty.channel.ChannelHandlerContext arg0, long arg1) {
        // Байткод инструкций: 79
        // Вызовы методов: java.util.ArrayDeque.pollFirst, io.netty.handler.traffic.ChannelTrafficShapingHandler.calculateSize, io.netty.handler.traffic.TrafficCounter.bytesRealWriteFlowControl, io.netty.channel.ChannelHandlerContext.write, java.util.ArrayDeque.addFirst и другие...
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.messagesQueue, io.netty.handler.traffic.ChannelTrafficShapingHandler$ToSend.relativeTimeAction, io.netty.handler.traffic.ChannelTrafficShapingHandler$ToSend.toSend, io.netty.handler.traffic.ChannelTrafficShapingHandler.trafficCounter, io.netty.handler.traffic.ChannelTrafficShapingHandler.queueSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long queueSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.traffic.ChannelTrafficShapingHandler.queueSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void access$100(io.netty.handler.traffic.ChannelTrafficShapingHandler arg0, io.netty.channel.ChannelHandlerContext arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.traffic.ChannelTrafficShapingHandler.sendAllValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
