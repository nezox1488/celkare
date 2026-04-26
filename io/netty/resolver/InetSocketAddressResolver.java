package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/InetSocketAddressResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class InetSocketAddressResolver extends io.netty.resolver.AbstractAddressResolver {

    // ========== ПОЛЯ ==========
    final io.netty.resolver.NameResolver nameResolver;

    // ========== МЕТОДЫ ==========

    public InetSocketAddressResolver(io.netty.util.concurrent.EventExecutor arg0, io.netty.resolver.NameResolver arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.resolver.AbstractAddressResolver.<init>
        // Доступ к полям: io.netty.resolver.InetSocketAddressResolver.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doIsResolved(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.net.InetSocketAddress.isUnresolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doResolve(java.net.InetSocketAddress arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.InetSocketAddress.getHostName, io.netty.resolver.NameResolver.resolve, io.netty.resolver.InetSocketAddressResolver$1.<init>, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.resolver.InetSocketAddressResolver.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolveAll(java.net.InetSocketAddress arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.InetSocketAddress.getHostName, io.netty.resolver.NameResolver.resolveAll, io.netty.resolver.InetSocketAddressResolver$2.<init>, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.resolver.InetSocketAddressResolver.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.NameResolver.close
        // Доступ к полям: io.netty.resolver.InetSocketAddressResolver.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolveAll(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.resolver.InetSocketAddressResolver.doResolveAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolve(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.resolver.InetSocketAddressResolver.doResolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doIsResolved(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.resolver.InetSocketAddressResolver.doIsResolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
