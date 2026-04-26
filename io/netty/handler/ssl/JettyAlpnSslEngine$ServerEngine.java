package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JettyAlpnSslEngine$ServerEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class JettyAlpnSslEngine$ServerEngine extends io.netty.handler.ssl.JettyAlpnSslEngine {

    // ========== МЕТОДЫ ==========

    JettyAlpnSslEngine$ServerEngine(javax.net.ssl.SSLEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "applicationNegotiator", "protocolSelector"
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocolSelectorFactory, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocols, java.util.LinkedHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeInbound() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine$ServerEngine.getWrappedEngine, org.eclipse.jetty.alpn.ALPN.remove, io.netty.handler.ssl.JettyAlpnSslEngine.closeInbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeOutbound() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine$ServerEngine.getWrappedEngine, org.eclipse.jetty.alpn.ALPN.remove, io.netty.handler.ssl.JettyAlpnSslEngine.closeOutbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
