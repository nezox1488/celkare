package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsResolveContext$AuthoritativeNameServer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DnsResolveContext$AuthoritativeNameServer {

    // ========== ПОЛЯ ==========
    final int dots;
    final java.lang.String nsName;
    final java.lang.String domainName;
    io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer next;
    boolean removed;

    // ========== МЕТОДЫ ==========

    DnsResolveContext$AuthoritativeNameServer(int arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.dots, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.nsName, io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.domainName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isRootServer() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.dots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.String domainName() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext$AuthoritativeNameServer.domainName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
