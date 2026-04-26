package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/Java9SslUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Java9SslUtils {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.lang.reflect.Method SET_APPLICATION_PROTOCOLS;
    private static final java.lang.reflect.Method GET_APPLICATION_PROTOCOL;
    private static final java.lang.reflect.Method GET_HANDSHAKE_APPLICATION_PROTOCOL;
    private static final java.lang.reflect.Method SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;
    private static final java.lang.reflect.Method GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;

    // ========== МЕТОДЫ ==========

    private Java9SslUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean supportsAlpn() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.ssl.Java9SslUtils.GET_APPLICATION_PROTOCOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String getApplicationProtocol(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.ssl.Java9SslUtils.GET_APPLICATION_PROTOCOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getHandshakeApplicationProtocol(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.ssl.Java9SslUtils.GET_HANDSHAKE_APPLICATION_PROTOCOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void setApplicationProtocols(javax.net.ssl.SSLEngine arg0, java.util.List arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: javax.net.ssl.SSLEngine.getSSLParameters, java.util.List.toArray, java.lang.reflect.Method.invoke, java.lang.IllegalStateException.<init>, javax.net.ssl.SSLEngine.setSSLParameters
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_STRINGS, io.netty.handler.ssl.Java9SslUtils.SET_APPLICATION_PROTOCOLS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setHandshakeApplicationProtocolSelector(javax.net.ssl.SSLEngine arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.ssl.Java9SslUtils.SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.function.BiFunction getHandshakeApplicationProtocolSelector(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.ssl.Java9SslUtils.GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
