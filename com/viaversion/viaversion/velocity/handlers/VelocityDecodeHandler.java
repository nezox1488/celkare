package com.viaversion.viaversion.velocity.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/handlers/VelocityDecodeHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityDecodeHandler extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection info;

    // ========== МЕТОДЫ ==========

    public VelocityDecodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>
        // Доступ к полям: com.viaversion.viaversion.velocity.handlers.VelocityDecodeHandler.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.checkIncomingPacket, com.viaversion.viaversion.exception.CancelDecoderException.generate, com.viaversion.viaversion.api.connection.UserConnection.shouldTransformPacket, io.netty.buffer.ByteBuf.retain, java.util.List.add и другие...
        // Доступ к полям: com.viaversion.viaversion.velocity.handlers.VelocityDecodeHandler.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.exceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 45
        // Строковые константы: "via-encoder", "minecraft-encoder", "via-encoder" и еще 3
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.userEventTriggered, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.get, io.netty.channel.ChannelPipeline.remove, io.netty.channel.ChannelPipeline.addBefore
        // Доступ к полям: com.viaversion.viaversion.velocity.handlers.VelocityChannelInitializer.COMPRESSION_ENABLED_EVENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.velocity.handlers.VelocityDecodeHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
