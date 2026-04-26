package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/AbstractAddressResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractAddressResolver implements io.netty.resolver.AddressResolver {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.EventExecutor executor;
    private final io.netty.util.internal.TypeParameterMatcher matcher;

    // ========== МЕТОДЫ ==========

    protected AbstractAddressResolver(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "executor", "T"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.internal.TypeParameterMatcher.find
        // Доступ к полям: io.netty.resolver.AbstractAddressResolver.executor, io.netty.resolver.AbstractAddressResolver.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractAddressResolver(io.netty.util.concurrent.EventExecutor arg0, java.lang.Class arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "executor"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.internal.TypeParameterMatcher.get
        // Доступ к полям: io.netty.resolver.AbstractAddressResolver.executor, io.netty.resolver.AbstractAddressResolver.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.util.concurrent.EventExecutor executor() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.resolver.AbstractAddressResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSupported(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.TypeParameterMatcher.match
        // Доступ к полям: io.netty.resolver.AbstractAddressResolver.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isResolved(java.net.SocketAddress arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.resolver.AbstractAddressResolver.isSupported, java.nio.channels.UnsupportedAddressTypeException.<init>, io.netty.resolver.AbstractAddressResolver.doIsResolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean doIsResolved(java.net.SocketAddress arg0);

    public final io.netty.util.concurrent.Future resolve(java.net.SocketAddress arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "address"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.AbstractAddressResolver.isSupported, io.netty.resolver.AbstractAddressResolver.executor, java.nio.channels.UnsupportedAddressTypeException.<init>, io.netty.util.concurrent.EventExecutor.newFailedFuture
        // Доступ к полям: io.netty.resolver.AbstractAddressResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolve(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "address", "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.AbstractAddressResolver.isSupported, java.nio.channels.UnsupportedAddressTypeException.<init>, io.netty.util.concurrent.Promise.setFailure, io.netty.resolver.AbstractAddressResolver.isResolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolveAll(java.net.SocketAddress arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "address"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.AbstractAddressResolver.isSupported, io.netty.resolver.AbstractAddressResolver.executor, java.nio.channels.UnsupportedAddressTypeException.<init>, io.netty.util.concurrent.EventExecutor.newFailedFuture
        // Доступ к полям: io.netty.resolver.AbstractAddressResolver.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future resolveAll(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "address", "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.resolver.AbstractAddressResolver.isSupported, java.nio.channels.UnsupportedAddressTypeException.<init>, io.netty.util.concurrent.Promise.setFailure, io.netty.resolver.AbstractAddressResolver.isResolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void doResolve(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception;

    protected abstract void doResolveAll(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception;

    public void close() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
