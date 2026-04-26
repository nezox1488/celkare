package io.netty.channel.rxtx;

// Декомпилировано с демаппингом из: io/netty/channel/rxtx/RxtxChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface RxtxChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setBaudrate(int arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setStopbits(io.netty.channel.rxtx.RxtxChannelConfig$Stopbits arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setDatabits(io.netty.channel.rxtx.RxtxChannelConfig$Databits arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setParitybit(io.netty.channel.rxtx.RxtxChannelConfig$Paritybit arg0);

    public abstract int getBaudrate();

    public abstract io.netty.channel.rxtx.RxtxChannelConfig$Stopbits getStopbits();

    public abstract io.netty.channel.rxtx.RxtxChannelConfig$Databits getDatabits();

    public abstract io.netty.channel.rxtx.RxtxChannelConfig$Paritybit getParitybit();

    public abstract boolean isDtr();

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setDtr(boolean arg0);

    public abstract boolean isRts();

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setRts(boolean arg0);

    public abstract int getWaitTimeMillis();

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setWaitTimeMillis(int arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setReadTimeout(int arg0);

    public abstract int getReadTimeout();

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setConnectTimeoutMillis(int arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setMaxMessagesPerRead(int arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setWriteSpinCount(int arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setAutoRead(boolean arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setAutoClose(boolean arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setWriteBufferHighWaterMark(int arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setWriteBufferLowWaterMark(int arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0);

    public abstract io.netty.channel.rxtx.RxtxChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0);

}
