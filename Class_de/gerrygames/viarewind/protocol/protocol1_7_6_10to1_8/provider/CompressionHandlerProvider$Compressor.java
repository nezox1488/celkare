package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/provider/CompressionHandlerProvider$Compressor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CompressionHandlerProvider$Compressor extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private final java.util.zip.Deflater deflater;
    private final int threshold;

    // ========== МЕТОДЫ ==========

    public CompressionHandlerProvider$Compressor(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.util.zip.Deflater.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Compressor.threshold, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Compressor.deflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 116
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.writeByte, io.netty.buffer.ByteBuf.writeBytes, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, io.netty.buffer.ByteBuf.hasArray и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Compressor.threshold, com.viaversion.viaversion.api.type.Type.VAR_INT, io.netty.buffer.ByteBufAllocator.DEFAULT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Compressor.deflater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Compressor.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
