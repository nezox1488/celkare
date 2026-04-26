package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DefaultDnsCache.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultDnsCache implements io.netty.resolver.dns.DnsCache {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentMap resolveCache;
    private static final int MAX_SUPPORTED_TTL_SECS;
    private final int minTtl;
    private final int maxTtl;
    private final int negativeTtl;

    // ========== МЕТОДЫ ==========

    public DefaultDnsCache() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.resolver.dns.DefaultDnsCache.<init>
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.MAX_SUPPORTED_TTL_SECS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultDnsCache(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "minTtl", "maxTtl", "minTtl: " и еще 3
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, io.netty.util.internal.ObjectUtil.checkPositiveOrZero, java.lang.Math.min, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.resolveCache, io.netty.resolver.dns.DefaultDnsCache.MAX_SUPPORTED_TTL_SECS, io.netty.resolver.dns.DefaultDnsCache.minTtl, io.netty.resolver.dns.DefaultDnsCache.maxTtl, io.netty.resolver.dns.DefaultDnsCache.negativeTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int minTtl() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.minTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxTtl() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.maxTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int negativeTtl() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.negativeTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.concurrent.ConcurrentMap.isEmpty, java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean clear(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "hostname"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.concurrent.ConcurrentMap.remove, io.netty.resolver.dns.DefaultDnsCache$Entries.clearAndCancel
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean emptyAdditionals(io.netty.handler.codec.dns.DnsRecord[] arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List get(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "hostname"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.dns.DefaultDnsCache.emptyAdditionals, java.util.Collections.emptyList, java.util.concurrent.ConcurrentMap.get, io.netty.resolver.dns.DefaultDnsCache$Entries.get
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsCacheEntry cache(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, java.net.InetAddress arg2, long arg3, io.netty.channel.EventLoop arg4) {
        // Байткод инструкций: 45
        // Строковые константы: "hostname", "address", "loop"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.<init>, io.netty.resolver.dns.DefaultDnsCache.emptyAdditionals, java.lang.Math.min, java.lang.Math.max
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.maxTtl, io.netty.resolver.dns.DefaultDnsCache.minTtl, io.netty.resolver.dns.DefaultDnsCache.MAX_SUPPORTED_TTL_SECS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsCacheEntry cache(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecord[] arg1, java.lang.Throwable arg2, io.netty.channel.EventLoop arg3) {
        // Байткод инструкций: 38
        // Строковые константы: "hostname", "cause", "loop"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.<init>, io.netty.resolver.dns.DefaultDnsCache.emptyAdditionals, java.lang.Math.min, io.netty.resolver.dns.DefaultDnsCache.cache0
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.negativeTtl, io.netty.resolver.dns.DefaultDnsCache.MAX_SUPPORTED_TTL_SECS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void cache0(io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry arg0, int arg1, io.netty.channel.EventLoop arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.hostname, java.util.concurrent.ConcurrentMap.get, io.netty.resolver.dns.DefaultDnsCache$Entries.<init>, java.util.concurrent.ConcurrentMap.putIfAbsent, io.netty.resolver.dns.DefaultDnsCache$Entries.add
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scheduleCacheExpiration(io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry arg0, int arg1, io.netty.channel.EventLoop arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.resolver.dns.DefaultDnsCache$1.<init>, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.scheduleExpiration
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Строковые константы: "DefaultDnsCache(minTtl=", ", maxTtl=", ", negativeTtl=" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.concurrent.ConcurrentMap.size, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.minTtl, io.netty.resolver.dns.DefaultDnsCache.maxTtl, io.netty.resolver.dns.DefaultDnsCache.negativeTtl, io.netty.resolver.dns.DefaultDnsCache.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ConcurrentMap access$100(io.netty.resolver.dns.DefaultDnsCache arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
