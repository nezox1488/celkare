package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/SimpleNameResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SimpleNameResolver implements io.netty.resolver.NameResolver {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.EventExecutor executor;

    // ========== МЕТОДЫ ==========

    protected SimpleNameResolver(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "executor"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.SimpleNameResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.util.concurrent.EventExecutor executor() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.SimpleNameResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolve(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.resolver.SimpleNameResolver.executor, io.netty.util.concurrent.EventExecutor.newPromise, io.netty.resolver.SimpleNameResolver.resolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future resolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.SimpleNameResolver.doResolve, io.netty.util.concurrent.Promise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolveAll(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.resolver.SimpleNameResolver.executor, io.netty.util.concurrent.EventExecutor.newPromise, io.netty.resolver.SimpleNameResolver.resolveAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future resolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.SimpleNameResolver.doResolveAll, io.netty.util.concurrent.Promise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void doResolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception;

    protected abstract void doResolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception;

    public void close() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
