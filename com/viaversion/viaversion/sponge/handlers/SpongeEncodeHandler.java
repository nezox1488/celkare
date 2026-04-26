package com.viaversion.viaversion.sponge.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/sponge/handlers/SpongeEncodeHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongeEncodeHandler extends io.netty.handler.codec.MessageToByteEncoder implements com.viaversion.viaversion.handlers.ViaCodecHandler {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection info;
    private final io.netty.handler.codec.MessageToByteEncoder minecraftEncoder;

    // ========== МЕТОДЫ ==========

    public SpongeEncodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0, io.netty.handler.codec.MessageToByteEncoder arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeEncodeHandler.info, com.viaversion.viaversion.sponge.handlers.SpongeEncodeHandler.minecraftEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.handlers.ChannelHandlerContextWrapper.<init>, com.viaversion.viaversion.util.PipelineUtil.callEncode, java.lang.reflect.InvocationTargetException.getCause, io.netty.buffer.ByteBuf.writeBytes, com.viaversion.viaversion.sponge.handlers.SpongeEncodeHandler.transform
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeEncodeHandler.minecraftEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.checkClientboundPacket, com.viaversion.viaversion.exception.CancelEncoderException.generate, com.viaversion.viaversion.api.connection.UserConnection.shouldTransformPacket, com.viaversion.viaversion.api.connection.UserConnection.transformClientbound
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeEncodeHandler.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.exceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
