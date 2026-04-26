package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkAlpnApplicationProtocolNegotiator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class JdkAlpnApplicationProtocolNegotiator extends io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator {

    // ========== ПОЛЯ ==========
    private static final boolean AVAILABLE;
    private static final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory ALPN_WRAPPER;

    // ========== МЕТОДЫ ==========

    public JdkAlpnApplicationProtocolNegotiator(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkAlpnApplicationProtocolNegotiator(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkAlpnApplicationProtocolNegotiator(boolean arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkAlpnApplicationProtocolNegotiator(boolean arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkAlpnApplicationProtocolNegotiator(boolean arg0, boolean arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.<init>
        // Доступ к полям: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.FAIL_SELECTOR_FACTORY, io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.NO_FAIL_SELECTOR_FACTORY, io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.FAIL_SELECTION_LISTENER_FACTORY, io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.NO_FAIL_SELECTION_LISTENER_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkAlpnApplicationProtocolNegotiator(boolean arg0, boolean arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.<init>
        // Доступ к полям: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.FAIL_SELECTOR_FACTORY, io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.NO_FAIL_SELECTOR_FACTORY, io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.FAIL_SELECTION_LISTENER_FACTORY, io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.NO_FAIL_SELECTION_LISTENER_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkAlpnApplicationProtocolNegotiator(io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.<init>
        // Доступ к полям: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.ALPN_WRAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkAlpnApplicationProtocolNegotiator(io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.<init>
        // Доступ к полям: io.netty.handler.ssl.JdkAlpnApplicationProtocolNegotiator.ALPN_WRAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean jdkAlpnSupported() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.handler.ssl.Java9SslUtils.supportsAlpn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory wrapperFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.wrapperFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory protocolListenerFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.protocolListenerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory protocolSelectorFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.protocolSelectorFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List protocols() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
