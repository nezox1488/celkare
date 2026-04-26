package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/AbstractBootstrap$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class AbstractBootstrap$1 implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    final io.netty.bootstrap.AbstractBootstrap$PendingRegistrationPromise val$promise;
    final io.netty.channel.ChannelFuture val$regFuture;
    final io.netty.channel.Channel val$channel;
    final java.net.SocketAddress val$localAddress;
    final io.netty.bootstrap.AbstractBootstrap this$0;

    // ========== МЕТОДЫ ==========

    AbstractBootstrap$1(io.netty.bootstrap.AbstractBootstrap arg0, io.netty.bootstrap.AbstractBootstrap$PendingRegistrationPromise arg1, io.netty.channel.ChannelFuture arg2, io.netty.channel.Channel arg3, java.net.SocketAddress arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap$1.this$0, io.netty.bootstrap.AbstractBootstrap$1.val$promise, io.netty.bootstrap.AbstractBootstrap$1.val$regFuture, io.netty.bootstrap.AbstractBootstrap$1.val$channel, io.netty.bootstrap.AbstractBootstrap$1.val$localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.ChannelFuture.cause, io.netty.bootstrap.AbstractBootstrap$PendingRegistrationPromise.setFailure, io.netty.bootstrap.AbstractBootstrap$PendingRegistrationPromise.registered, io.netty.bootstrap.AbstractBootstrap.access$000
        // Доступ к полям: io.netty.bootstrap.AbstractBootstrap$1.val$promise, io.netty.bootstrap.AbstractBootstrap$1.val$regFuture, io.netty.bootstrap.AbstractBootstrap$1.val$channel, io.netty.bootstrap.AbstractBootstrap$1.val$localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap$1.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
