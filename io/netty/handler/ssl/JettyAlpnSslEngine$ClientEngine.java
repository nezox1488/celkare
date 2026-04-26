package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class JettyAlpnSslEngine$ClientEngine extends io.netty.handler.ssl.JettyAlpnSslEngine {

    // ========== МЕТОДЫ ==========

    JettyAlpnSslEngine$ClientEngine(javax.net.ssl.SSLEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "applicationNegotiator", "protocolListener"
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocolListenerFactory, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocols, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory.newListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeInbound() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine.getWrappedEngine, org.eclipse.jetty.alpn.ALPN.remove, io.netty.handler.ssl.JettyAlpnSslEngine.closeInbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeOutbound() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine.getWrappedEngine, org.eclipse.jetty.alpn.ALPN.remove, io.netty.handler.ssl.JettyAlpnSslEngine.closeOutbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
