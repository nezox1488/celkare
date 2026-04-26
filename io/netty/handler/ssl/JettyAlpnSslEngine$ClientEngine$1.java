package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class JettyAlpnSslEngine$ClientEngine$1 implements org.eclipse.jetty.alpn.ALPN$ClientProvider {

    // ========== ПОЛЯ ==========
    final io.netty.handler.ssl.JdkApplicationProtocolNegotiator val$applicationNegotiator;
    final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener val$protocolListener;
    final io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine this$0;

    // ========== МЕТОДЫ ==========

    JettyAlpnSslEngine$ClientEngine$1(io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine$1.this$0, io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine$1.val$applicationNegotiator, io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine$1.val$protocolListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List protocols() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocols
        // Доступ к полям: io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine$1.val$applicationNegotiator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void selected(java.lang.String arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener.selected, io.netty.handler.ssl.SslUtils.toSSLHandshakeException
        // Доступ к полям: io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine$1.val$protocolListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unsupported() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener.unsupported
        // Доступ к полям: io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine$1.val$protocolListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
