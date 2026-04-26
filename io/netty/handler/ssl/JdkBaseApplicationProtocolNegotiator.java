package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkBaseApplicationProtocolNegotiator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class JdkBaseApplicationProtocolNegotiator implements io.netty.handler.ssl.JdkApplicationProtocolNegotiator {

    // ========== ПОЛЯ ==========
    private final java.util.List protocols;
    private final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory selectorFactory;
    private final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory listenerFactory;
    private final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory wrapperFactory;
    static final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory FAIL_SELECTOR_FACTORY;
    static final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory NO_FAIL_SELECTOR_FACTORY;
    static final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory FAIL_SELECTION_LISTENER_FACTORY;
    static final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory NO_FAIL_SELECTION_LISTENER_FACTORY;

    // ========== МЕТОДЫ ==========

    JdkBaseApplicationProtocolNegotiator(io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory arg2, java.lang.Iterable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolUtil.toList, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    JdkBaseApplicationProtocolNegotiator(io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolUtil.toList, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private JdkBaseApplicationProtocolNegotiator(io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory arg2, java.util.List arg3) {
        // Байткод инструкций: 28
        // Строковые константы: "wrapperFactory", "selectorFactory", "listenerFactory" и еще 1
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collections.unmodifiableList
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.wrapperFactory, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.selectorFactory, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.listenerFactory, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List protocols() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory protocolSelectorFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.selectorFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory protocolListenerFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.listenerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory wrapperFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.wrapperFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
