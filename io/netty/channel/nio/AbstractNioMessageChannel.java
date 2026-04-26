package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/AbstractNioMessageChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractNioMessageChannel extends io.netty.channel.nio.AbstractNioChannel {

    // ========== ПОЛЯ ==========
    boolean inputShutdown;

    // ========== МЕТОДЫ ==========

    protected AbstractNioMessageChannel(io.netty.channel.Channel arg0, java.nio.channels.SelectableChannel arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel$NioMessageUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBeginRead() throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.doBeginRead
        // Доступ к полям: io.netty.channel.nio.AbstractNioMessageChannel.inputShutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 85
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.selectionKey, java.nio.channels.SelectionKey.interestOps, io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.nio.AbstractNioMessageChannel.config, io.netty.channel.ChannelConfig.getWriteSpinCount и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean continueOnWriteError() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean closeOnReadError(java.lang.Throwable arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract int doReadMessages(java.util.List arg0) throws java.lang.Exception;

    protected abstract boolean doWriteMessage(java.lang.Object arg0, io.netty.channel.ChannelOutboundBuffer arg1) throws java.lang.Exception;

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.nio.AbstractNioMessageChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
