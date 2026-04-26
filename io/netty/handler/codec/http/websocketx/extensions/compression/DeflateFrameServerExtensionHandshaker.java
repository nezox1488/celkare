package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/DeflateFrameServerExtensionHandshaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DeflateFrameServerExtensionHandshaker implements io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandshaker {

    // ========== ПОЛЯ ==========
    static final java.lang.String X_WEBKIT_DEFLATE_FRAME_EXTENSION = "x-webkit-deflate-frame";
    static final java.lang.String DEFLATE_FRAME_EXTENSION = "deflate-frame";
    private final int compressionLevel;

    // ========== МЕТОДЫ ==========

    public DeflateFrameServerExtensionHandshaker() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameServerExtensionHandshaker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DeflateFrameServerExtensionHandshaker(int arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameServerExtensionHandshaker.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension handshakeExtension(io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "x-webkit-deflate-frame", "deflate-frame"
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.name, java.lang.String.equals, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.parameters, java.util.Map.isEmpty, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameServerExtensionHandshaker.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
