package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslEngine$OpenSslSession.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReferenceCountedOpenSslEngine$OpenSslSession implements javax.net.ssl.SSLSession {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.OpenSslSessionContext sessionContext;
    private javax.security.cert.X509Certificate[] x509PeerCerts;
    private java.security.cert.Certificate[] peerCerts;
    private java.lang.String protocol;
    private java.lang.String cipher;
    private byte[] field4;
    private long creationTime;
    private volatile int applicationBufferSize;
    private java.util.Map values;
    static final boolean $assertionsDisabled;
    final io.netty.handler.ssl.ReferenceCountedOpenSslEngine this$0;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslEngine$OpenSslSession(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, io.netty.handler.ssl.OpenSslSessionContext arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.applicationBufferSize, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getId() {
        // Байткод инструкций: 30
        // Вызовы методов: [B.clone
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.id, io.netty.util.internal.EmptyArrays.EMPTY_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSessionContext getSessionContext() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getCreationTime() {
        // Байткод инструкций: 39
        // Числовые константы: 1000
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$100, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$200, io.netty.internal.tcnative.SSL.getTime
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.creationTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLastAccessedTime() {
        // Байткод инструкций: 15
        // Числовые константы: -1
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$300, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.getCreationTime
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void invalidate() {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$100, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$200, io.netty.internal.tcnative.SSL.setTimeout
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValid() {
        // Байткод инструкций: 50
        // Числовые константы: 1000, 1000
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$100, java.lang.System.currentTimeMillis, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$200, io.netty.internal.tcnative.SSL.getTimeout, io.netty.internal.tcnative.SSL.getTime
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putValue(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "name", "value"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.HashMap.<init>, java.util.Map.put, javax.net.ssl.SSLSessionBindingEvent.<init>, javax.net.ssl.SSLSessionBindingListener.valueBound и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getValue(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "name"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.get
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeValue(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "name"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.remove, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.notifyUnbound
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getValueNames() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Map.isEmpty, java.util.Map.keySet, java.util.Map.size, java.util.Set.toArray
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.values, io.netty.util.internal.EmptyArrays.EMPTY_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void notifyUnbound(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: javax.net.ssl.SSLSessionBindingEvent.<init>, javax.net.ssl.SSLSessionBindingListener.valueUnbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void handshakeFinished() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 64
        // Строковые константы: "Already closed"
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$100, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$200, io.netty.internal.tcnative.SSL.getSessionId, io.netty.internal.tcnative.SSL.getCipherForSSL, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$400 и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.id, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.cipher, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.protocol, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initPeerCerts() {
        // Байткод инструкций: 115
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$200, io.netty.internal.tcnative.SSL.getPeerCertChain, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$700, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$800, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.initCerts и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.util.internal.EmptyArrays.EMPTY_CERTIFICATES, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.peerCerts, io.netty.util.internal.EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.x509PeerCerts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initCerts(byte[][] arg0, int arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.<init>, io.netty.handler.ssl.OpenSslJavaxX509Certificate.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.peerCerts, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.x509PeerCerts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void selectApplicationProtocol() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 89
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$1000, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator.selectedListenerFailureBehavior, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator.protocols, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator.protocol, io.netty.handler.ssl.ApplicationProtocolConfig$Protocol.ordinal и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$2.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String selectApplicationProtocol(java.util.List arg0, io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior arg1, java.lang.String arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 48
        // Строковые константы: "unknown protocol "
        // Вызовы методов: java.util.List.size, java.lang.AssertionError.<init>, java.util.List.contains, java.util.List.get, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior.ACCEPT, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.$assertionsDisabled, io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior.CHOOSE_MY_LAST_PROTOCOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.cert.Certificate[] getPeerCertificates() throws javax.net.ssl.SSLPeerUnverifiedException {
        // Байткод инструкций: 31
        // Строковые константы: "peer not verified"
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$800, javax.net.ssl.SSLPeerUnverifiedException.<init>, [Ljava.security.cert.Certificate;.clone
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.peerCerts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.cert.Certificate[] getLocalCertificates() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$1200, [Ljava.security.cert.Certificate;.clone
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.security.cert.X509Certificate[] getPeerCertificateChain() throws javax.net.ssl.SSLPeerUnverifiedException {
        // Байткод инструкций: 31
        // Строковые константы: "peer not verified"
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$800, javax.net.ssl.SSLPeerUnverifiedException.<init>, [Ljavax.security.cert.X509Certificate;.clone
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.x509PeerCerts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.Principal getPeerPrincipal() throws javax.net.ssl.SSLPeerUnverifiedException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.getPeerCertificates, java.security.cert.X509Certificate.getSubjectX500Principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.Principal getLocalPrincipal() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$1200, java.security.cert.X509Certificate.getIssuerX500Principal
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCipherSuite() {
        // Байткод инструкций: 28
        // Строковые константы: "SSL_NULL_WITH_NULL_NULL"
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.cipher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getProtocol() {
        // Байткод инструкций: 39
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$100, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$200, io.netty.internal.tcnative.SSL.getVersion
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.protocol, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPeerHost() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.getPeerHost
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPeerPort() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.getPeerPort
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPacketBufferSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxEncryptedPacketLength
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getApplicationBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.applicationBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void tryExpandApplicationBufferSize(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.access$1300
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession.applicationBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
