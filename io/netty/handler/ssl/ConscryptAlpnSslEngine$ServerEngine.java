package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ConscryptAlpnSslEngine$ServerEngine extends io.netty.handler.ssl.ConscryptAlpnSslEngine {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector protocolSelector;

    // ========== МЕТОДЫ ==========

    ConscryptAlpnSslEngine$ServerEngine(javax.net.ssl.SSLEngine arg0, io.netty.buffer.ByteBufAllocator arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg2) {
        // Байткод инструкций: 28
        // Строковые константы: "protocolSelector"
        // Вызовы методов: io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocols, io.netty.handler.ssl.ConscryptAlpnSslEngine.<init>, io.netty.handler.ssl.ConscryptAlpnSslEngine$ServerEngine$1.<init>, org.conscrypt.Conscrypt.setHandshakeListener, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocolSelectorFactory
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine$ServerEngine.protocolSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void selectProtocol() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine$ServerEngine.getWrappedEngine, org.conscrypt.Conscrypt.getApplicationProtocol, java.util.Collections.singletonList, java.util.Collections.emptyList, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector.select
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine$ServerEngine.protocolSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.handler.ssl.ConscryptAlpnSslEngine$ServerEngine arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine$ServerEngine.selectProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
