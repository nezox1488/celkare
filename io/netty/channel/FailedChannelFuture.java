package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/FailedChannelFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class FailedChannelFuture extends io.netty.channel.CompleteChannelFuture {

    // ========== ПОЛЯ ==========
    private final java.lang.Throwable cause;

    // ========== МЕТОДЫ ==========

    FailedChannelFuture(io.netty.channel.Channel arg0, io.netty.util.concurrent.EventExecutor arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 16
        // Строковые константы: "cause"
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.FailedChannelFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Throwable cause() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.FailedChannelFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSuccess() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture sync() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.channel.FailedChannelFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture syncUninterruptibly() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.channel.FailedChannelFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future syncUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.FailedChannelFuture.syncUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.FailedChannelFuture.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
