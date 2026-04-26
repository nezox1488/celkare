package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DefaultDnsCache$DefaultDnsCacheEntry.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultDnsCache$DefaultDnsCacheEntry implements io.netty.resolver.dns.DnsCacheEntry {

    // ========== ПОЛЯ ==========
    private final java.lang.String hostname;
    private final java.net.InetAddress address;
    private final java.lang.Throwable cause;
    private volatile io.netty.util.concurrent.ScheduledFuture expirationFuture;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    DefaultDnsCache$DefaultDnsCacheEntry(java.lang.String arg0, java.net.InetAddress arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "hostname", "address"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.hostname, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.address, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultDnsCache$DefaultDnsCacheEntry(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "hostname", "cause"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.hostname, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.cause, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetAddress address() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable cause() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String hostname() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.hostname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void scheduleExpiration(io.netty.channel.EventLoop arg0, java.lang.Runnable arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 19
        // Строковые константы: "expiration task scheduled alre..."
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.EventLoop.schedule
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.$assertionsDisabled, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.expirationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void cancelExpiration() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.expirationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.net.InetAddress.toString
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.cause, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.hostname, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.hostname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
