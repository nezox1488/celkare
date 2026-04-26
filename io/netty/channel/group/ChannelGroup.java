package io.netty.channel.group;

// Декомпилировано с демаппингом из: io/netty/channel/group/ChannelGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ChannelGroup implements java.util.Set, java.lang.Comparable {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String name();

    public abstract io.netty.channel.Channel find(io.netty.channel.ChannelId arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture write(java.lang.Object arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture write(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1);

    public abstract io.netty.channel.group.ChannelGroupFuture write(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1, boolean arg2);

    public abstract io.netty.channel.group.ChannelGroup flush();

    public abstract io.netty.channel.group.ChannelGroup flush(io.netty.channel.group.ChannelMatcher arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture writeAndFlush(java.lang.Object arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture flushAndWrite(java.lang.Object arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture writeAndFlush(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1);

    public abstract io.netty.channel.group.ChannelGroupFuture writeAndFlush(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1, boolean arg2);

    public abstract io.netty.channel.group.ChannelGroupFuture flushAndWrite(java.lang.Object arg0, io.netty.channel.group.ChannelMatcher arg1);

    public abstract io.netty.channel.group.ChannelGroupFuture disconnect();

    public abstract io.netty.channel.group.ChannelGroupFuture disconnect(io.netty.channel.group.ChannelMatcher arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture close();

    public abstract io.netty.channel.group.ChannelGroupFuture close(io.netty.channel.group.ChannelMatcher arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture deregister();

    public abstract io.netty.channel.group.ChannelGroupFuture deregister(io.netty.channel.group.ChannelMatcher arg0);

    public abstract io.netty.channel.group.ChannelGroupFuture newCloseFuture();

    public abstract io.netty.channel.group.ChannelGroupFuture newCloseFuture(io.netty.channel.group.ChannelMatcher arg0);

}
