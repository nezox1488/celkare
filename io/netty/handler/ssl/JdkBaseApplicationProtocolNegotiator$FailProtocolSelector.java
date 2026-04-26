package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkBaseApplicationProtocolNegotiator$FailProtocolSelector.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class JdkBaseApplicationProtocolNegotiator$FailProtocolSelector extends io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector {

    // ========== МЕТОДЫ ==========

    JdkBaseApplicationProtocolNegotiator$FailProtocolSelector(io.netty.handler.ssl.JdkSslEngine arg0, java.util.Set arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String noSelectMatchFound() throws java.lang.Exception {
        // Байткод инструкций: 5
        // Строковые константы: "Selected protocol is not suppo..."
        // Вызовы методов: javax.net.ssl.SSLHandshakeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
