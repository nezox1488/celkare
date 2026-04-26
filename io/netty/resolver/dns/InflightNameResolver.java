package io.netty.resolver.dns;

// Декомпилировано с демаппингом из: io/netty/resolver/dns/InflightNameResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class InflightNameResolver implements io.netty.resolver.NameResolver {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.EventExecutor executor;
    private final io.netty.resolver.NameResolver delegate;
    private final java.util.concurrent.ConcurrentMap resolvesInProgress;
    private final java.util.concurrent.ConcurrentMap resolveAllsInProgress;

    // ========== МЕТОДЫ ==========

    InflightNameResolver(io.netty.util.concurrent.EventExecutor arg0, io.netty.resolver.NameResolver arg1, java.util.concurrent.ConcurrentMap arg2, java.util.concurrent.ConcurrentMap arg3) {
        // Байткод инструкций: 27
        // Строковые константы: "executor", "delegate", "resolvesInProgress" и еще 1
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.resolver.dns.InflightNameResolver.executor, io.netty.resolver.dns.InflightNameResolver.delegate, io.netty.resolver.dns.InflightNameResolver.resolvesInProgress, io.netty.resolver.dns.InflightNameResolver.resolveAllsInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Future resolve(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.newPromise, io.netty.resolver.dns.InflightNameResolver.resolve
        // Доступ к полям: io.netty.resolver.dns.InflightNameResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future resolveAll(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.newPromise, io.netty.resolver.dns.InflightNameResolver.resolveAll
        // Доступ к полям: io.netty.resolver.dns.InflightNameResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.NameResolver.close
        // Доступ к полям: io.netty.resolver.dns.InflightNameResolver.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Promise resolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.InflightNameResolver.resolve
        // Доступ к полям: io.netty.resolver.dns.InflightNameResolver.resolvesInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise resolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.dns.InflightNameResolver.resolve
        // Доступ к полям: io.netty.resolver.dns.InflightNameResolver.resolveAllsInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.concurrent.Promise resolve(java.util.concurrent.ConcurrentMap arg0, java.lang.String arg1, io.netty.util.concurrent.Promise arg2, boolean arg3) {
        // Байткод инструкций: 93
        // Вызовы методов: java.util.concurrent.ConcurrentMap.putIfAbsent, io.netty.util.concurrent.Promise.isDone, io.netty.resolver.dns.InflightNameResolver.transferResult, io.netty.resolver.dns.InflightNameResolver$1.<init>, io.netty.util.concurrent.Promise.addListener и другие...
        // Доступ к полям: io.netty.resolver.dns.InflightNameResolver.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void transferResult(io.netty.util.concurrent.Future arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.concurrent.Future.isSuccess, io.netty.util.concurrent.Future.getNow, io.netty.util.concurrent.Promise.trySuccess, io.netty.util.concurrent.Future.cause, io.netty.util.concurrent.Promise.tryFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.resolver.dns.InflightNameResolver.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future resolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.dns.InflightNameResolver.resolveAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future resolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.dns.InflightNameResolver.resolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.util.concurrent.Future arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.dns.InflightNameResolver.transferResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
