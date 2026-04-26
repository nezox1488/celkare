package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/AddressResolverGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AddressResolverGroup implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.util.Map resolvers;

    // ========== МЕТОДЫ ==========

    protected AddressResolverGroup() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.IdentityHashMap.<init>
        // Доступ к полям: io.netty.resolver.AddressResolverGroup.resolvers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.resolver.AddressResolver getResolver(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 80
        // Строковые константы: "executor", "executor not accepting a task", "failed to create a new resolve..."
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.concurrent.EventExecutor.isShuttingDown, java.lang.IllegalStateException.<init>, java.util.Map.get, io.netty.resolver.AddressResolverGroup.newResolver и другие...
        // Доступ к полям: io.netty.resolver.AddressResolverGroup.resolvers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.resolver.AddressResolver newResolver(io.netty.util.concurrent.EventExecutor arg0) throws java.lang.Exception;

    public void close() {
        // Байткод инструкций: 63
        // Строковые константы: "Failed to close a resolver:"
        // Вызовы методов: java.util.Map.values, java.util.Map.size, java.util.Collection.toArray, java.util.Map.clear, io.netty.resolver.AddressResolver.close и другие...
        // Доступ к полям: io.netty.resolver.AddressResolverGroup.resolvers, io.netty.resolver.AddressResolverGroup.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map access$000(io.netty.resolver.AddressResolverGroup arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.AddressResolverGroup.resolvers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
