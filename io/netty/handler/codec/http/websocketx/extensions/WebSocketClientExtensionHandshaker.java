package io.netty.handler.codec.http.websocketx.extensions;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/WebSocketClientExtensionHandshaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface WebSocketClientExtensionHandshaker {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData newRequestData();

    public abstract io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension handshakeExtension(io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData arg0);

}
