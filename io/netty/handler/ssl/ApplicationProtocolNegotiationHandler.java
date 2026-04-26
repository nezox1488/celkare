package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ApplicationProtocolNegotiationHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ApplicationProtocolNegotiationHandler extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.lang.String fallbackProtocol;

    // ========== МЕТОДЫ ==========

    protected ApplicationProtocolNegotiationHandler(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "fallbackProtocol"
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolNegotiationHandler.fallbackProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 55
        // Строковые константы: "cannot find a SslHandler in th..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove, io.netty.handler.ssl.SslHandshakeCompletionEvent.isSuccess, io.netty.channel.ChannelPipeline.get, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolNegotiationHandler.fallbackProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void configurePipeline(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1) throws java.lang.Exception;

    protected void handshakeFailure(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Строковые константы: "{} TLS handshake failed:"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.util.internal.logging.InternalLogger.warn, io.netty.channel.ChannelHandlerContext.close
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolNegotiationHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Строковые константы: "{} Failed to select the applic..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.util.internal.logging.InternalLogger.warn, io.netty.channel.ChannelHandlerContext.close
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolNegotiationHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
