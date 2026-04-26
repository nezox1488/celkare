package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/Bootstrap$3.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Bootstrap$3 implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final java.net.SocketAddress val$localAddress;
    final io.netty.channel.Channel val$channel;
    final java.net.SocketAddress val$remoteAddress;
    final io.netty.channel.ChannelPromise val$connectPromise;

    // ========== МЕТОДЫ ==========

    Bootstrap$3(java.net.SocketAddress arg0, io.netty.channel.Channel arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.bootstrap.Bootstrap$3.val$localAddress, io.netty.bootstrap.Bootstrap$3.val$channel, io.netty.bootstrap.Bootstrap$3.val$remoteAddress, io.netty.bootstrap.Bootstrap$3.val$connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.Channel.connect, io.netty.channel.ChannelPromise.addListener
        // Доступ к полям: io.netty.bootstrap.Bootstrap$3.val$localAddress, io.netty.bootstrap.Bootstrap$3.val$channel, io.netty.bootstrap.Bootstrap$3.val$remoteAddress, io.netty.bootstrap.Bootstrap$3.val$connectPromise, io.netty.channel.ChannelFutureListener.CLOSE_ON_FAILURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
