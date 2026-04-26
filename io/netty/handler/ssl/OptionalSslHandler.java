package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OptionalSslHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class OptionalSslHandler extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.SslContext sslContext;

    // ========== МЕТОДЫ ==========

    public OptionalSslHandler(io.netty.handler.ssl.SslContext arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "sslContext"
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.OptionalSslHandler.sslContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.ssl.SslHandler.isEncrypted, io.netty.handler.ssl.OptionalSslHandler.handleSsl, io.netty.handler.ssl.OptionalSslHandler.handleNonSsl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleSsl(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.handler.ssl.OptionalSslHandler.newSslHandler, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.handler.ssl.OptionalSslHandler.newSslHandlerName, io.netty.channel.ChannelPipeline.replace, io.netty.handler.ssl.SslHandler.engine
        // Доступ к полям: io.netty.handler.ssl.OptionalSslHandler.sslContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleNonSsl(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.ssl.OptionalSslHandler.newNonSslHandler, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.handler.ssl.OptionalSslHandler.newNonSslHandlerName, io.netty.channel.ChannelPipeline.replace, io.netty.channel.ChannelPipeline.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String newSslHandlerName() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.ssl.SslHandler newSslHandler(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.ssl.SslContext arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.ssl.SslContext.newHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String newNonSslHandlerName() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.ChannelHandler newNonSslHandler(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
