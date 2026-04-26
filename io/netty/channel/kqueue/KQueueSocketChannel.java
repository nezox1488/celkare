package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class KQueueSocketChannel extends io.netty.channel.kqueue.AbstractKQueueStreamChannel implements io.netty.channel.socket.SocketChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.kqueue.KQueueSocketChannelConfig config;

    // ========== МЕТОДЫ ==========

    public KQueueSocketChannel() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.newSocketStream, io.netty.channel.kqueue.AbstractKQueueStreamChannel.<init>, io.netty.channel.kqueue.KQueueSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueSocketChannel(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.<init>, io.netty.channel.kqueue.AbstractKQueueStreamChannel.<init>, io.netty.channel.kqueue.KQueueSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    KQueueSocketChannel(io.netty.channel.Channel arg0, io.netty.channel.kqueue.BsdSocket arg1, java.net.InetSocketAddress arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.<init>, io.netty.channel.kqueue.KQueueSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannel parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.KQueueSocketChannel$KQueueSocketChannelUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueSocketChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueSocketChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
