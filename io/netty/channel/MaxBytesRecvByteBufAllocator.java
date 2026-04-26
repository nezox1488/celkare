package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/MaxBytesRecvByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface MaxBytesRecvByteBufAllocator implements io.netty.channel.RecvByteBufAllocator {

    // ========== МЕТОДЫ ==========

    public abstract int maxBytesPerRead();

    public abstract io.netty.channel.MaxBytesRecvByteBufAllocator maxBytesPerRead(int arg0);

    public abstract int maxBytesPerIndividualRead();

    public abstract io.netty.channel.MaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int arg0);

    public abstract java.util.Map$Entry maxBytesPerReadPair();

    public abstract io.netty.channel.MaxBytesRecvByteBufAllocator maxBytesPerReadPair(int arg0, int arg1);

}
