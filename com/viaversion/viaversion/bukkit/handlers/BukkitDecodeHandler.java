package com.viaversion.viaversion.bukkit.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/handlers/BukkitDecodeHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BukkitDecodeHandler extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection connection;

    // ========== МЕТОДЫ ==========

    public BukkitDecodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitDecodeHandler.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.checkServerboundPacket, com.viaversion.viaversion.exception.CancelDecoderException.generate, com.viaversion.viaversion.api.connection.UserConnection.shouldTransformPacket, io.netty.buffer.ByteBuf.retain, java.util.List.add и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitDecodeHandler.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.util.PipelineUtil.containsCause, io.netty.handler.codec.MessageToMessageDecoder.exceptionCaught, com.viaversion.viaversion.bukkit.util.NMSUtil.isDebugPropertySet, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getState
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitDecodeHandler.connection, com.viaversion.viaversion.api.protocol.packet.State.HANDSHAKE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Строковые константы: "compress", "via-encoder", "via-encoder" и еще 3
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.userEventTriggered, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove, io.netty.channel.ChannelPipeline.addAfter
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.COMPRESSION_ENABLED_EVENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.bukkit.handlers.BukkitDecodeHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
