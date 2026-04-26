package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/HostsFileEntriesResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HostsFileEntriesResolver {

    // ========== ПОЛЯ ==========
    public static final io.netty.resolver.HostsFileEntriesResolver DEFAULT;

    // ========== МЕТОДЫ ==========

    public abstract java.net.InetAddress address(java.lang.String arg0, io.netty.resolver.ResolvedAddressTypes arg1);

}
