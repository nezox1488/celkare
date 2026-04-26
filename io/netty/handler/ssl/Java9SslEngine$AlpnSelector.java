package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/Java9SslEngine$AlpnSelector.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Java9SslEngine$AlpnSelector implements java.util.function.BiFunction {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector selector;
    private boolean called;
    static final boolean $assertionsDisabled;
    final io.netty.handler.ssl.Java9SslEngine this$0;

    // ========== МЕТОДЫ ==========

    Java9SslEngine$AlpnSelector(io.netty.handler.ssl.Java9SslEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.Java9SslEngine$AlpnSelector.this$0, io.netty.handler.ssl.Java9SslEngine$AlpnSelector.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String apply(javax.net.ssl.SSLEngine arg0, java.util.List arg1) {
        // Байткод инструкций: 31
        // Строковые константы: ""
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector.select
        // Доступ к полям: io.netty.handler.ssl.Java9SslEngine$AlpnSelector.$assertionsDisabled, io.netty.handler.ssl.Java9SslEngine$AlpnSelector.called, io.netty.handler.ssl.Java9SslEngine$AlpnSelector.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void checkUnsupported() {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.ssl.Java9SslEngine.getApplicationProtocol, java.lang.AssertionError.<init>, java.lang.String.isEmpty, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector.unsupported
        // Доступ к полям: io.netty.handler.ssl.Java9SslEngine$AlpnSelector.called, io.netty.handler.ssl.Java9SslEngine$AlpnSelector.this$0, io.netty.handler.ssl.Java9SslEngine$AlpnSelector.$assertionsDisabled, io.netty.handler.ssl.Java9SslEngine$AlpnSelector.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object apply(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.Java9SslEngine$AlpnSelector.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
