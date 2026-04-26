package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkDefaultApplicationProtocolNegotiator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class JdkDefaultApplicationProtocolNegotiator implements io.netty.handler.ssl.JdkApplicationProtocolNegotiator {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.ssl.JdkDefaultApplicationProtocolNegotiator INSTANCE;
    private static final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory DEFAULT_SSL_ENGINE_WRAPPER_FACTORY;

    // ========== МЕТОДЫ ==========

    private JdkDefaultApplicationProtocolNegotiator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory wrapperFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.JdkDefaultApplicationProtocolNegotiator.DEFAULT_SSL_ENGINE_WRAPPER_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory protocolSelectorFactory() {
        // Байткод инструкций: 5
        // Строковые константы: "Application protocol negotiati..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory protocolListenerFactory() {
        // Байткод инструкций: 5
        // Строковые константы: "Application protocol negotiati..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List protocols() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
