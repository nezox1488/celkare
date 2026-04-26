package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/UniSequentialDnsServerAddressStreamProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class UniSequentialDnsServerAddressStreamProvider implements io.netty.resolver.dns.DnsServerAddressStreamProvider {

    // ========== ПОЛЯ ==========
    private final io.netty.resolver.dns.DnsServerAddresses addresses;

    // ========== МЕТОДЫ ==========

    UniSequentialDnsServerAddressStreamProvider(io.netty.resolver.dns.DnsServerAddresses arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "addresses"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.UniSequentialDnsServerAddressStreamProvider.addresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.resolver.dns.DnsServerAddressStream nameServerAddressStream(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.stream
        // Доступ к полям: io.netty.resolver.dns.UniSequentialDnsServerAddressStreamProvider.addresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
