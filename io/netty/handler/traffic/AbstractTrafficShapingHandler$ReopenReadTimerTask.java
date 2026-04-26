package io.netty.handler.traffic;

// Декомпилировано с демаппингом из: io/netty/handler/traffic/AbstractTrafficShapingHandler$ReopenReadTimerTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AbstractTrafficShapingHandler$ReopenReadTimerTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final io.netty.channel.ChannelHandlerContext ctx;

    // ========== МЕТОДЫ ==========

    AbstractTrafficShapingHandler$ReopenReadTimerTask(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler$ReopenReadTimerTask.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 126
        // Строковые константы: "Not unsuspend: ", "Unsuspend: ", "Normal unsuspend: " и еще 1
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.isAutoRead, io.netty.handler.traffic.AbstractTrafficShapingHandler.isHandlerActive, io.netty.handler.traffic.AbstractTrafficShapingHandler.access$000 и другие...
        // Доступ к полям: io.netty.handler.traffic.AbstractTrafficShapingHandler$ReopenReadTimerTask.ctx, io.netty.handler.traffic.AbstractTrafficShapingHandler.READ_SUSPENDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
