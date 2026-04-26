package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/NioTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface NioTask {

    // ========== МЕТОДЫ ==========

    public abstract void channelReady(java.nio.channels.SelectableChannel arg0, java.nio.channels.SelectionKey arg1) throws java.lang.Exception;

    public abstract void channelUnregistered(java.nio.channels.SelectableChannel arg0, java.lang.Throwable arg1) throws java.lang.Exception;

}
