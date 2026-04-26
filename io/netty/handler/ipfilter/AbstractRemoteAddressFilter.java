package io.netty.handler.ipfilter;

// Декомпилировано с демаппингом из: io/netty/handler/ipfilter/AbstractRemoteAddressFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractRemoteAddressFilter extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== МЕТОДЫ ==========

    public AbstractRemoteAddressFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRegistered(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ipfilter.AbstractRemoteAddressFilter.handleNewChannel, io.netty.channel.ChannelHandlerContext.fireChannelRegistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Строковые константы: "cannot determine to accept or ..."
        // Вызовы методов: io.netty.handler.ipfilter.AbstractRemoteAddressFilter.handleNewChannel, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.channel.ChannelHandlerContext.channel, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean handleNewChannel(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.remoteAddress, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove, io.netty.handler.ipfilter.AbstractRemoteAddressFilter.accept
        // Доступ к полям: io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean accept(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1) throws java.lang.Exception;

    protected void channelAccepted(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.ChannelFuture channelRejected(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
