package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueDomainSocketChannel$KQueueDomainUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class KQueueDomainSocketChannel$KQueueDomainUnsafe extends io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe {

    // ========== ПОЛЯ ==========
    final io.netty.channel.kqueue.KQueueDomainSocketChannel this$0;

    // ========== МЕТОДЫ ==========

    private KQueueDomainSocketChannel$KQueueDomainUnsafe(io.netty.channel.kqueue.KQueueDomainSocketChannel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.<init>
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel$KQueueDomainUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void readReady(io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel.config, io.netty.channel.kqueue.KQueueDomainSocketChannelConfig.getReadMode, io.netty.channel.unix.DomainSocketReadMode.ordinal, io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.readReady, io.netty.channel.kqueue.KQueueDomainSocketChannel$KQueueDomainUnsafe.readReadyFd
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel$1.$SwitchMap$io$netty$channel$unix$DomainSocketReadMode, io.netty.channel.kqueue.KQueueDomainSocketChannel$KQueueDomainUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readReadyFd() {
        // Байткод инструкций: 108
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isInputShutdown, io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.clearReadFilter0, io.netty.channel.kqueue.KQueueDomainSocketChannel.config, io.netty.channel.kqueue.KQueueDomainSocketChannel$KQueueDomainUnsafe.recvBufAllocHandle, io.netty.channel.kqueue.KQueueDomainSocketChannel.pipeline и другие...
        // Доступ к полям: io.netty.channel.kqueue.KQueueDomainSocketChannel$KQueueDomainUnsafe.this$0, io.netty.channel.kqueue.KQueueDomainSocketChannel.socket, io.netty.channel.kqueue.KQueueDomainSocketChannel$KQueueDomainUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    KQueueDomainSocketChannel$KQueueDomainUnsafe(io.netty.channel.kqueue.KQueueDomainSocketChannel arg0, io.netty.channel.kqueue.KQueueDomainSocketChannel$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.KQueueDomainSocketChannel$KQueueDomainUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
