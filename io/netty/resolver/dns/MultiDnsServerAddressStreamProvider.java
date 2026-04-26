package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/MultiDnsServerAddressStreamProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MultiDnsServerAddressStreamProvider implements io.netty.resolver.dns.DnsServerAddressStreamProvider {

    // ========== ПОЛЯ ==========
    private final io.netty.resolver.dns.DnsServerAddressStreamProvider[] providers;

    // ========== МЕТОДЫ ==========

    public MultiDnsServerAddressStreamProvider(java.util.List arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.util.List.toArray
        // Доступ к полям: io.netty.resolver.dns.MultiDnsServerAddressStreamProvider.providers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MultiDnsServerAddressStreamProvider(io.netty.resolver.dns.DnsServerAddressStreamProvider[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, [Lio.netty.resolver.dns.DnsServerAddressStreamProvider;.clone
        // Доступ к полям: io.netty.resolver.dns.MultiDnsServerAddressStreamProvider.providers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.dns.DnsServerAddressStream nameServerAddressStream(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddressStreamProvider.nameServerAddressStream
        // Доступ к полям: io.netty.resolver.dns.MultiDnsServerAddressStreamProvider.providers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
