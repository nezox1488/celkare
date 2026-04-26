package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/AbstractBootstrap$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class AbstractBootstrap$2 implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final io.netty.channel.ChannelFuture val$regFuture;
    final io.netty.channel.Channel val$channel;
    final java.net.SocketAddress val$localAddress;
    final io.netty.channel.ChannelPromise val$promise;

    // ========== МЕТОДЫ ==========

    AbstractBootstrap$2(io.netty.channel.ChannelFuture arg0, io.netty.channel.Channel arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap$2.val$regFuture, io.netty.bootstrap.AbstractBootstrap$2.val$channel, io.netty.bootstrap.AbstractBootstrap$2.val$localAddress, io.netty.bootstrap.AbstractBootstrap$2.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.Channel.bind, io.netty.channel.ChannelFuture.addListener, io.netty.channel.ChannelFuture.cause, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap$2.val$regFuture, io.netty.bootstrap.AbstractBootstrap$2.val$channel, io.netty.bootstrap.AbstractBootstrap$2.val$localAddress, io.netty.bootstrap.AbstractBootstrap$2.val$promise, io.netty.channel.ChannelFutureListener.CLOSE_ON_FAILURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
