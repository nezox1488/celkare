package io.netty.handler.timeout;

// Декомпилировано с демаппингом из: io/netty/handler/timeout/IdleStateHandler$AbstractIdleTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class IdleStateHandler$AbstractIdleTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.ChannelHandlerContext ctx;

    // ========== МЕТОДЫ ==========

    IdleStateHandler$AbstractIdleTask(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler$AbstractIdleTask.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isOpen, io.netty.handler.timeout.IdleStateHandler$AbstractIdleTask.run
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler$AbstractIdleTask.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void run(io.netty.channel.ChannelHandlerContext arg0);

}
