package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/Bootstrap$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Bootstrap$2 implements io.netty.util.concurrent.FutureListener {

    // ========== ПОЛЯ ==========
    final io.netty.channel.Channel val$channel;
    final io.netty.channel.ChannelPromise val$promise;
    final java.net.SocketAddress val$localAddress;
    final io.netty.bootstrap.Bootstrap this$0;

    // ========== МЕТОДЫ ==========

    Bootstrap$2(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.Channel arg1, io.netty.channel.ChannelPromise arg2, java.net.SocketAddress arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.bootstrap.Bootstrap$2.this$0, io.netty.bootstrap.Bootstrap$2.val$channel, io.netty.bootstrap.Bootstrap$2.val$promise, io.netty.bootstrap.Bootstrap$2.val$localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.util.concurrent.Future.cause, io.netty.channel.Channel.close, io.netty.channel.ChannelPromise.setFailure, io.netty.util.concurrent.Future.getNow, io.netty.bootstrap.Bootstrap.access$100
        // Доступ к полям: io.netty.bootstrap.Bootstrap$2.val$channel, io.netty.bootstrap.Bootstrap$2.val$promise, io.netty.bootstrap.Bootstrap$2.val$localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
