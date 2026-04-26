package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslHandler$SslEngineType$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final enum SslHandler$SslEngineType$1 extends io.netty.handler.ssl.SslHandler$SslEngineType {

    // ========== МЕТОДЫ ==========

    SslHandler$SslEngineType$1(java.lang.String arg0, int arg1, boolean arg2, io.netty.handler.codec.ByteToMessageDecoder$Cumulator arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslHandler$SslEngineType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javax.net.ssl.SSLEngineResult unwrap(io.netty.handler.ssl.SslHandler arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3, io.netty.buffer.ByteBuf arg4) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 75
        // Вызовы методов: io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.writerIndex, io.netty.handler.ssl.SslHandler.access$100, io.netty.handler.ssl.SslHandler.access$200, io.netty.buffer.ByteBuf.writableBytes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getPacketBufferSize(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler.access$100, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.maxEncryptedPacketLength0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int calculateWrapBufferCapacity(io.netty.handler.ssl.SslHandler arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.SslHandler.access$100, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.calculateMaxLengthForWrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int calculatePendingData(io.netty.handler.ssl.SslHandler arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.ssl.SslHandler.access$100, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.sslPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean jdkCompatibilityMode(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.jdkCompatibilityMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
