package io.netty.handler.codec.http.websocketx.extensions.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/compression/PerMessageDeflateServerExtensionHandshaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PerMessageDeflateServerExtensionHandshaker implements io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandshaker {

    // ========== ПОЛЯ ==========
    public static final int MIN_WINDOW_SIZE = 8;
    public static final int MAX_WINDOW_SIZE = 15;
    static final java.lang.String PERMESSAGE_DEFLATE_EXTENSION = "permessage-deflate";
    static final java.lang.String CLIENT_MAX_WINDOW = "client_max_window_bits";
    static final java.lang.String SERVER_MAX_WINDOW = "server_max_window_bits";
    static final java.lang.String CLIENT_NO_CONTEXT = "client_no_context_takeover";
    static final java.lang.String SERVER_NO_CONTEXT = "server_no_context_takeover";
    private final int compressionLevel;
    private final boolean allowServerWindowSize;
    private final int preferredClientWindowSize;
    private final boolean allowServerNoContext;
    private final boolean preferredClientNoContext;

    // ========== МЕТОДЫ ==========

    public PerMessageDeflateServerExtensionHandshaker() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.compression.ZlibCodecFactory.isSupportingWindowSizeAndMemLevel, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PerMessageDeflateServerExtensionHandshaker(int arg0, boolean arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 61
        // Строковые константы: "preferredServerWindowSize: ", " (expected: 8-15)", "compressionLevel: " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.compressionLevel, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.allowServerWindowSize, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.preferredClientWindowSize, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.allowServerNoContext, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.preferredClientNoContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension handshakeExtension(io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData arg0) {
        // Байткод инструкций: 121
        // Строковые константы: "permessage-deflate", "client_max_window_bits", "server_max_window_bits" и еще 2
        // Вызовы методов: io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.name, java.lang.String.equals, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData.parameters, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.preferredClientWindowSize, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.allowServerWindowSize, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.preferredClientNoContext, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.allowServerNoContext, io.netty.handler.codec.http.websocketx.extensions.compression.PerMessageDeflateServerExtensionHandshaker.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
