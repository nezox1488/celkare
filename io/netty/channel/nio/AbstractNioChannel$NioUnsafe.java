package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/AbstractNioChannel$NioUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface AbstractNioChannel$NioUnsafe implements io.netty.channel.Channel$Unsafe {

    // ========== МЕТОДЫ ==========

    public abstract java.nio.channels.SelectableChannel method26();

    public abstract void finishConnect();

    public abstract void read();

    public abstract void forceFlush();

}
