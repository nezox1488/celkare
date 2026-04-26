package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class DefaultChannelPipeline$PendingHandlerCallback implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final io.netty.channel.AbstractChannelHandlerContext ctx;
    io.netty.channel.DefaultChannelPipeline$PendingHandlerCallback next;

    // ========== МЕТОДЫ ==========

    DefaultChannelPipeline$PendingHandlerCallback(io.netty.channel.AbstractChannelHandlerContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline$PendingHandlerCallback.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void execute();

}
