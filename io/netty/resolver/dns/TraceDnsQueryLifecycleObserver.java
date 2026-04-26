package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/TraceDnsQueryLifecycleObserver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class TraceDnsQueryLifecycleObserver implements io.netty.resolver.dns.DnsQueryLifecycleObserver {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.util.internal.logging.InternalLogLevel level;
    private final io.netty.handler.codec.dns.DnsQuestion question;
    private java.net.InetSocketAddress dnsServerAddress;

    // ========== МЕТОДЫ ==========

    TraceDnsQueryLifecycleObserver(io.netty.handler.codec.dns.DnsQuestion arg0, io.netty.util.internal.logging.InternalLogger arg1, io.netty.util.internal.logging.InternalLogLevel arg2) {
        // Байткод инструкций: 21
        // Строковые константы: "question", "logger", "level"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.question, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.logger, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void queryWritten(java.net.InetSocketAddress arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.dnsServerAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void queryCancelled(int arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "from {} : {} cancelled with {}...", "{} query never written and can..."
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.dnsServerAddress, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.logger, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.level, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.dns.DnsQueryLifecycleObserver queryRedirected(java.util.List arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "from {} : {} redirected"
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.logger, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.level, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.dnsServerAddress, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsQueryLifecycleObserver queryCNAMEd(io.netty.handler.codec.dns.DnsQuestion arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "from {} : {} CNAME question {}"
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.logger, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.level, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.dnsServerAddress, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.resolver.dns.DnsQueryLifecycleObserver queryNoAnswer(io.netty.handler.codec.dns.DnsResponseCode arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "from {} : {} no answer {}"
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.logger, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.level, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.dnsServerAddress, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void queryFailed(java.lang.Throwable arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "from {} : {} failure", "{} query never written and fai..."
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.log
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.dnsServerAddress, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.logger, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.level, io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void querySucceed() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
