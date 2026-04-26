package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/AddressResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface AddressResolver implements java.io.Closeable {

    // ========== МЕТОДЫ ==========

    public abstract boolean isSupported(java.net.SocketAddress arg0);

    public abstract boolean isResolved(java.net.SocketAddress arg0);

    public abstract io.netty.util.concurrent.Future resolve(java.net.SocketAddress arg0);

    public abstract io.netty.util.concurrent.Future resolve(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1);

    public abstract io.netty.util.concurrent.Future resolveAll(java.net.SocketAddress arg0);

    public abstract io.netty.util.concurrent.Future resolveAll(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1);

    public abstract void close();

}
