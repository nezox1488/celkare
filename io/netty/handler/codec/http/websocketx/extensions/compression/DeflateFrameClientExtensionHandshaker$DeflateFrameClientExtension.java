package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/DeflateFrameClientExtensionHandshaker$DeflateFrameClientExtension.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DeflateFrameClientExtensionHandshaker$DeflateFrameClientExtension implements io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension {

    // ========== ПОЛЯ ==========
    private final int compressionLevel;

    // ========== МЕТОДЫ ==========

    public DeflateFrameClientExtensionHandshaker$DeflateFrameClientExtension(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameClientExtensionHandshaker$DeflateFrameClientExtension.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int rsv() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder newExtensionEncoder() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.PerFrameDeflateEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameClientExtensionHandshaker$DeflateFrameClientExtension.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder newExtensionDecoder() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.compression.PerFrameDeflateDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
