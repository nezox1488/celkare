package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AbstractChannel$CloseFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AbstractChannel$CloseFuture extends io.netty.channel.DefaultChannelPromise {

    // ========== МЕТОДЫ ==========

    AbstractChannel$CloseFuture(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPromise.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelPromise setSuccess() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPromise setFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trySuccess() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean setClosed() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPromise.trySuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Promise setFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel$CloseFuture.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
