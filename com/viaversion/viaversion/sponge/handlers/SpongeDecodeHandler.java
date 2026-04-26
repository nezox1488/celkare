package com.viaversion.viaversion.sponge.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/sponge/handlers/SpongeDecodeHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongeDecodeHandler extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.ByteToMessageDecoder minecraftDecoder;
    private final com.viaversion.viaversion.api.connection.UserConnection info;

    // ========== МЕТОДЫ ==========

    public SpongeDecodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0, io.netty.handler.codec.ByteToMessageDecoder arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeDecodeHandler.info, com.viaversion.viaversion.sponge.handlers.SpongeDecodeHandler.minecraftDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 85
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.checkServerboundPacket, io.netty.buffer.ByteBuf.clear, com.viaversion.viaversion.exception.CancelDecoderException.generate, com.viaversion.viaversion.api.connection.UserConnection.shouldTransformPacket, io.netty.channel.ChannelHandlerContext.alloc и другие...
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeDecodeHandler.info, com.viaversion.viaversion.sponge.handlers.SpongeDecodeHandler.minecraftDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.exceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
