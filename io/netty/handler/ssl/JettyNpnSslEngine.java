package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JettyNpnSslEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class JettyNpnSslEngine extends io.netty.handler.ssl.JdkSslEngine {

    // ========== ПОЛЯ ==========
    private static boolean available;

    // ========== МЕТОДЫ ==========

    static boolean isAvailable() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.JettyNpnSslEngine.updateAvailability
        // Доступ к полям: io.netty.handler.ssl.JettyNpnSslEngine.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void updateAvailability() {
        // Байткод инструкций: 17
        // Строковые константы: "sun.security.ssl.NextProtoNego..."
        // Вызовы методов: java.lang.Class.forName
        // Доступ к полям: io.netty.handler.ssl.JettyNpnSslEngine.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    JettyNpnSslEngine(javax.net.ssl.SSLEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg1, boolean arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "applicationNegotiator", "protocolListener", "protocolSelector"
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocolListenerFactory, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocols, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory.newListener и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeInbound() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JettyNpnSslEngine.getWrappedEngine, org.eclipse.jetty.npn.NextProtoNego.remove, io.netty.handler.ssl.JdkSslEngine.closeInbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeOutbound() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JettyNpnSslEngine.getWrappedEngine, org.eclipse.jetty.npn.NextProtoNego.remove, io.netty.handler.ssl.JdkSslEngine.closeOutbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
