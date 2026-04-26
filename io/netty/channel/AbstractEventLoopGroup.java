package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AbstractEventLoopGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractEventLoopGroup extends io.netty.util.concurrent.AbstractEventExecutorGroup implements io.netty.channel.EventLoopGroup {

    // ========== МЕТОДЫ ==========

    public AbstractEventLoopGroup() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract io.netty.channel.EventLoop next();

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.AbstractEventLoopGroup.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
