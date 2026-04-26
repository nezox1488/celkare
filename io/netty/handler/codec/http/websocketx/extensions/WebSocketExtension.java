package io.netty.handler.codec.http.websocketx.extensions;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/WebSocketExtension.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface WebSocketExtension {

    // ========== ПОЛЯ ==========
    public static final int RSV1 = 4;
    public static final int RSV2 = 2;
    public static final int RSV3 = 1;

    // ========== МЕТОДЫ ==========

    public abstract int rsv();

    public abstract io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder newExtensionEncoder();

    public abstract io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder newExtensionDecoder();

}
