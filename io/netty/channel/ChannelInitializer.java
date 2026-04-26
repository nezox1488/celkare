package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelInitializer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ChannelInitializer extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.util.concurrent.ConcurrentMap initMap;

    // ========== МЕТОДЫ ==========

    public ChannelInitializer() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap
        // Доступ к полям: io.netty.channel.ChannelInitializer.initMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void initChannel(io.netty.channel.Channel arg0) throws java.lang.Exception;

    public final void channelRegistered(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelInitializer.initChannel, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.fireChannelRegistered, io.netty.channel.ChannelHandlerContext.fireChannelRegistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Строковые константы: "Failed to initialize a channel..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.channel.ChannelHandlerContext.channel, java.lang.StringBuilder.toString, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.ChannelInitializer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isRegistered, io.netty.channel.ChannelInitializer.initChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean initChannel(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.concurrent.ConcurrentMap.putIfAbsent, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.ChannelInitializer.initChannel, io.netty.channel.ChannelInitializer.remove, io.netty.channel.ChannelInitializer.exceptionCaught
        // Доступ к полям: io.netty.channel.ChannelInitializer.initMap, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void remove(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.context, io.netty.channel.ChannelPipeline.remove, java.util.concurrent.ConcurrentMap.remove
        // Доступ к полям: io.netty.channel.ChannelInitializer.initMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
