package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/NativeDatagramPacketArray.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class NativeDatagramPacketArray implements io.netty.channel.ChannelOutboundBuffer$MessageProcessor {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.concurrent.FastThreadLocal ARRAY;
    private final io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket[] packets;
    private int count;

    // ========== МЕТОДЫ ==========

    private NativeDatagramPacketArray() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.<init>
        // Доступ к полям: io.netty.channel.unix.Limits.UIO_MAX_IOV, io.netty.channel.epoll.NativeDatagramPacketArray.packets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean add(io.netty.channel.socket.DatagramPacket arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.channel.socket.DatagramPacket.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.socket.DatagramPacket.recipient, io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.access$300
        // Доступ к полям: io.netty.channel.epoll.NativeDatagramPacketArray.count, io.netty.channel.epoll.NativeDatagramPacketArray.packets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean processMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.epoll.NativeDatagramPacketArray.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int count() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.NativeDatagramPacketArray.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket[] packets() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.NativeDatagramPacketArray.packets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.epoll.NativeDatagramPacketArray getInstance(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage
        // Доступ к полям: io.netty.channel.epoll.NativeDatagramPacketArray.ARRAY, io.netty.channel.epoll.NativeDatagramPacketArray.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    NativeDatagramPacketArray(io.netty.channel.epoll.NativeDatagramPacketArray$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.NativeDatagramPacketArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket[] access$100(io.netty.channel.epoll.NativeDatagramPacketArray arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.NativeDatagramPacketArray.packets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
