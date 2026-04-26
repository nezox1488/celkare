package io.netty.channel.local;

// Декомпилировано с демаппингом из: io/netty/channel/local/LocalServerChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LocalServerChannel extends io.netty.channel.AbstractServerChannel {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.ChannelConfig config;
    private final java.util.Queue inboundBuffer;
    private final java.lang.Runnable shutdownHook;
    private volatile int state;
    private volatile io.netty.channel.local.LocalAddress localAddress;
    private volatile boolean acceptInProgress;

    // ========== МЕТОДЫ ==========

    public LocalServerChannel() {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.AbstractServerChannel.<init>, io.netty.channel.DefaultChannelConfig.<init>, java.util.ArrayDeque.<init>, io.netty.channel.local.LocalServerChannel$1.<init>, io.netty.channel.local.LocalServerChannel.config
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.config, io.netty.channel.local.LocalServerChannel.inboundBuffer, io.netty.channel.local.LocalServerChannel.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.local.LocalAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.local.LocalAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractServerChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isCompatible(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doRegister() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.local.LocalServerChannel.eventLoop, io.netty.util.concurrent.SingleThreadEventExecutor.addShutdownHook
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.local.LocalChannelRegistry.register
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.localAddress, io.netty.channel.local.LocalServerChannel.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.local.LocalChannelRegistry.unregister
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.state, io.netty.channel.local.LocalServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDeregister() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.local.LocalServerChannel.eventLoop, io.netty.util.concurrent.SingleThreadEventExecutor.removeShutdownHook
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doBeginRead() throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Queue.isEmpty, io.netty.channel.local.LocalServerChannel.readInbound
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.acceptInProgress, io.netty.channel.local.LocalServerChannel.inboundBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.channel.local.LocalChannel serve(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.channel.local.LocalServerChannel.newLocalChannel, io.netty.channel.local.LocalServerChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.local.LocalServerChannel.serve0, io.netty.channel.local.LocalServerChannel$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readInbound() {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.local.LocalServerChannel.unsafe, io.netty.channel.Channel$Unsafe.recvBufAllocHandle, io.netty.channel.local.LocalServerChannel.config, io.netty.channel.RecvByteBufAllocator$Handle.reset, io.netty.channel.local.LocalServerChannel.pipeline
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.inboundBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.local.LocalChannel newLocalChannel(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.local.LocalChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void serve0(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Queue.add, io.netty.channel.local.LocalServerChannel.readInbound
        // Доступ к полям: io.netty.channel.local.LocalServerChannel.inboundBuffer, io.netty.channel.local.LocalServerChannel.acceptInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.local.LocalServerChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.local.LocalServerChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.local.LocalServerChannel arg0, io.netty.channel.local.LocalChannel arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.local.LocalServerChannel.serve0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
