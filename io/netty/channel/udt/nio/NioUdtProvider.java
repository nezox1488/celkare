package io.netty.channel.udt.nio;

// Декомпилировано с демаппингом из: io/netty/channel/udt/nio/NioUdtProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class NioUdtProvider implements io.netty.channel.ChannelFactory {

    // ========== ПОЛЯ ==========
    public static final io.netty.channel.ChannelFactory BYTE_ACCEPTOR;
    public static final io.netty.channel.ChannelFactory BYTE_CONNECTOR;
    public static final java.nio.channels.spi.SelectorProvider BYTE_PROVIDER;
    public static final io.netty.channel.ChannelFactory BYTE_RENDEZVOUS;
    public static final io.netty.channel.ChannelFactory MESSAGE_ACCEPTOR;
    public static final io.netty.channel.ChannelFactory MESSAGE_CONNECTOR;
    public static final java.nio.channels.spi.SelectorProvider MESSAGE_PROVIDER;
    public static final io.netty.channel.ChannelFactory MESSAGE_RENDEZVOUS;
    private final com.barchart.udt.nio.KindUDT kind;
    private final com.barchart.udt.TypeUDT type;

    // ========== МЕТОДЫ ==========

    public static com.barchart.udt.nio.ChannelUDT channelUDT(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtByteAcceptorChannel.javaChannel, io.netty.channel.udt.nio.NioUdtByteRendezvousChannel.javaChannel, io.netty.channel.udt.nio.NioUdtByteConnectorChannel.javaChannel, io.netty.channel.udt.nio.NioUdtMessageAcceptorChannel.javaChannel, io.netty.channel.udt.nio.NioUdtMessageRendezvousChannel.javaChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.barchart.udt.nio.ServerSocketChannelUDT newAcceptorChannelUDT(com.barchart.udt.TypeUDT arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "failed to open a server socket..."
        // Вызовы методов: com.barchart.udt.nio.SelectorProviderUDT.from, com.barchart.udt.nio.SelectorProviderUDT.openServerSocketChannel, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.barchart.udt.nio.SocketChannelUDT newConnectorChannelUDT(com.barchart.udt.TypeUDT arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "failed to open a socket channe..."
        // Вызовы методов: com.barchart.udt.nio.SelectorProviderUDT.from, com.barchart.udt.nio.SelectorProviderUDT.openSocketChannel, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.barchart.udt.nio.RendezvousChannelUDT newRendezvousChannelUDT(com.barchart.udt.TypeUDT arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "failed to open a rendezvous ch..."
        // Вызовы методов: com.barchart.udt.nio.SelectorProviderUDT.from, com.barchart.udt.nio.SelectorProviderUDT.openRendezvousChannel, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.barchart.udt.SocketUDT socketUDT(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtProvider.channelUDT, com.barchart.udt.nio.ChannelUDT.socketUDT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private NioUdtProvider(com.barchart.udt.TypeUDT arg0, com.barchart.udt.nio.KindUDT arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtProvider.type, io.netty.channel.udt.nio.NioUdtProvider.kind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.barchart.udt.nio.KindUDT kind() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtProvider.kind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannel newChannel() {
        // Байткод инструкций: 113
        // Строковые константы: "wrong type=", "wrong type=", "wrong type=" и еще 1
        // Вызовы методов: com.barchart.udt.nio.KindUDT.ordinal, com.barchart.udt.TypeUDT.ordinal, io.netty.channel.udt.nio.NioUdtMessageAcceptorChannel.<init>, io.netty.channel.udt.nio.NioUdtByteAcceptorChannel.<init>, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtProvider$1.$SwitchMap$com$barchart$udt$nio$KindUDT, io.netty.channel.udt.nio.NioUdtProvider.kind, io.netty.channel.udt.nio.NioUdtProvider$1.$SwitchMap$com$barchart$udt$TypeUDT, io.netty.channel.udt.nio.NioUdtProvider.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.barchart.udt.TypeUDT type() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.nio.NioUdtProvider.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel newChannel() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.udt.nio.NioUdtProvider.newChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
