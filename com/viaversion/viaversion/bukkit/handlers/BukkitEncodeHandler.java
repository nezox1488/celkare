package com.viaversion.viaversion.bukkit.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/handlers/BukkitEncodeHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BukkitEncodeHandler extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection connection;
    private boolean handledCompression;

    // ========== МЕТОДЫ ==========

    public BukkitEncodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.COMPRESSION_ENABLED_EVENT, com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.handledCompression, com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 72
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.checkClientboundPacket, com.viaversion.viaversion.exception.CancelEncoderException.generate, com.viaversion.viaversion.api.connection.UserConnection.shouldTransformPacket, io.netty.buffer.ByteBuf.retain, java.util.List.add и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.connection, com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.handledCompression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean handleCompressionOrder(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 76
        // Строковые константы: "compress", "via-encoder", "decompress" и еще 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.names, java.util.List.indexOf, io.netty.channel.ChannelPipeline.get, com.viaversion.viaversion.util.PipelineUtil.callDecode и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.handledCompression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void recompress(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Строковые константы: "compress"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.get, com.viaversion.viaversion.util.PipelineUtil.callEncode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.util.PipelineUtil.containsCause, io.netty.handler.codec.MessageToMessageEncoder.exceptionCaught, com.viaversion.viaversion.bukkit.util.NMSUtil.isDebugPropertySet, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getState
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.connection, com.viaversion.viaversion.api.protocol.packet.State.HANDSHAKE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.connection.UserConnection connection() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
