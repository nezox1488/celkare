package com.viaversion.viaversion.bungee.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bungee/handlers/BungeeDecodeHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BungeeDecodeHandler extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection info;

    // ========== МЕТОДЫ ==========

    public BungeeDecodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>
        // Доступ к полям: com.viaversion.viaversion.bungee.handlers.BungeeDecodeHandler.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, com.viaversion.viaversion.exception.CancelDecoderException.generate, com.viaversion.viaversion.api.connection.UserConnection.checkServerboundPacket, com.viaversion.viaversion.api.connection.UserConnection.shouldTransformPacket и другие...
        // Доступ к полям: com.viaversion.viaversion.bungee.handlers.BungeeDecodeHandler.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.exceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.bungee.handlers.BungeeDecodeHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
