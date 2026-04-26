package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JettyNpnSslEngine$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class JettyNpnSslEngine$1 implements org.eclipse.jetty.npn.NextProtoNego$ServerProvider {

    // ========== ПОЛЯ ==========
    final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener val$protocolListener;
    final io.netty.handler.ssl.JdkApplicationProtocolNegotiator val$applicationNegotiator;
    final io.netty.handler.ssl.JettyNpnSslEngine this$0;

    // ========== МЕТОДЫ ==========

    JettyNpnSslEngine$1(io.netty.handler.ssl.JettyNpnSslEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.JettyNpnSslEngine$1.this$0, io.netty.handler.ssl.JettyNpnSslEngine$1.val$protocolListener, io.netty.handler.ssl.JettyNpnSslEngine$1.val$applicationNegotiator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unsupported() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener.unsupported
        // Доступ к полям: io.netty.handler.ssl.JettyNpnSslEngine$1.val$protocolListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List protocols() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocols
        // Доступ к полям: io.netty.handler.ssl.JettyNpnSslEngine$1.val$applicationNegotiator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void protocolSelected(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener.selected, io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.handler.ssl.JettyNpnSslEngine$1.val$protocolListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
