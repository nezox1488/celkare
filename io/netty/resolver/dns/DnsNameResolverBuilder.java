package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsNameResolverBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DnsNameResolverBuilder {

    // ========== ПОЛЯ ==========
    private io.netty.channel.EventLoop eventLoop;
    private io.netty.channel.ChannelFactory channelFactory;
    private io.netty.resolver.dns.DnsCache resolveCache;
    private io.netty.resolver.dns.DnsCache authoritativeDnsServerCache;
    private java.lang.Integer minTtl;
    private java.lang.Integer maxTtl;
    private java.lang.Integer negativeTtl;
    private long queryTimeoutMillis;
    private io.netty.resolver.ResolvedAddressTypes resolvedAddressTypes;
    private boolean recursionDesired;
    private int maxQueriesPerResolve;
    private boolean traceEnabled;
    private int maxPayloadSize;
    private boolean optResourceEnabled;
    private io.netty.resolver.HostsFileEntriesResolver hostsFileEntriesResolver;
    private io.netty.resolver.dns.DnsServerAddressStreamProvider dnsServerAddressStreamProvider;
    private io.netty.resolver.dns.DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory;
    private java.lang.String[] searchDomains;
    private int ndots;
    private boolean decodeIdn;

    // ========== МЕТОДЫ ==========

    public DnsNameResolverBuilder() {
        // Байткод инструкций: 36
        // Числовые константы: 5000
        // Вызовы методов: java.lang.Object.<init>, io.netty.resolver.dns.DnsServerAddressStreamProviders.platformDefault
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.queryTimeoutMillis, io.netty.resolver.dns.DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES, io.netty.resolver.dns.DnsNameResolverBuilder.resolvedAddressTypes, io.netty.resolver.dns.DnsNameResolverBuilder.recursionDesired, io.netty.resolver.dns.DnsNameResolverBuilder.maxQueriesPerResolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DnsNameResolverBuilder(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 40
        // Числовые константы: 5000
        // Вызовы методов: java.lang.Object.<init>, io.netty.resolver.dns.DnsServerAddressStreamProviders.platformDefault, io.netty.resolver.dns.DnsNameResolverBuilder.eventLoop
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.queryTimeoutMillis, io.netty.resolver.dns.DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES, io.netty.resolver.dns.DnsNameResolverBuilder.resolvedAddressTypes, io.netty.resolver.dns.DnsNameResolverBuilder.recursionDesired, io.netty.resolver.dns.DnsNameResolverBuilder.maxQueriesPerResolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder eventLoop(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.ChannelFactory channelFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.channelFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder channelFactory(io.netty.channel.ChannelFactory arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.channelFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder channelType(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ReflectiveChannelFactory.<init>, io.netty.resolver.dns.DnsNameResolverBuilder.channelFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder resolveCache(io.netty.resolver.dns.DnsCache arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.resolveCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder dnsQueryLifecycleObserverFactory(io.netty.resolver.dns.DnsQueryLifecycleObserverFactory arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "lifecycleObserverFactory"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.dnsQueryLifecycleObserverFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder authoritativeDnsServerCache(io.netty.resolver.dns.DnsCache arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.authoritativeDnsServerCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder ttl(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.valueOf
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.maxTtl, io.netty.resolver.dns.DnsNameResolverBuilder.minTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder negativeTtl(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.valueOf
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.negativeTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder queryTimeoutMillis(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.queryTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.ResolvedAddressTypes computeResolvedAddressTypes(io.netty.channel.socket.InternetProtocolFamily[] arg0) {
        // Байткод инструкций: 64
        // Строковые константы: "No more than 2 InternetProtoco...", "Couldn't resolve ResolvedAddre..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.channel.socket.InternetProtocolFamily.ordinal и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES, io.netty.resolver.dns.DnsNameResolverBuilder$1.$SwitchMap$io$netty$channel$socket$InternetProtocolFamily, io.netty.channel.socket.InternetProtocolFamily.IPv6, io.netty.resolver.ResolvedAddressTypes.IPV4_PREFERRED, io.netty.resolver.ResolvedAddressTypes.IPV4_ONLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder resolvedAddressTypes(io.netty.resolver.ResolvedAddressTypes arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.resolvedAddressTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder recursionDesired(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.recursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder maxQueriesPerResolve(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.maxQueriesPerResolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder traceEnabled(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.traceEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder maxPayloadSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.maxPayloadSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder optResourceEnabled(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.optResourceEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder hostsFileEntriesResolver(io.netty.resolver.HostsFileEntriesResolver arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.hostsFileEntriesResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.resolver.dns.DnsServerAddressStreamProvider nameServerProvider() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.dnsServerAddressStreamProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder nameServerProvider(io.netty.resolver.dns.DnsServerAddressStreamProvider arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "dnsServerAddressStreamProvider"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.dnsServerAddressStreamProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder searchDomains(java.lang.Iterable arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "searchDomains"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.ArrayList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.searchDomains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder ndots(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.ndots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.resolver.dns.DnsCache newCache() {
        // Байткод инструкций: 16
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.util.internal.ObjectUtil.intValue, io.netty.resolver.dns.DefaultDnsCache.<init>
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.minTtl, io.netty.resolver.dns.DnsNameResolverBuilder.maxTtl, io.netty.resolver.dns.DnsNameResolverBuilder.negativeTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder decodeIdn(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.decodeIdn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolver build() {
        // Байткод инструкций: 105
        // Строковые константы: "eventLoop should be specified ...", "resolveCache and TTLs are mutu...", "authoritativeDnsServerCache an..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.resolver.dns.DnsNameResolverBuilder.newCache, io.netty.resolver.dns.DnsNameResolver.<init> и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.eventLoop, io.netty.resolver.dns.DnsNameResolverBuilder.resolveCache, io.netty.resolver.dns.DnsNameResolverBuilder.minTtl, io.netty.resolver.dns.DnsNameResolverBuilder.maxTtl, io.netty.resolver.dns.DnsNameResolverBuilder.negativeTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsNameResolverBuilder copy() {
        // Байткод инструкций: 146
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolverBuilder.<init>, io.netty.resolver.dns.DnsNameResolverBuilder.eventLoop, io.netty.resolver.dns.DnsNameResolverBuilder.channelFactory, io.netty.resolver.dns.DnsNameResolverBuilder.resolveCache, java.lang.Integer.intValue и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverBuilder.eventLoop, io.netty.resolver.dns.DnsNameResolverBuilder.channelFactory, io.netty.resolver.dns.DnsNameResolverBuilder.resolveCache, io.netty.resolver.dns.DnsNameResolverBuilder.maxTtl, io.netty.resolver.dns.DnsNameResolverBuilder.minTtl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
