package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueServerSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class KQueueServerSocketChannel extends io.netty.channel.kqueue.AbstractKQueueServerChannel implements io.netty.channel.socket.ServerSocketChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.kqueue.KQueueServerSocketChannelConfig config;

    // ========== МЕТОДЫ ==========

    public KQueueServerSocketChannel() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.newSocketStream, io.netty.channel.kqueue.AbstractKQueueServerChannel.<init>, io.netty.channel.kqueue.KQueueServerSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KQueueServerSocketChannel(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.<init>, io.netty.channel.kqueue.KQueueServerSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    KQueueServerSocketChannel(io.netty.channel.kqueue.BsdSocket arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.<init>, io.netty.channel.kqueue.KQueueServerSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    KQueueServerSocketChannel(io.netty.channel.kqueue.BsdSocket arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.<init>, io.netty.channel.kqueue.KQueueServerSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isCompatible(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.doBind, io.netty.channel.kqueue.KQueueServerSocketChannelConfig.getBacklog, io.netty.channel.kqueue.BsdSocket.listen
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerSocketChannel.socket, io.netty.channel.kqueue.KQueueServerSocketChannel.config, io.netty.channel.kqueue.KQueueServerSocketChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueServerSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.kqueue.KQueueServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.Channel newChildChannel(int arg0, byte[] arg1, int arg2, int arg3) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.<init>, io.netty.channel.unix.NativeInetAddress.address, io.netty.channel.kqueue.KQueueSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.kqueue.KQueueChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.KQueueServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
