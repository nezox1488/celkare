package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/TraceDnsQueryLifeCycleObserverFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class TraceDnsQueryLifeCycleObserverFactory implements io.netty.resolver.dns.DnsQueryLifecycleObserverFactory {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger DEFAULT_LOGGER;
    private static final io.netty.util.internal.logging.InternalLogLevel DEFAULT_LEVEL;
    private final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.util.internal.logging.InternalLogLevel level;

    // ========== МЕТОДЫ ==========

    TraceDnsQueryLifeCycleObserverFactory() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.dns.TraceDnsQueryLifeCycleObserverFactory.<init>
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifeCycleObserverFactory.DEFAULT_LOGGER, io.netty.resolver.dns.TraceDnsQueryLifeCycleObserverFactory.DEFAULT_LEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    TraceDnsQueryLifeCycleObserverFactory(io.netty.util.internal.logging.InternalLogger arg0, io.netty.util.internal.logging.InternalLogLevel arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "logger", "level"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifeCycleObserverFactory.logger, io.netty.resolver.dns.TraceDnsQueryLifeCycleObserverFactory.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.dns.DnsQueryLifecycleObserver newDnsQueryLifecycleObserver(io.netty.handler.codec.dns.DnsQuestion arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.resolver.dns.TraceDnsQueryLifecycleObserver.<init>
        // Доступ к полям: io.netty.resolver.dns.TraceDnsQueryLifeCycleObserverFactory.logger, io.netty.resolver.dns.TraceDnsQueryLifeCycleObserverFactory.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
