package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/RecvByteBufAllocator$Handle.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface RecvByteBufAllocator$Handle {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.buffer.ByteBuf allocate(io.netty.buffer.ByteBufAllocator arg0);

    public abstract int guess();

    public abstract void reset(io.netty.channel.ChannelConfig arg0);

    public abstract void incMessagesRead(int arg0);

    public abstract void lastBytesRead(int arg0);

    public abstract int lastBytesRead();

    public abstract void attemptedBytesRead(int arg0);

    public abstract int attemptedBytesRead();

    public abstract boolean continueReading();

    public abstract void readComplete();

}
