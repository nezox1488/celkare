package io.netty.handler.ssl.ocsp;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ocsp/OcspClientHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class OcspClientHandler extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private static final javax.net.ssl.SSLHandshakeException OCSP_VERIFICATION_EXCEPTION;
    private final io.netty.handler.ssl.ReferenceCountedOpenSslEngine engine;

    // ========== МЕТОДЫ ==========

    protected OcspClientHandler(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "engine"
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.ocsp.OcspClientHandler.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean verify(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg1) throws java.lang.Exception;

    public void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove, io.netty.handler.ssl.SslHandshakeCompletionEvent.isSuccess, io.netty.handler.ssl.ocsp.OcspClientHandler.verify, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered
        // Доступ к полям: io.netty.handler.ssl.ocsp.OcspClientHandler.engine, io.netty.handler.ssl.ocsp.OcspClientHandler.OCSP_VERIFICATION_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
