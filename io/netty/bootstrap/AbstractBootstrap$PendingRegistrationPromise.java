package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AbstractBootstrap$PendingRegistrationPromise extends io.netty.channel.DefaultChannelPromise {

    // ========== ПОЛЯ ==========
    private volatile boolean registered;

    // ========== МЕТОДЫ ==========

    AbstractBootstrap$PendingRegistrationPromise(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPromise.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void registered() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap$PendingRegistrationPromise.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.util.concurrent.EventExecutor executor() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.DefaultChannelPromise.executor
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap$PendingRegistrationPromise.registered, io.netty.util.concurrent.GlobalEventExecutor.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
