package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsServerAddresses.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class DnsServerAddresses {

    // ========== МЕТОДЫ ==========

    public DnsServerAddresses() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List defaultAddressList() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.resolver.dns.DefaultDnsServerAddressStreamProvider.defaultAddressList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses defaultAddresses() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.resolver.dns.DefaultDnsServerAddressStreamProvider.defaultAddresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses sequential(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.sanitize, io.netty.resolver.dns.DnsServerAddresses.sequential0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses sequential(java.net.InetSocketAddress[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.sanitize, io.netty.resolver.dns.DnsServerAddresses.sequential0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.resolver.dns.DnsServerAddresses sequential0(java.net.InetSocketAddress[] arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "sequential"
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.singleton, io.netty.resolver.dns.DnsServerAddresses$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses shuffled(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.sanitize, io.netty.resolver.dns.DnsServerAddresses.shuffled0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses shuffled(java.net.InetSocketAddress[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.sanitize, io.netty.resolver.dns.DnsServerAddresses.shuffled0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.resolver.dns.DnsServerAddresses shuffled0(java.net.InetSocketAddress[] arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "shuffled"
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.singleton, io.netty.resolver.dns.DnsServerAddresses$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses rotational(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.sanitize, io.netty.resolver.dns.DnsServerAddresses.rotational0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses rotational(java.net.InetSocketAddress[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.sanitize, io.netty.resolver.dns.DnsServerAddresses.rotational0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.resolver.dns.DnsServerAddresses rotational0(java.net.InetSocketAddress[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.resolver.dns.DnsServerAddresses.singleton, io.netty.resolver.dns.RotationalDnsServerAddresses.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.resolver.dns.DnsServerAddresses singleton(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "address", "cannot use an unresolved DNS s..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.net.InetSocketAddress.isUnresolved, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.InetSocketAddress[] sanitize(java.lang.Iterable arg0) {
        // Байткод инструкций: 79
        // Строковые константы: "addresses", "cannot use an unresolved DNS s...", "empty addresses"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Collection.size, java.util.ArrayList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.InetSocketAddress[] sanitize(java.net.InetSocketAddress[] arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "addresses", "cannot use an unresolved DNS s..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.ArrayList.<init>, java.net.InetSocketAddress.isUnresolved, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.resolver.dns.DnsServerAddressStream stream();

}
