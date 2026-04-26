package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension implements io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension {

    // ========== ПОЛЯ ==========
    private final java.lang.String extensionName;
    private final int compressionLevel;

    // ========== МЕТОДЫ ==========

    public DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension.extensionName, io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension.compressionLevel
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
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension.compressionLevel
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

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData newReponseData() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collections.emptyMap, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension.extensionName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
