package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/ServerBootstrap$ServerBootstrapAcceptor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ServerBootstrap$ServerBootstrapAcceptor extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.EventLoopGroup childGroup;
    private final io.netty.channel.ChannelHandler childHandler;
    private final java.util.Map$Entry[] childOptions;
    private final java.util.Map$Entry[] childAttrs;
    private final java.lang.Runnable enableAutoReadTask;

    // ========== МЕТОДЫ ==========

    ServerBootstrap$ServerBootstrapAcceptor(io.netty.channel.Channel arg0, io.netty.channel.EventLoopGroup arg1, io.netty.channel.ChannelHandler arg2, java.util.Map$Entry[] arg3, java.util.Map$Entry[] arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor$1.<init>
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.childGroup, io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.childHandler, io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.childOptions, io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.childAttrs, io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.enableAutoReadTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.addLast, io.netty.bootstrap.ServerBootstrap.access$100, io.netty.bootstrap.AbstractBootstrap.setChannelOptions, java.util.Map$Entry.getKey и другие...
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.childHandler, io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.childOptions, io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.childAttrs, io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.childGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void forceClose(io.netty.channel.Channel arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "Failed to register an accepted..."
        // Вызовы методов: io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.closeForcibly, io.netty.bootstrap.ServerBootstrap.access$100, io.netty.util.internal.logging.InternalLogger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.isAutoRead, io.netty.channel.ChannelConfig.setAutoRead, io.netty.channel.Channel.eventLoop
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.enableAutoReadTask, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.Channel arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap$ServerBootstrapAcceptor.forceClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
