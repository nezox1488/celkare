package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/DefaultNameResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultNameResolver extends io.netty.resolver.InetNameResolver {

    // ========== МЕТОДЫ ==========

    public DefaultNameResolver(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.resolver.InetNameResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolve(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.internal.SocketUtils.addressByName, io.netty.util.concurrent.Promise.setSuccess, io.netty.util.concurrent.Promise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doResolveAll(java.lang.String arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.internal.SocketUtils.allAddressesByName, java.util.Arrays.asList, io.netty.util.concurrent.Promise.setSuccess, io.netty.util.concurrent.Promise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
