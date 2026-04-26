package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/EventLoop.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface EventLoop implements io.netty.util.concurrent.OrderedEventExecutor, io.netty.channel.EventLoopGroup {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.EventLoopGroup parent();

}
