package com.viaversion.viaversion.classgenerator.generated;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/classgenerator/generated/HandlerSupplier.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface HandlerSupplier {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.MessageToMessageEncoder newEncodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0);

    public abstract io.netty.handler.codec.MessageToMessageDecoder newDecodeHandler(com.viaversion.viaversion.api.connection.UserConnection arg0);

}
