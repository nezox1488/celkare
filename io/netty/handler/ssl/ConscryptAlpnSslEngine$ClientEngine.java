package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ConscryptAlpnSslEngine$ClientEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ConscryptAlpnSslEngine$ClientEngine extends io.netty.handler.ssl.ConscryptAlpnSslEngine {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener protocolListener;

    // ========== МЕТОДЫ ==========

    ConscryptAlpnSslEngine$ClientEngine(javax.net.ssl.SSLEngine arg0, io.netty.buffer.ByteBufAllocator arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "protocolListener"
        // Вызовы методов: io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocols, io.netty.handler.ssl.ConscryptAlpnSslEngine.<init>, io.netty.handler.ssl.ConscryptAlpnSslEngine$ClientEngine$1.<init>, org.conscrypt.Conscrypt.setHandshakeListener, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocolListenerFactory
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine$ClientEngine.protocolListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void selectProtocol() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine$ClientEngine.getWrappedEngine, org.conscrypt.Conscrypt.getApplicationProtocol, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener.selected, io.netty.handler.ssl.SslUtils.toSSLHandshakeException
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine$ClientEngine.protocolListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.handler.ssl.ConscryptAlpnSslEngine$ClientEngine arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine$ClientEngine.selectProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
