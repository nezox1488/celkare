package io.netty.handler.codec.http.websocketx.extensions;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/WebSocketExtensionUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class WebSocketExtensionUtil {

    // ========== ПОЛЯ ==========
    private static final java.lang.String EXTENSION_SEPARATOR = ",";
    private static final java.lang.String PARAMETER_SEPARATOR = ";";
    private static final char PARAMETER_EQUAL = 61;
    private static final java.util.regex.Pattern PARAMETER;

    // ========== МЕТОДЫ ==========

    static boolean isWebsocketUpgrade(io.netty.handler.codec.http.HttpHeaders arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.HttpHeaders.containsValue, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpHeaderValues.UPGRADE, io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.HttpHeaderValues.WEBSOCKET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.List extractExtensions(java.lang.String arg0) {
        // Байткод инструкций: 106
        // Строковые константы: ",", ";"
        // Вызовы методов: java.lang.String.split, java.util.ArrayList.<init>, java.lang.String.trim, java.util.HashMap.<init>, java.util.regex.Pattern.matcher и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionUtil.PARAMETER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String appendExtension(java.lang.String arg0, java.lang.String arg1, java.util.Map arg2) {
        // Байткод инструкций: 75
        // Строковые константы: ",", ";"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.trim, java.lang.String.isEmpty, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private WebSocketExtensionUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
