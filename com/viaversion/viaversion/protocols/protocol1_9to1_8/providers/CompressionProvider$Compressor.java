package com.viaversion.viaversion.protocols.protocol1_9to1_8.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/providers/CompressionProvider$Compressor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CompressionProvider$Compressor extends io.netty.handler.codec.MessageToByteEncoder implements com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$CompressionHandler {

    // ========== ПОЛЯ ==========
    private final java.util.zip.Deflater deflater;
    private int threshold;

    // ========== МЕТОДЫ ==========

    public CompressionProvider$Compressor(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.util.zip.Deflater.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Compressor.threshold, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Compressor.deflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 118
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.writeByte, io.netty.buffer.ByteBuf.writeBytes, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, io.netty.buffer.ByteBuf.hasArray и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Compressor.threshold, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Compressor.deflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCompressionThreshold(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Compressor.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Compressor.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
