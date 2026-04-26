package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsResolveContext$AuthoritativeNameServerList.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DnsResolveContext$AuthoritativeNameServerList {

    // ========== ПОЛЯ ==========
    private final java.lang.String questionName;
    private io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer head;
    private int count;

    // ========== МЕТОДЫ ==========

    DnsResolveContext$AuthoritativeNameServerList(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.US, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList.questionName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add(io.netty.handler.codec.dns.DnsRecord arg0) {
        // Байткод инструкций: 137
        // Вызовы методов: io.netty.handler.codec.dns.DnsRecord.type, java.lang.String.length, io.netty.handler.codec.dns.DnsRecord.name, java.lang.String.toLowerCase, java.lang.String.charAt и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.NS, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList.questionName, java.util.Locale.US, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList.head, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.dots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer remove(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList.head, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.removed, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.nsName, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServerList.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
