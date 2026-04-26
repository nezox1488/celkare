package com.viaversion.viaversion.bungee.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bungee/handlers/BungeeEncodeHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BungeeEncodeHandler extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection info;
    private boolean handledCompression;

    // ========== МЕТОДЫ ==========

    public BungeeEncodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // Доступ к полям: com.viaversion.viaversion.bungee.handlers.BungeeEncodeHandler.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, com.viaversion.viaversion.exception.CancelEncoderException.generate, com.viaversion.viaversion.api.connection.UserConnection.checkClientboundPacket, com.viaversion.viaversion.api.connection.UserConnection.shouldTransformPacket и другие...
        // Доступ к полям: com.viaversion.viaversion.bungee.handlers.BungeeEncodeHandler.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean handleCompressionOrder(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 85
        // Строковые константы: "compress", "via-encoder", "via-decoder" и еще 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.names, java.util.List.indexOf, com.viaversion.viaversion.bungee.util.BungeePipelineUtil.decompress, io.netty.buffer.ByteBuf.clear и другие...
        // Доступ к полям: com.viaversion.viaversion.bungee.handlers.BungeeEncodeHandler.handledCompression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void recompress(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.bungee.util.BungeePipelineUtil.compress, io.netty.buffer.ByteBuf.clear, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.exceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.bungee.handlers.BungeeEncodeHandler.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
