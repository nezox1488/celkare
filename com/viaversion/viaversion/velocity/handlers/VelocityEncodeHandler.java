package com.viaversion.viaversion.velocity.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/handlers/VelocityEncodeHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityEncodeHandler extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection info;

    // ========== МЕТОДЫ ==========

    public VelocityEncodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // Доступ к полям: com.viaversion.viaversion.velocity.handlers.VelocityEncodeHandler.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.checkOutgoingPacket, com.viaversion.viaversion.exception.CancelEncoderException.generate, com.viaversion.viaversion.api.connection.UserConnection.shouldTransformPacket, io.netty.buffer.ByteBuf.retain, java.util.List.add и другие...
        // Доступ к полям: com.viaversion.viaversion.velocity.handlers.VelocityEncodeHandler.info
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
        // Вызовы методов: com.viaversion.viaversion.velocity.handlers.VelocityEncodeHandler.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
