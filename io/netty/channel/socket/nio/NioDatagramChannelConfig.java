package io.netty.channel.socket.nio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/nio/NioDatagramChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class NioDatagramChannelConfig extends io.netty.channel.socket.DefaultDatagramChannelConfig {

    // ========== ПОЛЯ ==========
    private static final java.lang.Object IP_MULTICAST_TTL;
    private static final java.lang.Object IP_MULTICAST_IF;
    private static final java.lang.Object IP_MULTICAST_LOOP;
    private static final java.lang.reflect.Method GET_OPTION;
    private static final java.lang.reflect.Method SET_OPTION;
    private final java.nio.channels.DatagramChannel javaChannel;

    // ========== МЕТОДЫ ==========

    NioDatagramChannelConfig(io.netty.channel.socket.nio.NioDatagramChannel arg0, java.nio.channels.DatagramChannel arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.channels.DatagramChannel.socket, io.netty.channel.socket.DefaultDatagramChannelConfig.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getTimeToLive() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannelConfig.getOption0, java.lang.Integer.intValue
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.IP_MULTICAST_TTL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.socket.DatagramChannelConfig setTimeToLive(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.channel.socket.nio.NioDatagramChannelConfig.setOption0
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.IP_MULTICAST_TTL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetAddress getInterface() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannelConfig.getNetworkInterface, io.netty.util.internal.SocketUtils.addressesFromNetworkInterface, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setInterface(java.net.InetAddress arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.net.NetworkInterface.getByInetAddress, io.netty.channel.socket.nio.NioDatagramChannelConfig.setNetworkInterface, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.NetworkInterface getNetworkInterface() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannelConfig.getOption0
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.IP_MULTICAST_IF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setNetworkInterface(java.net.NetworkInterface arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannelConfig.setOption0
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.IP_MULTICAST_IF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLoopbackModeDisabled() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannelConfig.getOption0, java.lang.Boolean.booleanValue
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.IP_MULTICAST_LOOP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.socket.DatagramChannelConfig setLoopbackModeDisabled(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Boolean.valueOf, io.netty.channel.socket.nio.NioDatagramChannelConfig.setOption0
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.IP_MULTICAST_LOOP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.socket.DatagramChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.DefaultDatagramChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void autoReadCleared() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannel.clearReadPending0
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object getOption0(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, java.lang.reflect.Method.invoke, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.GET_OPTION, io.netty.channel.socket.nio.NioDatagramChannelConfig.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setOption0(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, java.lang.reflect.Method.invoke, io.netty.channel.ChannelException.<init>
        // Доступ к полям: io.netty.channel.socket.nio.NioDatagramChannelConfig.SET_OPTION, io.netty.channel.socket.nio.NioDatagramChannelConfig.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioDatagramChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
