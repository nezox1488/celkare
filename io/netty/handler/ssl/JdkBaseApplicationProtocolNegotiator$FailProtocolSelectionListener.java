package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkBaseApplicationProtocolNegotiator$FailProtocolSelectionListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class JdkBaseApplicationProtocolNegotiator$FailProtocolSelectionListener extends io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener {

    // ========== МЕТОДЫ ==========

    JdkBaseApplicationProtocolNegotiator$FailProtocolSelectionListener(io.netty.handler.ssl.JdkSslEngine arg0, java.util.List arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void noSelectedMatchFound(java.lang.String arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Строковые константы: "No compatible protocols found"
        // Вызовы методов: javax.net.ssl.SSLHandshakeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
