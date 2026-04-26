package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractNioChannel$AbstractNioUnsafe extends io.netty.channel.AbstractChannel$AbstractUnsafe implements io.netty.channel.nio.AbstractNioChannel$NioUnsafe {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;
    final io.netty.channel.nio.AbstractNioChannel this$0;

    // ========== МЕТОДЫ ==========

    protected AbstractNioChannel$AbstractNioUnsafe(io.netty.channel.nio.AbstractNioChannel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.<init>
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void removeReadOp() {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.selectionKey, java.nio.channels.SelectionKey.isValid, java.nio.channels.SelectionKey.interestOps
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.this$0, io.netty.channel.nio.AbstractNioChannel.readInterestOp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.nio.channels.SelectableChannel method26() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.javaChannel
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 91
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.ensureOpen, io.netty.channel.nio.AbstractNioChannel.access$200, java.nio.channels.ConnectionPendingException.<init>, io.netty.channel.nio.AbstractNioChannel.isActive и другие...
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.this$0, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fulfillConnectPromise(io.netty.channel.ChannelPromise arg0, boolean arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.isActive, io.netty.channel.ChannelPromise.trySuccess, io.netty.channel.nio.AbstractNioChannel.pipeline, io.netty.channel.ChannelPipeline.fireChannelActive, io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.voidPromise
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fulfillConnectPromise(io.netty.channel.ChannelPromise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.closeIfClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void finishConnect() {
        // Байткод инструкций: 96
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.eventLoop, io.netty.channel.nio.NioEventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.nio.AbstractNioChannel.isActive, io.netty.channel.nio.AbstractNioChannel.doFinishConnect и другие...
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.$assertionsDisabled, io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void flush0() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.isFlushPending, io.netty.channel.AbstractChannel$AbstractUnsafe.flush0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void forceFlush() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.flush0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isFlushPending() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.selectionKey, java.nio.channels.SelectionKey.isValid, java.nio.channels.SelectionKey.interestOps
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
