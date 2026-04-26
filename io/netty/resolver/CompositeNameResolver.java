package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/CompositeNameResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class CompositeNameResolver extends io.netty.resolver.SimpleNameResolver {

    // ========== ПОЛЯ ==========
    private final io.netty.resolver.NameResolver[] resolvers;

    // ========== МЕТОДЫ ==========

    public CompositeNameResolver(io.netty.util.concurrent.EventExecutor arg0, io.netty.resolver.NameResolver[] arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "resolvers", "resolvers[", "resolvers: " и еще 1
        // Вызовы методов: io.netty.resolver.SimpleNameResolver.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.resolver.CompositeNameResolver.resolvers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.resolver.CompositeNameResolver.doResolveRec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doResolveRec(java.lang.String arg0, io.netty.util.concurrent.Promise arg1, int arg2, java.lang.Throwable arg3) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.concurrent.Promise.setFailure, io.netty.resolver.NameResolver.resolve, io.netty.resolver.CompositeNameResolver$1.<init>, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.resolver.CompositeNameResolver.resolvers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.resolver.CompositeNameResolver.doResolveAllRec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doResolveAllRec(java.lang.String arg0, io.netty.util.concurrent.Promise arg1, int arg2, java.lang.Throwable arg3) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.concurrent.Promise.setFailure, io.netty.resolver.NameResolver.resolveAll, io.netty.resolver.CompositeNameResolver$2.<init>, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.resolver.CompositeNameResolver.resolvers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(io.netty.resolver.CompositeNameResolver arg0, java.lang.String arg1, io.netty.util.concurrent.Promise arg2, int arg3, java.lang.Throwable arg4) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.resolver.CompositeNameResolver.doResolveRec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.resolver.CompositeNameResolver arg0, java.lang.String arg1, io.netty.util.concurrent.Promise arg2, int arg3, java.lang.Throwable arg4) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.resolver.CompositeNameResolver.doResolveAllRec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
