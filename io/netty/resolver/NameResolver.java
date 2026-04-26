package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/NameResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface NameResolver implements java.io.Closeable {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.concurrent.Future resolve(java.lang.String arg0);

    public abstract io.netty.util.concurrent.Future resolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1);

    public abstract io.netty.util.concurrent.Future resolveAll(java.lang.String arg0);

    public abstract io.netty.util.concurrent.Future resolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1);

    public abstract void close();

}
