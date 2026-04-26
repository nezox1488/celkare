package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/provider/CompressionHandlerProvider$Decompressor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CompressionHandlerProvider$Decompressor extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final java.util.zip.Inflater inflater;
    private final int threshold;

    // ========== МЕТОДЫ ==========

    public CompressionHandlerProvider$Decompressor(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, java.util.zip.Inflater.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Decompressor.threshold, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Decompressor.inflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 142
        // Строковые константы: "Badly compressed packet - size...", " is below server threshold of ", "Badly compressed packet - size..." и еще 1
        // Числовые константы: 2097152, 2097152
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readBytes, java.util.List.add и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Decompressor.threshold, io.netty.buffer.ByteBufAllocator.DEFAULT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Decompressor.inflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Decompressor.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
