package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/NoopDnsCache.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class NoopDnsCache implements io.netty.resolver.dns.DnsCache {

    // ========== ПОЛЯ ==========
    public static final io.netty.resolver.dns.NoopDnsCache INSTANCE;

    // ========== МЕТОДЫ ==========

    private NoopDnsCache() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean clear(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List get(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsCacheEntry cache(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, java.net.InetAddress arg2, long arg3, io.netty.channel.EventLoop arg4) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.dns.NoopDnsCache$NoopDnsCacheEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsCacheEntry cache(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, java.lang.Throwable arg2, io.netty.channel.EventLoop arg3) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
