package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/PerMessageDeflateClientExtensionHandshaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PerMessageDeflateClientExtensionHandshaker implements io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker {

    // ========== ПОЛЯ ==========
    private final int compressionLevel;
    private final boolean allowClientWindowSize;
    private final int requestedServerWindowSize;
    private final boolean allowClientNoContext;
    private final boolean requestedServerNoContext;

    // ========== МЕТОДЫ ==========

    public PerMessageDeflateClientExtensionHandshaker() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.compression.ZlibCodecFactory.isSupportingWindowSizeAndMemLevel, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PerMessageDeflateClientExtensionHandshaker(int arg0, boolean arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 61
        // Строковые константы: "requestedServerWindowSize: ", " (expected: 8-15)", "compressionLevel: " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.compressionLevel, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.allowClientWindowSize, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.requestedServerWindowSize, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.allowClientNoContext, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.requestedServerNoContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData newRequestData() {
        // Байткод инструкций: 51
        // Строковые константы: "server_no_context_takeover", "client_no_context_takeover", "server_max_window_bits" и еще 2
        // Вызовы методов: java.util.HashMap.<init>, java.util.HashMap.put, java.lang.Integer.toString, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.requestedServerWindowSize, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.allowClientNoContext, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.allowClientWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension handshakeExtension(io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData arg0) {
        // Байткод инструкций: 142
        // Строковые константы: "permessage-deflate", "client_max_window_bits", "server_max_window_bits" и еще 2
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.name, java.lang.String.equals, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.parameters, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.allowClientWindowSize, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.allowClientNoContext, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.requestedServerNoContext, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.requestedServerWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateClientExtensionHandshaker.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
