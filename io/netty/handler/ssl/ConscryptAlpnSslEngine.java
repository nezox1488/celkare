package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ConscryptAlpnSslEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class ConscryptAlpnSslEngine extends io.netty.handler.ssl.JdkSslEngine {

    // ========== ПОЛЯ ==========
    private static final boolean USE_BUFFER_ALLOCATOR;

    // ========== МЕТОДЫ ==========

    static io.netty.handler.ssl.ConscryptAlpnSslEngine newClientEngine(javax.net.ssl.SSLEngine arg0, io.netty.buffer.ByteBufAllocator arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine$ClientEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.ConscryptAlpnSslEngine newServerEngine(javax.net.ssl.SSLEngine arg0, io.netty.buffer.ByteBufAllocator arg1, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine$ServerEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ConscryptAlpnSslEngine(javax.net.ssl.SSLEngine arg0, io.netty.buffer.ByteBufAllocator arg1, java.util.List arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.<init>, io.netty.handler.ssl.ConscryptAlpnSslEngine$BufferAllocatorAdapter.<init>, org.conscrypt.Conscrypt.setBufferAllocator, java.util.List.size, java.util.List.toArray
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine.USE_BUFFER_ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int calculateOutNetBufSize(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine.getWrappedEngine, org.conscrypt.Conscrypt.maxSealOverhead, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer[] arg0, java.nio.ByteBuffer[] arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine.getWrappedEngine, org.conscrypt.Conscrypt.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ConscryptAlpnSslEngine(javax.net.ssl.SSLEngine arg0, io.netty.buffer.ByteBufAllocator arg1, java.util.List arg2, io.netty.handler.ssl.ConscryptAlpnSslEngine$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.ConscryptAlpnSslEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
