package io.netty.channel.oio;

// Декомпилировано с демаппингом из: io/netty/channel/oio/AbstractOioChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractOioChannel extends io.netty.channel.AbstractChannel {

    // ========== ПОЛЯ ==========
    protected static final int SO_TIMEOUT = 1000;
    boolean readPending;
    private final java.lang.Runnable readTask;
    private final java.lang.Runnable clearReadPendingRunnable;

    // ========== МЕТОДЫ ==========

    protected AbstractOioChannel(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.AbstractChannel.<init>, io.netty.channel.oio.AbstractOioChannel$1.<init>, io.netty.channel.oio.AbstractOioChannel$2.<init>
        // Доступ к полям: io.netty.channel.oio.AbstractOioChannel.readTask, io.netty.channel.oio.AbstractOioChannel.clearReadPendingRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.oio.AbstractOioChannel$DefaultOioUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isCompatible(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception;

    protected void doBeginRead() throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.oio.AbstractOioChannel.eventLoop, io.netty.channel.EventLoop.execute
        // Доступ к полям: io.netty.channel.oio.AbstractOioChannel.readPending, io.netty.channel.oio.AbstractOioChannel.readTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void doRead();

    protected boolean isReadPending() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.oio.AbstractOioChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setReadPending(boolean arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.channel.oio.AbstractOioChannel.isRegistered, io.netty.channel.oio.AbstractOioChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.oio.AbstractOioChannel$3.<init>, io.netty.channel.EventLoop.execute
        // Доступ к полям: io.netty.channel.oio.AbstractOioChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void clearReadPending() {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.oio.AbstractOioChannel.isRegistered, io.netty.channel.oio.AbstractOioChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.EventLoop.execute
        // Доступ к полям: io.netty.channel.oio.AbstractOioChannel.readPending, io.netty.channel.oio.AbstractOioChannel.clearReadPendingRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
