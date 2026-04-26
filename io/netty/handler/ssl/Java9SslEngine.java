package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/Java9SslEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Java9SslEngine extends io.netty.handler.ssl.JdkSslEngine {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener selectionListener;
    private final io.netty.handler.ssl.Java9SslEngine$AlpnSelector alpnSelector;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    Java9SslEngine(javax.net.ssl.SSLEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg1, boolean arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.<init>, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocolSelectorFactory, io.netty.handler.ssl.JdkApplicationProtocolNegotiator.protocols, java.util.LinkedHashSet.<init>, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory.newSelector
        // Доступ к полям: io.netty.handler.ssl.Java9SslEngine.selectionListener, io.netty.handler.ssl.Java9SslEngine.alpnSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javax.net.ssl.SSLEngineResult verifyProtocolSelection(javax.net.ssl.SSLEngineResult arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 56
        // Вызовы методов: javax.net.ssl.SSLEngineResult.getHandshakeStatus, io.netty.handler.ssl.Java9SslEngine.getApplicationProtocol, java.lang.AssertionError.<init>, java.lang.String.isEmpty, io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener.unsupported и другие...
        // Доступ к полям: javax.net.ssl.SSLEngineResult$HandshakeStatus.FINISHED, io.netty.handler.ssl.Java9SslEngine.alpnSelector, io.netty.handler.ssl.Java9SslEngine.$assertionsDisabled, io.netty.handler.ssl.Java9SslEngine.selectionListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.wrap, io.netty.handler.ssl.Java9SslEngine.verifyProtocolSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer[] arg0, java.nio.ByteBuffer arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.wrap, io.netty.handler.ssl.Java9SslEngine.verifyProtocolSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer[] arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.wrap, io.netty.handler.ssl.Java9SslEngine.verifyProtocolSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.unwrap, io.netty.handler.ssl.Java9SslEngine.verifyProtocolSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer[] arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.unwrap, io.netty.handler.ssl.Java9SslEngine.verifyProtocolSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer[] arg1, int arg2, int arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.unwrap, io.netty.handler.ssl.Java9SslEngine.verifyProtocolSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setNegotiatedApplicationProtocol(java.lang.String arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getNegotiatedApplicationProtocol() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.ssl.Java9SslEngine.getApplicationProtocol, java.lang.String.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getApplicationProtocol() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.Java9SslEngine.getWrappedEngine, io.netty.handler.ssl.Java9SslUtils.getApplicationProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getHandshakeApplicationProtocol() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.Java9SslEngine.getWrappedEngine, io.netty.handler.ssl.Java9SslUtils.getHandshakeApplicationProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setHandshakeApplicationProtocolSelector(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.Java9SslEngine.getWrappedEngine, io.netty.handler.ssl.Java9SslUtils.setHandshakeApplicationProtocolSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.function.BiFunction getHandshakeApplicationProtocolSelector() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.Java9SslEngine.getWrappedEngine, io.netty.handler.ssl.Java9SslUtils.getHandshakeApplicationProtocolSelector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
