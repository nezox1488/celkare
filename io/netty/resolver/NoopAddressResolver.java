package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/NoopAddressResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NoopAddressResolver extends io.netty.resolver.AbstractAddressResolver {

    // ========== МЕТОДЫ ==========

    public NoopAddressResolver(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.AbstractAddressResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doIsResolved(java.net.SocketAddress arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doResolve(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.Promise.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolveAll(java.net.SocketAddress arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collections.singletonList, io.netty.util.concurrent.Promise.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
