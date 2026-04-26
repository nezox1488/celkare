package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class EpollSocketChannel extends io.netty.channel.epoll.AbstractEpollStreamChannel implements io.netty.channel.socket.SocketChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.epoll.EpollSocketChannelConfig config;
    private volatile java.util.Collection tcpMd5SigAddresses;

    // ========== МЕТОДЫ ==========

    public EpollSocketChannel() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.newSocketStream, io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, java.util.Collections.emptyList, io.netty.channel.epoll.EpollSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollSocketChannel.tcpMd5SigAddresses, io.netty.channel.epoll.EpollSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EpollSocketChannel(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, java.util.Collections.emptyList, io.netty.channel.epoll.EpollSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollSocketChannel.tcpMd5SigAddresses, io.netty.channel.epoll.EpollSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollSocketChannel(io.netty.channel.epoll.LinuxSocket arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, java.util.Collections.emptyList, io.netty.channel.epoll.EpollSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollSocketChannel.tcpMd5SigAddresses, io.netty.channel.epoll.EpollSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollSocketChannel(io.netty.channel.Channel arg0, io.netty.channel.epoll.LinuxSocket arg1, java.net.InetSocketAddress arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.<init>, java.util.Collections.emptyList, io.netty.channel.epoll.EpollSocketChannelConfig.<init>, io.netty.channel.epoll.EpollServerSocketChannel.tcpMd5SigAddresses
        // Доступ к полям: io.netty.channel.epoll.EpollSocketChannel.tcpMd5SigAddresses, io.netty.channel.epoll.EpollSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.epoll.EpollTcpInfo tcpInfo() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.EpollTcpInfo.<init>, io.netty.channel.epoll.EpollSocketChannel.tcpInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollTcpInfo tcpInfo(io.netty.channel.epoll.EpollTcpInfo arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.getTcpInfo, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollSocketChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannel parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.EpollSocketChannel$EpollSocketChannelUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setTcpMd5Sig(java.util.Map arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.epoll.TcpMd5Util.newTcpMd5Sigs
        // Доступ к полям: io.netty.channel.epoll.EpollSocketChannel.tcpMd5SigAddresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollSocketChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollSocketChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.SocketChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
