package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DefaultDnsServerAddressStreamProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultDnsServerAddressStreamProvider implements io.netty.resolver.dns.DnsServerAddressStreamProvider {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    public static final io.netty.resolver.dns.DefaultDnsServerAddressStreamProvider INSTANCE;
    private static final java.util.List DEFAULT_NAME_SERVER_LIST;
    private static final java.net.InetSocketAddress[] DEFAULT_NAME_SERVER_ARRAY;
    private static final io.netty.resolver.dns.DnsServerAddresses DEFAULT_NAME_SERVERS;
    static final int DNS_PORT = 53;

    // ========== МЕТОДЫ ==========

    private DefaultDnsServerAddressStreamProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.dns.DnsServerAddressStream nameServerAddressStream(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.stream
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsServerAddressStreamProvider.DEFAULT_NAME_SERVERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List defaultAddressList() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsServerAddressStreamProvider.DEFAULT_NAME_SERVER_LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses defaultAddresses() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsServerAddressStreamProvider.DEFAULT_NAME_SERVERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.net.InetSocketAddress[] defaultAddressArray() {
        // Байткод инструкций: 4
        // Вызовы методов: [Ljava.net.InetSocketAddress;.clone
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsServerAddressStreamProvider.DEFAULT_NAME_SERVER_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
