package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DefaultDnsCache$Entries.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultDnsCache$Entries extends java.util.concurrent.atomic.AtomicReference {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    DefaultDnsCache$Entries(io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Collections.singletonList, java.util.concurrent.atomic.AtomicReference.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add(io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry arg0) {
        // Байткод инструкций: 126
        // Вызовы методов: io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.cause, io.netty.resolver.dns.DefaultDnsCache$Entries.get, java.util.List.isEmpty, java.util.List.get, java.util.List.size и другие...
        // Доступ к полям: io.netty.resolver.dns.DefaultDnsCache$Entries.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean clearAndCancel() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Collections.emptyList, io.netty.resolver.dns.DefaultDnsCache$Entries.getAndSet, java.util.List.isEmpty, io.netty.resolver.dns.DefaultDnsCache$Entries.cancelExpiration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void cancelExpiration(java.util.List arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.size, java.util.List.get, io.netty.resolver.dns.DefaultDnsCache$DefaultDnsCacheEntry.cancelExpiration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
