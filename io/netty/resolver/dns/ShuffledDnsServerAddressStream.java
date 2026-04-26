package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/ShuffledDnsServerAddressStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ShuffledDnsServerAddressStream implements io.netty.resolver.dns.DnsServerAddressStream {

    // ========== ПОЛЯ ==========
    private final java.net.InetSocketAddress[] addresses;
    private int i;

    // ========== МЕТОДЫ ==========

    ShuffledDnsServerAddressStream(java.net.InetSocketAddress[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, io.netty.resolver.dns.ShuffledDnsServerAddressStream.shuffle
        // Доступ к полям: io.netty.resolver.dns.ShuffledDnsServerAddressStream.addresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ShuffledDnsServerAddressStream(java.net.InetSocketAddress[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.resolver.dns.ShuffledDnsServerAddressStream.addresses, io.netty.resolver.dns.ShuffledDnsServerAddressStream.i
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shuffle() {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.util.internal.PlatformDependent.threadLocalRandom, java.util.Random.nextInt
        // Доступ к полям: io.netty.resolver.dns.ShuffledDnsServerAddressStream.addresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress next() {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.resolver.dns.ShuffledDnsServerAddressStream.shuffle
        // Доступ к полям: io.netty.resolver.dns.ShuffledDnsServerAddressStream.i, io.netty.resolver.dns.ShuffledDnsServerAddressStream.addresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.resolver.dns.ShuffledDnsServerAddressStream.addresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.resolver.dns.ShuffledDnsServerAddressStream duplicate() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.ShuffledDnsServerAddressStream.<init>
        // Доступ к полям: io.netty.resolver.dns.ShuffledDnsServerAddressStream.addresses, io.netty.resolver.dns.ShuffledDnsServerAddressStream.i
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 7
        // Строковые константы: "shuffled"
        // Вызовы методов: io.netty.resolver.dns.SequentialDnsServerAddressStream.toString
        // Доступ к полям: io.netty.resolver.dns.ShuffledDnsServerAddressStream.i, io.netty.resolver.dns.ShuffledDnsServerAddressStream.addresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsServerAddressStream duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.resolver.dns.ShuffledDnsServerAddressStream.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
