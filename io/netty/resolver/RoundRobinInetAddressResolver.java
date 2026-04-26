package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/RoundRobinInetAddressResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RoundRobinInetAddressResolver extends io.netty.resolver.InetNameResolver {

    // ========== ПОЛЯ ==========
    private final io.netty.resolver.NameResolver nameResolver;

    // ========== МЕТОДЫ ==========

    public RoundRobinInetAddressResolver(io.netty.util.concurrent.EventExecutor arg0, io.netty.resolver.NameResolver arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.resolver.InetNameResolver.<init>
        // Доступ к полям: io.netty.resolver.RoundRobinInetAddressResolver.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.resolver.NameResolver.resolveAll, io.netty.resolver.RoundRobinInetAddressResolver$1.<init>, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.resolver.RoundRobinInetAddressResolver.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.resolver.NameResolver.resolveAll, io.netty.resolver.RoundRobinInetAddressResolver$2.<init>, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.resolver.RoundRobinInetAddressResolver.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int randomIndex(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.threadLocalRandom, java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.resolver.RoundRobinInetAddressResolver.randomIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
