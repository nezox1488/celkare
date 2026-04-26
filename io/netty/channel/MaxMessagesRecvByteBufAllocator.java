package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/MaxMessagesRecvByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface MaxMessagesRecvByteBufAllocator implements io.netty.channel.RecvByteBufAllocator {

    // ========== МЕТОДЫ ==========

    public abstract int maxMessagesPerRead();

    public abstract io.netty.channel.MaxMessagesRecvByteBufAllocator maxMessagesPerRead(int arg0);

}
