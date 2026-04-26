package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/EpollServerSocketChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class EpollServerSocketChannel extends io.netty.channel.epoll.AbstractEpollServerChannel implements io.netty.channel.socket.ServerSocketChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.epoll.EpollServerSocketChannelConfig config;
    private volatile java.util.Collection tcpMd5SigAddresses;

    // ========== МЕТОДЫ ==========

    public EpollServerSocketChannel() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.newSocketStream, io.netty.channel.epoll.AbstractEpollServerChannel.<init>, java.util.Collections.emptyList, io.netty.channel.epoll.EpollServerSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollServerSocketChannel.tcpMd5SigAddresses, io.netty.channel.epoll.EpollServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EpollServerSocketChannel(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.<init>, io.netty.channel.epoll.EpollServerSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollServerSocketChannel(io.netty.channel.epoll.LinuxSocket arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.<init>, java.util.Collections.emptyList, io.netty.channel.epoll.EpollServerSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollServerSocketChannel.tcpMd5SigAddresses, io.netty.channel.epoll.EpollServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EpollServerSocketChannel(io.netty.channel.epoll.LinuxSocket arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.<init>, java.util.Collections.emptyList, io.netty.channel.epoll.EpollServerSocketChannelConfig.<init>
        // Доступ к полям: io.netty.channel.epoll.EpollServerSocketChannel.tcpMd5SigAddresses, io.netty.channel.epoll.EpollServerSocketChannel.config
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
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.doBind, io.netty.channel.epoll.EpollServerSocketChannelConfig.getTcpFastopen, io.netty.channel.epoll.LinuxSocket.setTcpFastOpen, io.netty.channel.epoll.EpollServerSocketChannelConfig.getBacklog, io.netty.channel.epoll.LinuxSocket.listen
        // Доступ к полям: io.netty.channel.epoll.Native.IS_SUPPORTING_TCP_FASTOPEN, io.netty.channel.epoll.EpollServerSocketChannel.config, io.netty.channel.epoll.EpollServerSocketChannel.socket, io.netty.channel.epoll.EpollServerSocketChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollServerSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.Channel newChildChannel(int arg0, byte[] arg1, int arg2, int arg3) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.<init>, io.netty.channel.unix.NativeInetAddress.address, io.netty.channel.epoll.EpollSocketChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection tcpMd5SigAddresses() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.EpollServerSocketChannel.tcpMd5SigAddresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setTcpMd5Sig(java.util.Map arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.epoll.TcpMd5Util.newTcpMd5Sigs
        // Доступ к полям: io.netty.channel.epoll.EpollServerSocketChannel.tcpMd5SigAddresses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerSocketChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerSocketChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.epoll.EpollChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.ServerSocketChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.EpollServerSocketChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
