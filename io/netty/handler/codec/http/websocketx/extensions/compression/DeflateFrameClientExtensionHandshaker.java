package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/DeflateFrameClientExtensionHandshaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DeflateFrameClientExtensionHandshaker implements io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker {

    // ========== ПОЛЯ ==========
    private final int compressionLevel;
    private final boolean useWebkitExtensionName;

    // ========== МЕТОДЫ ==========

    public DeflateFrameClientExtensionHandshaker(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameClientExtensionHandshaker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DeflateFrameClientExtensionHandshaker(int arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameClientExtensionHandshaker.compressionLevel, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameClientExtensionHandshaker.useWebkitExtensionName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData newRequestData() {
        // Байткод инструкций: 13
        // Строковые константы: "x-webkit-deflate-frame", "deflate-frame"
        // Вызовы методов: java.util.Collections.emptyMap, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameClientExtensionHandshaker.useWebkitExtensionName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension handshakeExtension(io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "x-webkit-deflate-frame", "deflate-frame"
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.name, java.lang.String.equals, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.parameters, java.util.Map.isEmpty, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameClientExtensionHandshaker$DeflateFrameClientExtension.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameClientExtensionHandshaker.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
