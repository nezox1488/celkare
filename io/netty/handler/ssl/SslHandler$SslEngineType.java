package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslHandler$SslEngineType.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract enum SslHandler$SslEngineType extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.ssl.SslHandler$SslEngineType TCNATIVE;
    public static final io.netty.handler.ssl.SslHandler$SslEngineType CONSCRYPT;
    public static final io.netty.handler.ssl.SslHandler$SslEngineType JDK;
    final boolean wantsDirectBuffer;
    final io.netty.handler.codec.ByteToMessageDecoder$Cumulator cumulator;
    private static final io.netty.handler.ssl.SslHandler$SslEngineType[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.ssl.SslHandler$SslEngineType[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.ssl.SslHandler$SslEngineType;.clone
        // Доступ к полям: io.netty.handler.ssl.SslHandler$SslEngineType.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslHandler$SslEngineType valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.SslHandler$SslEngineType forEngine(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.handler.ssl.SslHandler$SslEngineType.TCNATIVE, io.netty.handler.ssl.SslHandler$SslEngineType.CONSCRYPT, io.netty.handler.ssl.SslHandler$SslEngineType.JDK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SslHandler$SslEngineType(java.lang.String arg0, int arg1, boolean arg2, io.netty.handler.codec.ByteToMessageDecoder$Cumulator arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler$SslEngineType.wantsDirectBuffer, io.netty.handler.ssl.SslHandler$SslEngineType.cumulator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getPacketBufferSize(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler.access$100, javax.net.ssl.SSLEngine.getSession, javax.net.ssl.SSLSession.getPacketBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    abstract javax.net.ssl.SSLEngineResult unwrap(io.netty.handler.ssl.SslHandler arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3, io.netty.buffer.ByteBuf arg4) throws javax.net.ssl.SSLException;

    abstract int calculateWrapBufferCapacity(io.netty.handler.ssl.SslHandler arg0, int arg1, int arg2);

    abstract int calculatePendingData(io.netty.handler.ssl.SslHandler arg0, int arg1);

    abstract boolean jdkCompatibilityMode(javax.net.ssl.SSLEngine arg0);

    SslHandler$SslEngineType(java.lang.String arg0, int arg1, boolean arg2, io.netty.handler.codec.ByteToMessageDecoder$Cumulator arg3, io.netty.handler.ssl.SslHandler$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.SslHandler$SslEngineType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
