package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/DnsNameResolverException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DnsNameResolverException extends java.lang.RuntimeException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8826717909627131850;
    private final java.net.InetSocketAddress remoteAddress;
    private final io.netty.handler.codec.dns.DnsQuestion question;

    // ========== МЕТОДЫ ==========

    public DnsNameResolverException(java.net.InetSocketAddress arg0, io.netty.handler.codec.dns.DnsQuestion arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.RuntimeException.<init>, io.netty.resolver.dns.DnsNameResolverException.validateRemoteAddress, io.netty.resolver.dns.DnsNameResolverException.validateQuestion
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverException.remoteAddress, io.netty.resolver.dns.DnsNameResolverException.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DnsNameResolverException(java.net.InetSocketAddress arg0, io.netty.handler.codec.dns.DnsQuestion arg1, java.lang.String arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.RuntimeException.<init>, io.netty.resolver.dns.DnsNameResolverException.validateRemoteAddress, io.netty.resolver.dns.DnsNameResolverException.validateQuestion
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverException.remoteAddress, io.netty.resolver.dns.DnsNameResolverException.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.net.InetSocketAddress validateRemoteAddress(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "remoteAddress"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.dns.DnsQuestion validateQuestion(io.netty.handler.codec.dns.DnsQuestion arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "question"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverException.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuestion question() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.dns.DnsNameResolverException.question
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable fillInStackTrace() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.dns.DnsNameResolverException.setStackTrace
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_STACK_TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
