package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/InetNameResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class InetNameResolver extends io.netty.resolver.SimpleNameResolver {

    // ========== ПОЛЯ ==========
    private volatile io.netty.resolver.AddressResolver addressResolver;

    // ========== МЕТОДЫ ==========

    protected InetNameResolver(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.SimpleNameResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.AddressResolver asAddressResolver() {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.resolver.InetNameResolver.executor, io.netty.resolver.InetSocketAddressResolver.<init>
        // Доступ к полям: io.netty.resolver.InetNameResolver.addressResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
