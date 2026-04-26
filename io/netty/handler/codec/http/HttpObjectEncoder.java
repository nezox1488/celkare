package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpObjectEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class HttpObjectEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    static final int CRLF_SHORT = 3338;
    private static final int ZERO_CRLF_MEDIUM = 3149066;
    private static final byte[] ZERO_CRLF_CRLF;
    private static final io.netty.buffer.ByteBuf CRLF_BUF;
    private static final io.netty.buffer.ByteBuf ZERO_CRLF_CRLF_BUF;
    private static final float HEADERS_WEIGHT_NEW = 0.2;
    private static final float HEADERS_WEIGHT_HISTORICAL = 0.8;
    private static final float TRAILERS_WEIGHT_NEW = 0.2;
    private static final float TRAILERS_WEIGHT_HISTORICAL = 0.8;
    private static final int ST_INIT = 0;
    private static final int ST_CONTENT_NON_CHUNK = 1;
    private static final int ST_CONTENT_CHUNK = 2;
    private static final int ST_CONTENT_ALWAYS_EMPTY = 3;
    private int state;
    private float headersEncodedSizeAccumulator;
    private float trailersEncodedSizeAccumulator;

    // ========== МЕТОДЫ ==========

    public HttpObjectEncoder() {
        // Байткод инструкций: 12
        // Числовые константы: 256.0, 256.0
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectEncoder.state, io.netty.handler.codec.http.HttpObjectEncoder.headersEncodedSizeAccumulator, io.netty.handler.codec.http.HttpObjectEncoder.trailersEncodedSizeAccumulator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 234
        // Строковые константы: "unexpected message type: ", "unexpected message type: "
        // Числовые константы: 0.2, 0.8
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectEncoder.state, io.netty.handler.codec.http.HttpObjectEncoder.headersEncodedSizeAccumulator, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encodeHeaders(io.netty.handler.codec.http.HttpHeaders arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http.HttpHeaders.iteratorCharSequence, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeChunkedContent(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, long arg2, java.util.List arg3) {
        // Байткод инструкций: 106
        // Числовые константы: 3149066, 0.2, 0.8
        // Вызовы методов: java.lang.Long.toHexString, io.netty.channel.ChannelHandlerContext.alloc, java.lang.String.length, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.writeCharSequence и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.http.HttpObjectEncoder.CRLF_BUF, io.netty.handler.codec.http.HttpObjectEncoder.ZERO_CRLF_CRLF_BUF, io.netty.handler.codec.http.HttpObjectEncoder.trailersEncodedSizeAccumulator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void sanitizeHeadersBeforeEncode(io.netty.handler.codec.http.HttpMessage arg0, boolean arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object encodeAndRetain(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "unexpected message type: "
        // Вызовы методов: io.netty.buffer.ByteBuf.retain, io.netty.handler.codec.http.HttpContent.content, io.netty.channel.FileRegion.retain, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long contentLength(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "unexpected message type: "
        // Вызовы методов: io.netty.handler.codec.http.HttpContent.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.FileRegion.count, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int padSizeForAccumulation(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static void encodeAscii(java.lang.String arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeCharSequence
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void encodeInitialLine(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.http.HttpMessage arg1) throws java.lang.Exception;

}
