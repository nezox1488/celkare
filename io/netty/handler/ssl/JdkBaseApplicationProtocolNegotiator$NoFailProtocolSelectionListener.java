package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener implements io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.JdkSslEngine engineWrapper;
    private final java.util.List supportedProtocols;

    // ========== МЕТОДЫ ==========

    JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener(io.netty.handler.ssl.JdkSslEngine arg0, java.util.List arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener.engineWrapper, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener.supportedProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unsupported() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.setNegotiatedApplicationProtocol
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener.engineWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void selected(java.lang.String arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.List.contains, io.netty.handler.ssl.JdkSslEngine.setNegotiatedApplicationProtocol, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener.noSelectedMatchFound
        // Доступ к полям: io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener.supportedProtocols, io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener.engineWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void noSelectedMatchFound(java.lang.String arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
