package com.viaversion.viaversion.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/handlers/ViaCodecHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaCodecHandler {

    // ========== МЕТОДЫ ==========

    public abstract void transform(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception;

    public abstract void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception;

}
