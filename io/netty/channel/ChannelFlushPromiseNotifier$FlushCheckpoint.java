package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelFlushPromiseNotifier$FlushCheckpoint.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract interface ChannelFlushPromiseNotifier$FlushCheckpoint {

    // ========== МЕТОДЫ ==========

    public abstract long flushCheckpoint();

    public abstract void flushCheckpoint(long arg0);

    public abstract io.netty.channel.ChannelPromise promise();

}
