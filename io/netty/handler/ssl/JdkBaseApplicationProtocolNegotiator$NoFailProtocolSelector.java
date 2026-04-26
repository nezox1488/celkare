package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector implements io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.JdkSslEngine engineWrapper;
    private final java.util.Set supportedProtocols;

    // ========== МЕТОДЫ ==========

    JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector(io.netty.handler.ssl.JdkSslEngine arg0, java.util.Set arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector.engineWrapper, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector.supportedProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unsupported() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.setNegotiatedApplicationProtocol
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector.engineWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String select(java.util.List arg0) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.List.contains, io.netty.handler.ssl.JdkSslEngine.setNegotiatedApplicationProtocol
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector.supportedProtocols, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector.engineWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String noSelectMatchFound() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.setNegotiatedApplicationProtocol
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector.engineWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
