package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsAddressResolverGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DnsAddressResolverGroup extends io.netty.resolver.AddressResolverGroup {

    // ========== ПОЛЯ ==========
    private final io.netty.resolver.dns.DnsNameResolverBuilder dnsResolverBuilder;
    private final java.util.concurrent.ConcurrentMap resolvesInProgress;
    private final java.util.concurrent.ConcurrentMap resolveAllsInProgress;

    // ========== МЕТОДЫ ==========

    public DnsAddressResolverGroup(io.netty.resolver.dns.DnsNameResolverBuilder arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.resolver.AddressResolverGroup.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, io.netty.resolver.dns.DnsNameResolverBuilder.copy
        // Доступ к полям: io.netty.resolver.dns.DnsAddressResolverGroup.resolvesInProgress, io.netty.resolver.dns.DnsAddressResolverGroup.resolveAllsInProgress, io.netty.resolver.dns.DnsAddressResolverGroup.dnsResolverBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DnsAddressResolverGroup(java.lang.Class arg0, io.netty.resolver.dns.DnsServerAddressStreamProvider arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolverBuilder.<init>, io.netty.resolver.dns.DnsAddressResolverGroup.<init>, io.netty.resolver.dns.DnsNameResolverBuilder.channelType, io.netty.resolver.dns.DnsNameResolverBuilder.nameServerProvider
        // Доступ к полям: io.netty.resolver.dns.DnsAddressResolverGroup.dnsResolverBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DnsAddressResolverGroup(io.netty.channel.ChannelFactory arg0, io.netty.resolver.dns.DnsServerAddressStreamProvider arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolverBuilder.<init>, io.netty.resolver.dns.DnsAddressResolverGroup.<init>, io.netty.resolver.dns.DnsNameResolverBuilder.channelFactory, io.netty.resolver.dns.DnsNameResolverBuilder.nameServerProvider
        // Доступ к полям: io.netty.resolver.dns.DnsAddressResolverGroup.dnsResolverBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.resolver.AddressResolver newResolver(io.netty.util.concurrent.EventExecutor arg0) throws java.lang.Exception {
        // Байткод инструкций: 33
        // Строковые константы: "unsupported executor type: ", " (expected: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.resolver.dns.DnsAddressResolverGroup.dnsResolverBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.resolver.AddressResolver newResolver(io.netty.channel.EventLoop arg0, io.netty.channel.ChannelFactory arg1, io.netty.resolver.dns.DnsServerAddressStreamProvider arg2) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.resolver.dns.DnsAddressResolverGroup.newNameResolver, io.netty.resolver.dns.InflightNameResolver.<init>, io.netty.resolver.dns.DnsAddressResolverGroup.newAddressResolver
        // Доступ к полям: io.netty.resolver.dns.DnsAddressResolverGroup.resolvesInProgress, io.netty.resolver.dns.DnsAddressResolverGroup.resolveAllsInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.resolver.NameResolver newNameResolver(io.netty.channel.EventLoop arg0, io.netty.channel.ChannelFactory arg1, io.netty.resolver.dns.DnsServerAddressStreamProvider arg2) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolverBuilder.eventLoop, io.netty.resolver.dns.DnsNameResolverBuilder.channelFactory, io.netty.resolver.dns.DnsNameResolverBuilder.nameServerProvider, io.netty.resolver.dns.DnsNameResolverBuilder.build
        // Доступ к полям: io.netty.resolver.dns.DnsAddressResolverGroup.dnsResolverBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.resolver.AddressResolver newAddressResolver(io.netty.channel.EventLoop arg0, io.netty.resolver.NameResolver arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.resolver.InetSocketAddressResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
