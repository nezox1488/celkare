package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/FileRegion.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FileRegion implements io.netty.util.ReferenceCounted {

    // ========== МЕТОДЫ ==========

    public abstract long position();

    public abstract long transfered();

    public abstract long transferred();

    public abstract long count();

    public abstract long transferTo(java.nio.channels.WritableByteChannel arg0, long arg1) throws java.io.IOException;

    public abstract io.netty.channel.FileRegion retain();

    public abstract io.netty.channel.FileRegion retain(int arg0);

    public abstract io.netty.channel.FileRegion touch();

    public abstract io.netty.channel.FileRegion touch(java.lang.Object arg0);

}
