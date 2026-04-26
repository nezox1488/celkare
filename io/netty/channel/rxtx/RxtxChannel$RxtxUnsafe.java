package io.netty.channel.rxtx;

// Декомпилировано с демаппингом из: io/netty/channel/rxtx/RxtxChannel$RxtxUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class RxtxChannel$RxtxUnsafe extends io.netty.channel.AbstractChannel$AbstractUnsafe {

    // ========== ПОЛЯ ==========
    final io.netty.channel.rxtx.RxtxChannel this$0;

    // ========== МЕТОДЫ ==========

    private RxtxChannel$RxtxUnsafe(io.netty.channel.rxtx.RxtxChannel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.<init>
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe.ensureOpen, io.netty.channel.rxtx.RxtxChannel.isActive, io.netty.channel.rxtx.RxtxChannel.doConnect, io.netty.channel.rxtx.RxtxChannel.config и другие...
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe.this$0, io.netty.channel.rxtx.RxtxChannelOption.WAIT_TIME, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RxtxChannel$RxtxUnsafe(io.netty.channel.rxtx.RxtxChannel arg0, io.netty.channel.rxtx.RxtxChannel$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe.safeSetSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe arg0, io.netty.channel.ChannelPromise arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe.safeSetFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe.closeIfClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
