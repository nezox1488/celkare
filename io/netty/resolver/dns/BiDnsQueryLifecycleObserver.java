package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/BiDnsQueryLifecycleObserver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class BiDnsQueryLifecycleObserver implements io.netty.resolver.dns.DnsQueryLifecycleObserver {

    // ========== ПОЛЯ ==========
    private final io.netty.resolver.dns.DnsQueryLifecycleObserver instance7;
    private final io.netty.resolver.dns.DnsQueryLifecycleObserver config6;

    // ========== МЕТОДЫ ==========

    public BiDnsQueryLifecycleObserver(io.netty.resolver.dns.DnsQueryLifecycleObserver arg0, io.netty.resolver.dns.DnsQueryLifecycleObserver arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "a", "b"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.BiDnsQueryLifecycleObserver.a, io.netty.resolver.dns.BiDnsQueryLifecycleObserver.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void queryWritten(java.net.InetSocketAddress arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.resolver.dns.DnsQueryLifecycleObserver.queryWritten
        // Доступ к полям: io.netty.resolver.dns.BiDnsQueryLifecycleObserver.a, io.netty.resolver.dns.BiDnsQueryLifecycleObserver.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void queryCancelled(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.resolver.dns.DnsQueryLifecycleObserver.queryCancelled
        // Доступ к полям: io.netty.resolver.dns.BiDnsQueryLifecycleObserver.a, io.netty.resolver.dns.BiDnsQueryLifecycleObserver.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.dns.DnsQueryLifecycleObserver queryRedirected(java.util.List arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.resolver.dns.DnsQueryLifecycleObserver.queryRedirected
        // Доступ к полям: io.netty.resolver.dns.BiDnsQueryLifecycleObserver.a, io.netty.resolver.dns.BiDnsQueryLifecycleObserver.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsQueryLifecycleObserver queryCNAMEd(io.netty.handler.codec.dns.DnsQuestion arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.resolver.dns.DnsQueryLifecycleObserver.queryCNAMEd
        // Доступ к полям: io.netty.resolver.dns.BiDnsQueryLifecycleObserver.a, io.netty.resolver.dns.BiDnsQueryLifecycleObserver.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsQueryLifecycleObserver queryNoAnswer(io.netty.handler.codec.dns.DnsResponseCode arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.resolver.dns.DnsQueryLifecycleObserver.queryNoAnswer
        // Доступ к полям: io.netty.resolver.dns.BiDnsQueryLifecycleObserver.a, io.netty.resolver.dns.BiDnsQueryLifecycleObserver.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void queryFailed(java.lang.Throwable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.resolver.dns.DnsQueryLifecycleObserver.queryFailed
        // Доступ к полям: io.netty.resolver.dns.BiDnsQueryLifecycleObserver.a, io.netty.resolver.dns.BiDnsQueryLifecycleObserver.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void querySucceed() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.resolver.dns.DnsQueryLifecycleObserver.querySucceed
        // Доступ к полям: io.netty.resolver.dns.BiDnsQueryLifecycleObserver.a, io.netty.resolver.dns.BiDnsQueryLifecycleObserver.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
