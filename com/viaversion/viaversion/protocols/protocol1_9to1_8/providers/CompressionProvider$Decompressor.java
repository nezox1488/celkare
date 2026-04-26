package com.viaversion.viaversion.protocols.protocol1_9to1_8.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/providers/CompressionProvider$Decompressor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CompressionProvider$Decompressor extends io.netty.handler.codec.MessageToMessageDecoder implements com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$CompressionHandler {

    // ========== ПОЛЯ ==========
    private final java.util.zip.Inflater inflater;
    private int threshold;

    // ========== МЕТОДЫ ==========

    public CompressionProvider$Decompressor(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, java.util.zip.Inflater.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Decompressor.threshold, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Decompressor.inflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 144
        // Строковые константы: "Badly compressed packet - size...", " is below server threshold of ", "Badly compressed packet - size..." и еще 1
        // Числовые константы: 2097152, 2097152
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readBytes, java.util.List.add и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Decompressor.threshold, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Decompressor.inflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCompressionThreshold(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Decompressor.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Decompressor.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
