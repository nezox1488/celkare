package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/CompleteChannelFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class CompleteChannelFuture extends io.netty.util.concurrent.CompleteFuture implements io.netty.channel.ChannelFuture {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.Channel channel;

    // ========== МЕТОДЫ ==========

    protected CompleteChannelFuture(io.netty.channel.Channel arg0, io.netty.util.concurrent.EventExecutor arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "channel"
        // Вызовы методов: io.netty.util.concurrent.CompleteFuture.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.CompleteChannelFuture.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.util.concurrent.EventExecutor executor() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.CompleteFuture.executor, io.netty.channel.CompleteChannelFuture.channel, io.netty.channel.Channel.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture addListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.CompleteFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.CompleteFuture.addListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture removeListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.CompleteFuture.removeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.CompleteFuture.removeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture syncUninterruptibly() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture await() throws java.lang.InterruptedException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture awaitUninterruptibly() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel channel() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.CompleteChannelFuture.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Void getNow() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isVoid() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Future awaitUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.awaitUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future syncUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.syncUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future await() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.await
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.removeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future removeListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.removeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.addListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future addListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getNow() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.CompleteChannelFuture.getNow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
