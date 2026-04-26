package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class NativeDatagramPacketArray$NativeDatagramPacket {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.unix.IovArray array;
    private long memoryAddress;
    private int count;
    private byte[] addr;
    private int scopeId;
    private int port;

    // ========== МЕТОДЫ ==========

    NativeDatagramPacketArray$NativeDatagramPacket() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.unix.IovArray.<init>
        // Доступ к полям: io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.IovArray.release
        // Доступ к полям: io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean init(io.netty.buffer.ByteBuf arg0, java.net.InetSocketAddress arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.channel.unix.IovArray.clear, io.netty.channel.unix.IovArray.add, io.netty.channel.unix.IovArray.memoryAddress, io.netty.channel.unix.IovArray.count, java.net.InetSocketAddress.getAddress и другие...
        // Доступ к полям: io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.array, io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.memoryAddress, io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.count, io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.addr, io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.scopeId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$200(io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$300(io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket arg0, io.netty.buffer.ByteBuf arg1, java.net.InetSocketAddress arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
