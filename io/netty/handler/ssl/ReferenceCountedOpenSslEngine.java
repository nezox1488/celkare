package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ReferenceCountedOpenSslEngine extends javax.net.ssl.SSLEngine implements io.netty.util.ReferenceCounted, io.netty.handler.ssl.ApplicationProtocolAccessor {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final javax.net.ssl.SSLException BEGIN_HANDSHAKE_ENGINE_CLOSED;
    private static final javax.net.ssl.SSLException HANDSHAKE_ENGINE_CLOSED;
    private static final javax.net.ssl.SSLException RENEGOTIATION_UNSUPPORTED;
    private static final io.netty.util.ResourceLeakDetector leakDetector;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV2 = 0;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV3 = 1;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1 = 2;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_1 = 3;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_2 = 4;
    private static final int[] OPENSSL_OP_NO_PROTOCOLS;
    private static final int DEFAULT_HOSTNAME_VALIDATION_FLAGS = 0;
    static final int MAX_PLAINTEXT_LENGTH;
    private static final int MAX_RECORD_SIZE;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater DESTROYED_UPDATER;
    private static final java.lang.String INVALID_CIPHER = "SSL_NULL_WITH_NULL_NULL";
    private static final javax.net.ssl.SSLEngineResult NEED_UNWRAP_OK;
    private static final javax.net.ssl.SSLEngineResult NEED_UNWRAP_CLOSED;
    private static final javax.net.ssl.SSLEngineResult NEED_WRAP_OK;
    private static final javax.net.ssl.SSLEngineResult NEED_WRAP_CLOSED;
    private static final javax.net.ssl.SSLEngineResult CLOSED_NOT_HANDSHAKING;
    private long ssl;
    private long networkBIO;
    private boolean certificateSet;
    private io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState handshakeState;
    private boolean receivedShutdown;
    private volatile int destroyed;
    private volatile java.lang.String applicationProtocol;
    private final io.netty.util.ResourceLeakTracker leak;
    private final io.netty.util.AbstractReferenceCounted refCnt;
    private volatile io.netty.handler.ssl.ClientAuth clientAuth;
    private volatile long lastAccessed;
    private java.lang.String endPointIdentificationAlgorithm;
    private java.lang.Object algorithmConstraints;
    private java.util.List sniHostNames;
    private volatile java.util.Collection matchers;
    private boolean isInboundDone;
    private boolean outboundClosed;
    final boolean jdkCompatibilityMode;
    private final boolean clientMode;
    private final io.netty.buffer.ByteBufAllocator alloc;
    private final io.netty.handler.ssl.OpenSslEngineMap engineMap;
    private final io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator apn;
    private final io.netty.handler.ssl.ReferenceCountedOpenSslEngine$OpenSslSession session;
    private final java.security.cert.Certificate[] localCerts;
    private final java.nio.ByteBuffer[] singleSrcBuffer;
    private final java.nio.ByteBuffer[] singleDstBuffer;
    private final io.netty.handler.ssl.OpenSslKeyMaterialManager keyMaterialManager;
    private final boolean enableOcsp;
    private int maxWrapOverhead;
    private int maxWrapBufferSize;
    javax.net.ssl.SSLHandshakeException handshakeException;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslEngine(io.netty.handler.ssl.ReferenceCountedOpenSslContext arg0, io.netty.buffer.ByteBufAllocator arg1, java.lang.String arg2, int arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 201
        // Строковые константы: "alloc"
        // Числовые константы: -1
        // Вызовы методов: javax.net.ssl.SSLEngine.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$1.<init>, io.netty.handler.ssl.OpenSsl.ensureAvailability, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.ssl.ReferenceCountedOpenSslContext.applicationProtocolNegotiator и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.refCnt, io.netty.handler.ssl.ClientAuth.NONE, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientAuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOcspResponse(byte[] arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "OCSP stapling is not enabled", "Not a server SSLEngine"
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.internal.tcnative.SSL.setOcspResponse
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.enableOcsp, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientMode, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getOcspResponse() {
        // Байткод инструкций: 37
        // Строковые константы: "OCSP stapling is not enabled", "Not a client SSLEngine"
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.internal.tcnative.SSL.getOcspResponse
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.enableOcsp, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientMode, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.refCnt
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.touch
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.touch
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.release
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.release
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized javax.net.ssl.SSLSession getHandshakeSession() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.ordinal
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$2.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.session
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized long sslPointer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final synchronized void shutdown() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.handler.ssl.OpenSslEngineMap.remove, io.netty.internal.tcnative.SSL.freeSSL, io.netty.internal.tcnative.SSL.clearError
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.DESTROYED_UPDATER, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.engineMap, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.networkBIO, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.outboundClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int writePlaintextData(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 87
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.isDirect, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.bufferAddress, io.netty.internal.tcnative.SSL.writeToSSL и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private io.netty.buffer.ByteBuf writeEncryptedData(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.isDirect, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.bufferAddress, io.netty.internal.tcnative.SSL.bioSetByteBuffer, io.netty.buffer.ByteBufAllocator.directBuffer и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.networkBIO, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int readPlaintextData(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.isDirect, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.bufferAddress, java.nio.ByteBuffer.limit, io.netty.internal.tcnative.SSL.readFromSSL и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final synchronized int maxWrapOverhead() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxWrapOverhead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final synchronized int maxEncryptedPacketLength() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxEncryptedPacketLength0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final int maxEncryptedPacketLength0() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxWrapOverhead, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final int calculateMaxLengthForWrap(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxWrapBufferSize, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxWrapOverhead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final synchronized int sslPending() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.sslPending0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void calculateMaxWrapOverhead() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.internal.tcnative.SSL.getMaxWrapOverhead, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxEncryptedPacketLength0
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxWrapOverhead, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.jdkCompatibilityMode, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxWrapBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int sslPending0() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.internal.tcnative.SSL.sslPending
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.FINISHED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isBytesAvailableEnoughForWrap(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 19
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxWrapOverhead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer[] arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 1425
        // Строковые константы: "srcs is null", "dst is null", "offset: " и еще 38
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.CLOSED_NOT_HANDSHAKING, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.NEED_UNWRAP_CLOSED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.networkBIO, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.alloc, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.outboundClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLEngineResult newResult(javax.net.ssl.SSLEngineResult$HandshakeStatus arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.newResult
        // Доступ к полям: javax.net.ssl.SSLEngineResult$Status.OK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLEngineResult newResult(javax.net.ssl.SSLEngineResult$Status arg0, javax.net.ssl.SSLEngineResult$HandshakeStatus arg1, int arg2, int arg3) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isOutboundDone, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isInboundDone, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.shutdown, javax.net.ssl.SSLEngineResult.<init>
        // Доступ к полям: javax.net.ssl.SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING, javax.net.ssl.SSLEngineResult$Status.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLEngineResult newResultMayFinishHandshake(javax.net.ssl.SSLEngineResult$HandshakeStatus arg0, int arg1, int arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.getHandshakeStatus, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.mayFinishHandshake, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.newResult
        // Доступ к полям: javax.net.ssl.SSLEngineResult$HandshakeStatus.FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLEngineResult newResultMayFinishHandshake(javax.net.ssl.SSLEngineResult$Status arg0, javax.net.ssl.SSLEngineResult$HandshakeStatus arg1, int arg2, int arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.getHandshakeStatus, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.mayFinishHandshake, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.newResult
        // Доступ к полям: javax.net.ssl.SSLEngineResult$HandshakeStatus.FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLException shutdownWithError(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.internal.tcnative.SSL.getLastError, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.shutdownWithError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLException shutdownWithError(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "{} failed: OpenSSL error: {}"
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.isDebugEnabled, io.netty.util.internal.logging.InternalLogger.debug, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.shutdown, javax.net.ssl.SSLException.<init>, javax.net.ssl.SSLHandshakeException.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.logger, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer[] arg0, int arg1, int arg2, java.nio.ByteBuffer[] arg3, int arg4, int arg5) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 721
        // Строковые константы: "srcs", "offset: ", ", length: " и еще 14
        // Числовые константы: 5, 2147483647
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.CLOSED_NOT_HANDSHAKING, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.NEED_WRAP_CLOSED, javax.net.ssl.SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLEngineResult sslReadErrorResult(int arg0, int arg1, int arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 36
        // Строковые константы: "SSL_read"
        // Вызовы методов: io.netty.internal.tcnative.SSL.getErrorString, io.netty.internal.tcnative.SSL.bioLengthNonApplication, javax.net.ssl.SSLHandshakeException.<init>, javax.net.ssl.SSLEngineResult.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.shutdownWithError
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.networkBIO, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeException, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.FINISHED, javax.net.ssl.SSLEngineResult$Status.OK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void closeAll() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.closeOutbound, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.closeInbound
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.receivedShutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rejectRemoteInitiatedRenegotiation() throws javax.net.ssl.SSLHandshakeException {
        // Байткод инструкций: 17
        // Строковые константы: "remote-initiated renegotiation..."
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isDestroyed, io.netty.internal.tcnative.SSL.getHandshakeCount, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.shutdown, javax.net.ssl.SSLHandshakeException.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer[] arg0, java.nio.ByteBuffer[] arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.ByteBuffer[] singleSrcBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleSrcBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void resetSingleSrcBuffer() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleSrcBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.nio.ByteBuffer[] singleDstBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleDstBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void resetSingleDstBuffer() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleDstBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer[] arg1, int arg2, int arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleSrcBuffer, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.unwrap, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.resetSingleSrcBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleSrcBuffer, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.wrap, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.resetSingleSrcBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleSrcBuffer, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleDstBuffer, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.unwrap, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.resetSingleSrcBuffer, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.resetSingleDstBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer arg0, java.nio.ByteBuffer[] arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.singleSrcBuffer, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.unwrap, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.resetSingleSrcBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Runnable getDelegatedTask() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized void closeInbound() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 28
        // Строковые константы: "Inbound closed before receivin..."
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isOutboundDone, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.shutdown, javax.net.ssl.SSLException.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isInboundDone, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.receivedShutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized boolean isInboundDone() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isInboundDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized void closeOutbound() {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isDestroyed, io.netty.internal.tcnative.SSL.getShutdown, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.doSSLShutdown, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.shutdown
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.outboundClosed, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.internal.tcnative.SSL.SSL_SENT_SHUTDOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doSSLShutdown() {
        // Байткод инструкций: 42
        // Строковые константы: "SSL_shutdown failed: OpenSSL e..."
        // Вызовы методов: io.netty.internal.tcnative.SSL.isInInit, io.netty.internal.tcnative.SSL.shutdownSSL, io.netty.internal.tcnative.SSL.getError, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, io.netty.internal.tcnative.SSL.getLastError
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.internal.tcnative.SSL.SSL_ERROR_SYSCALL, io.netty.internal.tcnative.SSL.SSL_ERROR_SSL, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized boolean isOutboundDone() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.internal.tcnative.SSL.bioLengthNonApplication
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.outboundClosed, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.networkBIO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String[] getSupportedCipherSuites() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Set.size, java.util.Set.toArray
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.AVAILABLE_CIPHER_SUITES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String[] getEnabledCipherSuites() {
        // Байткод инструкций: 79
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isDestroyed, io.netty.internal.tcnative.SSL.getCiphers, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.toJavaCipherSuite и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.util.internal.EmptyArrays.EMPTY_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setEnabledCipherSuites(java.lang.String[] arg0) {
        // Байткод инструкций: 144
        // Строковые константы: "cipherSuites", "unsupported cipher suite: ", "empty cipher suites" и еще 2
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.StringBuilder.<init>, io.netty.handler.ssl.CipherSuiteConverter.toOpenSsl, io.netty.handler.ssl.OpenSsl.isCipherSuiteAvailable, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String[] getSupportedProtocols() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Set.size, java.util.Set.toArray
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.SUPPORTED_PROTOCOLS_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String[] getEnabledProtocols() {
        // Байткод инструкций: 102
        // Строковые константы: "SSLv2Hello", "TLSv1", "TLSv1" и еще 8
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isDestroyed, io.netty.internal.tcnative.SSL.getOptions, java.util.List.toArray и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.internal.tcnative.SSL.SSL_OP_NO_TLSv1, io.netty.internal.tcnative.SSL.SSL_OP_NO_TLSv1_1, io.netty.internal.tcnative.SSL.SSL_OP_NO_TLSv1_2, io.netty.internal.tcnative.SSL.SSL_OP_NO_SSLv2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isProtocolEnabled(int arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.SUPPORTED_PROTOCOLS_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setEnabledProtocols(java.lang.String[] arg0) {
        // Байткод инструкций: 229
        // Строковые константы: "Protocol ", " is not supported.", "SSLv2" и еще 5
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Set.contains, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.OPENSSL_OP_NO_PROTOCOLS, io.netty.handler.ssl.OpenSsl.SUPPORTED_PROTOCOLS_SET, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.internal.tcnative.SSL.SSL_OP_NO_SSLv2, io.netty.internal.tcnative.SSL.SSL_OP_NO_SSLv3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javax.net.ssl.SSLSession getSession() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.session
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized void beginHandshake() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.ordinal, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.checkEngineClosed, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.calculateMaxWrapOverhead, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshake, java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$2.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.BEGIN_HANDSHAKE_ENGINE_CLOSED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.STARTED_EXPLICITLY, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.RENEGOTIATION_UNSUPPORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkEngineClosed(javax.net.ssl.SSLException arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isDestroyed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javax.net.ssl.SSLEngineResult$HandshakeStatus pendingStatus(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: javax.net.ssl.SSLEngineResult$HandshakeStatus.NEED_WRAP, javax.net.ssl.SSLEngineResult$HandshakeStatus.NEED_UNWRAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isEmpty(java.lang.Object[] arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isEmpty(byte[] arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javax.net.ssl.SSLEngineResult$HandshakeStatus handshake() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 111
        // Строковые константы: "SSL_do_handshake"
        // Числовые константы: -1
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.checkEngineClosed, io.netty.internal.tcnative.SSL.bioLengthNonApplication, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.shutdown, io.netty.handler.ssl.OpenSslEngineMap.add, java.lang.System.currentTimeMillis и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.FINISHED, javax.net.ssl.SSLEngineResult$HandshakeStatus.FINISHED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HANDSHAKE_ENGINE_CLOSED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLEngineResult$HandshakeStatus mayFinishHandshake(javax.net.ssl.SSLEngineResult$HandshakeStatus arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshake
        // Доступ к полям: javax.net.ssl.SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized javax.net.ssl.SSLEngineResult$HandshakeStatus getHandshakeStatus() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.needPendingStatus, io.netty.internal.tcnative.SSL.bioLengthNonApplication, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.pendingStatus
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.networkBIO, javax.net.ssl.SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLEngineResult$HandshakeStatus getHandshakeStatus(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.needPendingStatus, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.pendingStatus
        // Доступ к полям: javax.net.ssl.SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean needPendingStatus() {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isDestroyed, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isInboundDone, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isOutboundDone
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState.FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String toJavaCipherSuite(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.internal.tcnative.SSL.getVersion, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.toJavaCipherSuitePrefix, io.netty.handler.ssl.CipherSuiteConverter.toJava
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toJavaCipherSuitePrefix(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "TLS", "SSL", "UNKNOWN"
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setUseClientMode(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean getUseClientMode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setNeedClientAuth(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.setClientAuth
        // Доступ к полям: io.netty.handler.ssl.ClientAuth.REQUIRE, io.netty.handler.ssl.ClientAuth.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean getNeedClientAuth() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientAuth, io.netty.handler.ssl.ClientAuth.REQUIRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setWantClientAuth(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.setClientAuth
        // Доступ к полям: io.netty.handler.ssl.ClientAuth.OPTIONAL, io.netty.handler.ssl.ClientAuth.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean getWantClientAuth() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientAuth, io.netty.handler.ssl.ClientAuth.OPTIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized void setVerify(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.internal.tcnative.SSL.setVerify
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setClientAuth(io.netty.handler.ssl.ClientAuth arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: io.netty.handler.ssl.ClientAuth.ordinal, io.netty.internal.tcnative.SSL.setVerify, io.netty.handler.ssl.ClientAuth.toString, java.lang.Error.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientMode, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientAuth, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$2.$SwitchMap$io$netty$handler$ssl$ClientAuth, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setEnableSessionCreation(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean getEnableSessionCreation() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final synchronized javax.net.ssl.SSLParameters getSSLParameters() {
        // Байткод инструкций: 51
        // Вызовы методов: javax.net.ssl.SSLEngine.getSSLParameters, io.netty.util.internal.PlatformDependent.javaVersion, javax.net.ssl.SSLParameters.setEndpointIdentificationAlgorithm, io.netty.handler.ssl.Java7SslParametersUtils.setAlgorithmConstraints, io.netty.handler.ssl.Java8SslUtils.setSniHostNames и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.endPointIdentificationAlgorithm, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.algorithmConstraints, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.sniHostNames, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.internal.tcnative.SSL.SSL_OP_CIPHER_SERVER_PREFERENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized void setSSLParameters(javax.net.ssl.SSLParameters arg0) {
        // Байткод инструкций: 115
        // Строковые константы: "AlgorithmConstraints are not s..."
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, javax.net.ssl.SSLParameters.getAlgorithmConstraints, java.lang.IllegalArgumentException.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isDestroyed, io.netty.handler.ssl.Java8SslUtils.getSniHostNames и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientMode, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.sniHostNames, io.netty.internal.tcnative.SSL.SSL_OP_CIPHER_SERVER_PREFERENCE, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isDestroyed() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.destroyed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final boolean checkSniHostnameMatch(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.Java8SslUtils.checkSniHostnameMatch
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getNegotiatedApplicationProtocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.applicationProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long bufferAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.nio.ByteBuffer.isDirect, java.lang.AssertionError.<init>, io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent.directBufferAddress, io.netty.internal.tcnative.Buffer.address
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static io.netty.util.ResourceLeakTracker access$000(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.leak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isDestroyed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$200(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.ssl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$300(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.lastAccessed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.lang.String access$400(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.toJavaCipherSuite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$500(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.calculateMaxWrapOverhead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState access$602(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$700(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.clientMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$800(java.lang.Object[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$900(byte[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator access$1000(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.apn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$1102(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.applicationProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.cert.Certificate[] access$1200(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.localCerts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$1300() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
