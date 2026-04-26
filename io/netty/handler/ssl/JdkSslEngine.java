package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkSslEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class JdkSslEngine extends javax.net.ssl.SSLEngine implements io.netty.handler.ssl.ApplicationProtocolAccessor {

    // ========== ПОЛЯ ==========
    private final javax.net.ssl.SSLEngine engine;
    private volatile java.lang.String applicationProtocol;

    // ========== МЕТОДЫ ==========

    JdkSslEngine(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.SSLEngine.<init>
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getNegotiatedApplicationProtocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.applicationProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setNegotiatedApplicationProtocol(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.applicationProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.net.ssl.SSLSession getSession() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getSession
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngine getWrappedEngine() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void closeInbound() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.closeInbound
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeOutbound() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.closeOutbound
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPeerHost() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getPeerHost
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPeerPort() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getPeerPort
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.SSLEngine.wrap
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer[] arg0, java.nio.ByteBuffer arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.SSLEngine.wrap
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer[] arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 8
        // Вызовы методов: javax.net.ssl.SSLEngine.wrap
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.SSLEngine.unwrap
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer[] arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.SSLEngine.unwrap
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer[] arg1, int arg2, int arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 8
        // Вызовы методов: javax.net.ssl.SSLEngine.unwrap
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Runnable getDelegatedTask() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getDelegatedTask
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInboundDone() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.isInboundDone
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOutboundDone() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.isOutboundDone
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String[] getSupportedCipherSuites() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getSupportedCipherSuites
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getEnabledCipherSuites() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getEnabledCipherSuites
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEnabledCipherSuites(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.SSLEngine.setEnabledCipherSuites
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getSupportedProtocols() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getSupportedProtocols
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getEnabledProtocols() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getEnabledProtocols
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEnabledProtocols(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.SSLEngine.setEnabledProtocols
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.net.ssl.SSLSession getHandshakeSession() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getHandshakeSession
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void beginHandshake() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.beginHandshake
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.net.ssl.SSLEngineResult$HandshakeStatus getHandshakeStatus() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getHandshakeStatus
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUseClientMode(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.SSLEngine.setUseClientMode
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getUseClientMode() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getUseClientMode
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setNeedClientAuth(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.SSLEngine.setNeedClientAuth
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getNeedClientAuth() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getNeedClientAuth
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setWantClientAuth(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.SSLEngine.setWantClientAuth
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getWantClientAuth() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getWantClientAuth
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEnableSessionCreation(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.SSLEngine.setEnableSessionCreation
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getEnableSessionCreation() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getEnableSessionCreation
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javax.net.ssl.SSLParameters getSSLParameters() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLEngine.getSSLParameters
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSSLParameters(javax.net.ssl.SSLParameters arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.SSLEngine.setSSLParameters
        // Доступ к полям: io.netty.handler.ssl.JdkSslEngine.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
