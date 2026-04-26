package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SslUtils {

    // ========== ПОЛЯ ==========
    static final java.lang.String PROTOCOL_SSL_V2_HELLO = "SSLv2Hello";
    static final java.lang.String PROTOCOL_SSL_V2 = "SSLv2";
    static final java.lang.String PROTOCOL_SSL_V3 = "SSLv3";
    static final java.lang.String PROTOCOL_TLS_V1 = "TLSv1";
    static final java.lang.String PROTOCOL_TLS_V1_1 = "TLSv1.1";
    static final java.lang.String PROTOCOL_TLS_V1_2 = "TLSv1.2";
    static final int SSL_CONTENT_TYPE_CHANGE_CIPHER_SPEC = 20;
    static final int SSL_CONTENT_TYPE_ALERT = 21;
    static final int SSL_CONTENT_TYPE_HANDSHAKE = 22;
    static final int SSL_CONTENT_TYPE_APPLICATION_DATA = 23;
    static final int SSL_CONTENT_TYPE_EXTENSION_HEARTBEAT = 24;
    static final int SSL_RECORD_HEADER_LENGTH = 5;
    static final int NOT_ENOUGH_DATA = -1;
    static final int NOT_ENCRYPTED = -2;
    static final java.lang.String[] DEFAULT_CIPHER_SUITES;

    // ========== МЕТОДЫ ==========

    static void addIfSupported(java.util.Set arg0, java.util.List arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Set.contains, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void useFallbackCiphersIfDefaultIsEmpty(java.util.List arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "SSL_", "_RC4_"
        // Вызовы методов: java.util.List.isEmpty, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void useFallbackCiphersIfDefaultIsEmpty(java.util.List arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, io.netty.handler.ssl.SslUtils.useFallbackCiphersIfDefaultIsEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javax.net.ssl.SSLHandshakeException toSSLHandshakeException(java.lang.Throwable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Throwable.getMessage, javax.net.ssl.SSLHandshakeException.<init>, javax.net.ssl.SSLHandshakeException.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getEncryptedPacketLength(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 104
        // Вызовы методов: io.netty.buffer.ByteBuf.getUnsignedByte, io.netty.handler.ssl.SslUtils.unsignedShortBE, io.netty.handler.ssl.SslUtils.shortBE и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int unsignedShortBE(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.getUnsignedShort, io.netty.buffer.ByteBuf.getUnsignedShortLE
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short shortBE(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.getShort, io.netty.buffer.ByteBuf.getShortLE
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short unsignedByte(byte arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int unsignedShortBE(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.ssl.SslUtils.shortBE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short shortBE(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.order, java.nio.ByteBuffer.getShort, io.netty.buffer.ByteBufUtil.swapShort
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getEncryptedPacketLength(java.nio.ByteBuffer[] arg0, int arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.nio.ByteBuffer.remaining, io.netty.handler.ssl.SslUtils.getEncryptedPacketLength, java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getEncryptedPacketLength(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 111
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.get, io.netty.handler.ssl.SslUtils.unsignedByte, io.netty.handler.ssl.SslUtils.unsignedShortBE, io.netty.handler.ssl.SslUtils.shortBE и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void handleHandshakeFailure(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1, boolean arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.flush, io.netty.handler.ssl.SslHandshakeCompletionEvent.<init>, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered, io.netty.channel.ChannelHandlerContext.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void zeroout(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadOnly, io.netty.buffer.ByteBuf.capacity, io.netty.buffer.ByteBuf.setZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void zerooutAndRelease(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslUtils.zeroout, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.buffer.ByteBuf toBase64(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.base64.Base64.encode, io.netty.buffer.ByteBuf.writerIndex
        // Доступ к полям: io.netty.handler.codec.base64.Base64Dialect.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SslUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
