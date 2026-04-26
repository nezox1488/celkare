package io.netty.channel.socket.nio;

// Декомпилировано с демаппингом из: io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class NioSocketChannel$NioSocketChannelConfig extends io.netty.channel.socket.DefaultSocketChannelConfig {

    // ========== ПОЛЯ ==========
    private volatile int maxBytesPerGatheringWrite;
    final io.netty.channel.socket.nio.NioSocketChannel this$0;

    // ========== МЕТОДЫ ==========

    private NioSocketChannel$NioSocketChannelConfig(io.netty.channel.socket.nio.NioSocketChannel arg0, io.netty.channel.socket.nio.NioSocketChannel arg1, java.net.Socket arg2) {
        // Байткод инструкций: 13
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.<init>, io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.calculateMaxBytesPerGatheringWrite
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.this$0, io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.maxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void autoReadCleared() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel.access$600
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.socket.DefaultSocketChannelConfig.setSendBufferSize, io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.calculateMaxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setMaxBytesPerGatheringWrite(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.maxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getMaxBytesPerGatheringWrite() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.maxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void calculateMaxBytesPerGatheringWrite() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.getSendBufferSize, io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.setMaxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.socket.SocketChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.setSendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    NioSocketChannel$NioSocketChannelConfig(io.netty.channel.socket.nio.NioSocketChannel arg0, io.netty.channel.socket.nio.NioSocketChannel arg1, java.net.Socket arg2, io.netty.channel.socket.nio.NioSocketChannel$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.socket.nio.NioSocketChannel$NioSocketChannelConfig.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
