package io.netty.channel.local;

// Декомпилировано с демаппингом из: io/netty/channel/local/LocalChannel$LocalUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class LocalChannel$LocalUnsafe extends io.netty.channel.AbstractChannel$AbstractUnsafe {

    // ========== ПОЛЯ ==========
    final io.netty.channel.local.LocalChannel this$0;

    // ========== МЕТОДЫ ==========

    private LocalChannel$LocalUnsafe(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.<init>
        // Доступ к полям: io.netty.channel.local.LocalChannel$LocalUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 120
        // Строковые константы: "connection refused: "
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.local.LocalChannel$LocalUnsafe.ensureOpen, io.netty.channel.local.LocalChannel.access$500, java.nio.channels.AlreadyConnectedException.<init>, io.netty.channel.local.LocalChannel$LocalUnsafe.safeSetFailure и другие...
        // Доступ к полям: io.netty.channel.local.LocalChannel$LocalUnsafe.this$0, io.netty.channel.local.LocalChannel$State.CONNECTED, io.netty.channel.local.LocalChannel$State.BOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LocalChannel$LocalUnsafe(io.netty.channel.local.LocalChannel arg0, io.netty.channel.local.LocalChannel$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.local.LocalChannel$LocalUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
