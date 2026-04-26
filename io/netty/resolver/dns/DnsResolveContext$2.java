package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsResolveContext$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DnsResolveContext$2 implements io.netty.util.concurrent.FutureListener {

    // ========== ПОЛЯ ==========
    private int searchDomainIdx;
    final int val$initialSearchDomainIdx;
    final io.netty.util.concurrent.Promise val$promise;
    final java.lang.String[] val$searchDomains;
    final boolean val$startWithoutSearchDomain;
    final io.netty.resolver.dns.DnsResolveContext this$0;

    // ========== МЕТОДЫ ==========

    DnsResolveContext$2(io.netty.resolver.dns.DnsResolveContext arg0, int arg1, io.netty.util.concurrent.Promise arg2, java.lang.String[] arg3, boolean arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext$2.this$0, io.netty.resolver.dns.DnsResolveContext$2.val$initialSearchDomainIdx, io.netty.resolver.dns.DnsResolveContext$2.val$promise, io.netty.resolver.dns.DnsResolveContext$2.val$searchDomains, io.netty.resolver.dns.DnsResolveContext$2.val$startWithoutSearchDomain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: io.netty.util.concurrent.Future.cause, io.netty.util.concurrent.Future.getNow, io.netty.util.concurrent.Promise.trySuccess, io.netty.resolver.dns.DnsNameResolver.isTransportOrTimeoutError, io.netty.resolver.dns.DnsResolveContext.access$000 и другие...
        // Доступ к полям: io.netty.resolver.dns.DnsResolveContext$2.val$promise, io.netty.resolver.dns.DnsResolveContext$2.this$0, io.netty.resolver.dns.DnsResolveContext$2.searchDomainIdx, io.netty.resolver.dns.DnsResolveContext$2.val$searchDomains, io.netty.resolver.dns.DnsResolveContext$2.val$startWithoutSearchDomain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
