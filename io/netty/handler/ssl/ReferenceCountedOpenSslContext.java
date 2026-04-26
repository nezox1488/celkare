package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ReferenceCountedOpenSslContext extends io.netty.handler.ssl.SslContext implements io.netty.util.ReferenceCounted {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int DEFAULT_BIO_NON_APPLICATION_BUFFER_SIZE;
    private static final java.lang.Integer DH_KEY_LENGTH;
    private static final io.netty.util.ResourceLeakDetector leakDetector;
    protected static final int VERIFY_DEPTH = 10;
    protected long ctx;
    private final java.util.List unmodifiableCiphers;
    private final long sessionCacheSize;
    private final long sessionTimeout;
    private final io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator apn;
    private final int mode;
    private final io.netty.util.ResourceLeakTracker leak;
    private final io.netty.util.AbstractReferenceCounted refCnt;
    final java.security.cert.Certificate[] keyCertChain;
    final io.netty.handler.ssl.ClientAuth clientAuth;
    final java.lang.String[] protocols;
    final boolean enableOcsp;
    final io.netty.handler.ssl.OpenSslEngineMap engineMap;
    final java.util.concurrent.locks.ReadWriteLock ctxLock;
    private volatile int bioNonApplicationBufferSize;
    static final io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator NONE_PROTOCOL_NEGOTIATOR;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslContext(java.lang.Iterable arg0, io.netty.handler.ssl.CipherSuiteFilter arg1, io.netty.handler.ssl.ApplicationProtocolConfig arg2, long arg3, long arg4, int arg5, java.security.cert.Certificate[] arg6, io.netty.handler.ssl.ClientAuth arg7, java.lang.String[] arg8, boolean arg9, boolean arg10, boolean arg11) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.toNegotiator, io.netty.handler.ssl.ReferenceCountedOpenSslContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ReferenceCountedOpenSslContext(java.lang.Iterable arg0, io.netty.handler.ssl.CipherSuiteFilter arg1, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator arg2, long arg3, long arg4, int arg5, java.security.cert.Certificate[] arg6, io.netty.handler.ssl.ClientAuth arg7, java.lang.String[] arg8, boolean arg9, boolean arg10, boolean arg11) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 309
        // Строковые константы: "OCSP is not supported.", "mode most be either SSL.SSL_MO...", "clientAuth" и еще 4
        // Числовые константы: 20480, 300
        // Вызовы методов: io.netty.handler.ssl.SslContext.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslContext$2.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslContext$DefaultOpenSslEngineMap.<init>, java.util.concurrent.locks.ReentrantReadWriteLock.<init>, io.netty.handler.ssl.OpenSsl.ensureAvailability и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.refCnt, io.netty.handler.ssl.ReferenceCountedOpenSslContext.engineMap, io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctxLock, io.netty.handler.ssl.ReferenceCountedOpenSslContext.DEFAULT_BIO_NON_APPLICATION_BUFFER_SIZE, io.netty.handler.ssl.ReferenceCountedOpenSslContext.bioNonApplicationBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int opensslSelectorFailureBehavior(io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior.ordinal, java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext$5.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.util.List cipherSuites() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.unmodifiableCiphers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final long sessionCacheSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.sessionCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long sessionTimeout() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.sessionTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.handler.ssl.ApplicationProtocolNegotiator applicationProtocolNegotiator() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.apn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isClient() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javax.net.ssl.SSLEngine newEngine(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.newEngine0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.handler.ssl.SslHandler newHandler(io.netty.buffer.ByteBufAllocator arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.newEngine0, io.netty.handler.ssl.SslHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.handler.ssl.SslHandler newHandler(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.newEngine0, io.netty.handler.ssl.SslHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javax.net.ssl.SSLEngine newEngine0(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract io.netty.handler.ssl.OpenSslKeyMaterialManager keyMaterialManager();

    public final javax.net.ssl.SSLEngine newEngine(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.newEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final long context() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctxLock, io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final io.netty.handler.ssl.OpenSslSessionStats stats() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.sessionContext, io.netty.handler.ssl.OpenSslSessionContext.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRejectRemoteInitiatedRenegotiation(boolean arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Renegotiation is not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getRejectRemoteInitiatedRenegotiation() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setBioNonApplicationBufferSize(int arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "bioNonApplicationBufferSize"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositiveOrZero
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.bioNonApplicationBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBioNonApplicationBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.bioNonApplicationBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setTicketKeys(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.sessionContext, io.netty.handler.ssl.OpenSslSessionContext.setTicketKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract io.netty.handler.ssl.OpenSslSessionContext sessionContext();

    public final long sslCtxPointer() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctxLock, io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void destroy() {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, io.netty.internal.tcnative.SSLContext.disableOcsp, io.netty.internal.tcnative.SSLContext.free, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctxLock, io.netty.handler.ssl.ReferenceCountedOpenSslContext.ctx, io.netty.handler.ssl.ReferenceCountedOpenSslContext.enableOcsp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static java.security.cert.X509Certificate[] certificates(byte[][] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static javax.net.ssl.X509TrustManager chooseTrustManager(javax.net.ssl.TrustManager[] arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "no X509TrustManager found"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static javax.net.ssl.X509KeyManager chooseX509KeyManager(javax.net.ssl.KeyManager[] arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "no X509KeyManager found"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator toNegotiator(io.netty.handler.ssl.ApplicationProtocolConfig arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "OpenSSL provider does not supp...", " behavior", "OpenSSL provider does not supp..." и еще 1
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolConfig.protocol, io.netty.handler.ssl.ApplicationProtocolConfig$Protocol.ordinal, io.netty.handler.ssl.ApplicationProtocolConfig.selectedListenerFailureBehavior, io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior.ordinal, io.netty.handler.ssl.ApplicationProtocolConfig.selectorFailureBehavior и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.NONE_PROTOCOL_NEGOTIATOR, io.netty.handler.ssl.ReferenceCountedOpenSslContext$5.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol, io.netty.handler.ssl.ReferenceCountedOpenSslContext$5.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior, io.netty.handler.ssl.ReferenceCountedOpenSslContext$5.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean useExtendedTrustManager(javax.net.ssl.X509TrustManager arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean useExtendedKeyManager(javax.net.ssl.X509KeyManager arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.refCnt
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.touch
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.touch
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.release
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.release
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void setKeyMaterial(long arg0, java.security.cert.X509Certificate[] arg1, java.security.PrivateKey arg2, java.lang.String arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 91
        // Строковые константы: "", "failed to set certificate and ..."
        // Вызовы методов: io.netty.handler.ssl.PemX509Certificate.toPEM, io.netty.handler.ssl.PemEncoded.retain, io.netty.handler.ssl.ReferenceCountedOpenSslContext.toBIO, io.netty.internal.tcnative.SSLContext.setCertificateBio, io.netty.internal.tcnative.SSLContext.setCertificateChainBio и другие...
        // Доступ к полям: io.netty.buffer.ByteBufAllocator.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void freeBio(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.internal.tcnative.SSL.freeBIO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long toBIO(java.security.PrivateKey arg0) throws java.lang.Exception {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.toPEM, io.netty.handler.ssl.PemEncoded.retain, io.netty.handler.ssl.ReferenceCountedOpenSslContext.toBIO, io.netty.handler.ssl.PemEncoded.release
        // Доступ к полям: io.netty.buffer.ByteBufAllocator.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long toBIO(java.security.cert.X509Certificate[] arg0) throws java.lang.Exception {
        // Байткод инструкций: 41
        // Строковые константы: "certChain can't be empty"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.handler.ssl.PemX509Certificate.toPEM, io.netty.handler.ssl.PemEncoded.retain, io.netty.handler.ssl.ReferenceCountedOpenSslContext.toBIO, io.netty.handler.ssl.PemEncoded.release
        // Доступ к полям: io.netty.buffer.ByteBufAllocator.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long toBIO(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.ssl.PemEncoded arg1) throws java.lang.Exception {
        // Байткод инструкций: 93
        // Вызовы методов: io.netty.handler.ssl.PemEncoded.content, io.netty.buffer.ByteBuf.isDirect, io.netty.buffer.ByteBuf.retainedSlice, io.netty.handler.ssl.ReferenceCountedOpenSslContext.newBIO, io.netty.handler.ssl.PemEncoded.release и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long newBIO(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 41
        // Строковые константы: "Could not write data to memory..."
        // Вызовы методов: io.netty.internal.tcnative.SSL.newMemBIO, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.ssl.OpenSsl.memoryAddress, io.netty.buffer.ByteBuf.readerIndex, io.netty.internal.tcnative.SSL.bioWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public javax.net.ssl.SSLSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.ResourceLeakTracker access$000(io.netty.handler.ssl.ReferenceCountedOpenSslContext arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.leak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(io.netty.handler.ssl.ReferenceCountedOpenSslContext arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.destroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.internal.logging.InternalLogger access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
