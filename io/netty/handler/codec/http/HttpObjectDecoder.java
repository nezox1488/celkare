package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpObjectDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class HttpObjectDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private static final java.lang.String EMPTY_VALUE = "";
    private final int maxChunkSize;
    private final boolean chunkedSupported;
    protected final boolean validateHeaders;
    private final io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser headerParser;
    private final io.netty.handler.codec.http.HttpObjectDecoder$LineParser lineParser;
    private io.netty.handler.codec.http.HttpMessage message;
    private long chunkSize;
    private long contentLength;
    private volatile boolean resetRequested;
    private java.lang.CharSequence name;
    private java.lang.CharSequence value;
    private io.netty.handler.codec.http.LastHttpContent trailer;
    private io.netty.handler.codec.http.HttpObjectDecoder$State currentState;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected HttpObjectDecoder() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected HttpObjectDecoder(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected HttpObjectDecoder(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected HttpObjectDecoder(int arg0, int arg1, int arg2, boolean arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 82
        // Строковые константы: "maxInitialLineLength must be a...", "maxHeaderSize must be a positi...", "maxChunkSize must be a positiv..."
        // Числовые константы: -9223372036854775808
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.contentLength, io.netty.handler.codec.http.HttpObjectDecoder$State.SKIP_CONTROL_CHARS, io.netty.handler.codec.http.HttpObjectDecoder.currentState, io.netty.handler.codec.http.HttpObjectDecoder.lineParser, io.netty.handler.codec.http.HttpObjectDecoder.headerParser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 444
        // Строковые константы: "Chunked messages not supported"
        // Числовые константы: -1, 2147483647
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.resetNow, io.netty.handler.codec.http.HttpObjectDecoder$State.ordinal, io.netty.handler.codec.http.HttpObjectDecoder.skipControlCharacters, io.netty.handler.codec.http.HttpObjectDecoder$LineParser.parse, io.netty.handler.codec.http.HttpObjectDecoder.splitInitialLine и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.resetRequested, io.netty.handler.codec.http.HttpObjectDecoder$1.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State, io.netty.handler.codec.http.HttpObjectDecoder.currentState, io.netty.handler.codec.http.HttpObjectDecoder$State.READ_INITIAL, io.netty.handler.codec.http.HttpObjectDecoder.lineParser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decodeLast(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 86
        // Строковые константы: "Connection closed before recei..."
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.decodeLast, io.netty.handler.codec.http.HttpObjectDecoder.resetNow, io.netty.handler.codec.http.HttpUtil.isTransferEncodingChunked, io.netty.buffer.ByteBuf.isReadable, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.resetRequested, io.netty.handler.codec.http.HttpObjectDecoder.message, io.netty.handler.codec.http.HttpObjectDecoder.currentState, io.netty.handler.codec.http.HttpObjectDecoder$State.READ_VARIABLE_LENGTH_CONTENT, io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder$State.ordinal, io.netty.handler.codec.http.HttpObjectDecoder.reset, io.netty.handler.codec.ByteToMessageDecoder.userEventTriggered
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder$1.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State, io.netty.handler.codec.http.HttpObjectDecoder.currentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.code, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_ACCEPT, io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.HttpHeaderValues.WEBSOCKET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isSwitchingToNonHttp1Protocol(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.code, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.HttpVersion.text
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.HttpVersion.HTTP_1_0, io.netty.handler.codec.http.HttpVersion.HTTP_1_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.resetRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetNow() {
        // Байткод инструкций: 48
        // Числовые константы: -9223372036854775808
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder$LineParser.reset, io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.reset, io.netty.handler.codec.http.HttpObjectDecoder.isDecodingRequest, io.netty.handler.codec.http.HttpObjectDecoder.isSwitchingToNonHttp1Protocol
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.message, io.netty.handler.codec.http.HttpObjectDecoder.name, io.netty.handler.codec.http.HttpObjectDecoder.value, io.netty.handler.codec.http.HttpObjectDecoder.contentLength, io.netty.handler.codec.http.HttpObjectDecoder.lineParser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http.HttpMessage invalidMessage(io.netty.buffer.ByteBuf arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.http.HttpObjectDecoder.createInvalidMessage, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.http.HttpMessage.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder$State.BAD_MESSAGE, io.netty.handler.codec.http.HttpObjectDecoder.currentState, io.netty.handler.codec.http.HttpObjectDecoder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.HttpContent invalidChunk(io.netty.buffer.ByteBuf arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.http.DefaultLastHttpContent.<init>, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.http.HttpContent.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder$State.BAD_MESSAGE, io.netty.handler.codec.http.HttpObjectDecoder.currentState, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.codec.http.HttpObjectDecoder.message, io.netty.handler.codec.http.HttpObjectDecoder.trailer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean skipControlCharacters(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getUnsignedByte, java.lang.Character.isISOControl, java.lang.Character.isWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.handler.codec.http.HttpObjectDecoder$State readHeaders(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 134
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.parse, io.netty.util.internal.AppendableCharSequence.length, io.netty.util.internal.AppendableCharSequence.charAt, io.netty.util.internal.AppendableCharSequence.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.message, io.netty.handler.codec.http.HttpObjectDecoder.headerParser, io.netty.handler.codec.http.HttpObjectDecoder.name, io.netty.handler.codec.http.HttpObjectDecoder.value, io.netty.handler.codec.http.HttpObjectDecoder$State.SKIP_CONTROL_CHARS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long contentLength() {
        // Байткод инструкций: 15
        // Числовые константы: -9223372036854775808, -1
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.getContentLength
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.contentLength, io.netty.handler.codec.http.HttpObjectDecoder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private io.netty.handler.codec.http.LastHttpContent readTrailingHeaders(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 138
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder$HeaderParser.parse, io.netty.util.internal.AppendableCharSequence.length, io.netty.handler.codec.http.DefaultLastHttpContent.<init>, io.netty.util.internal.AppendableCharSequence.charAt, io.netty.handler.codec.http.LastHttpContent.trailingHeaders и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.headerParser, io.netty.handler.codec.http.HttpObjectDecoder.trailer, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.codec.http.HttpObjectDecoder.validateHeaders, io.netty.handler.codec.http.HttpObjectDecoder.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract boolean isDecodingRequest();

    protected abstract io.netty.handler.codec.http.HttpMessage createMessage(java.lang.String[] arg0) throws java.lang.Exception;

    protected abstract io.netty.handler.codec.http.HttpMessage createInvalidMessage();

    private static int getChunkSize(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.trim, java.lang.String.length, java.lang.String.charAt, java.lang.Character.isWhitespace, java.lang.Character.isISOControl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.String[] splitInitialLine(io.netty.util.internal.AppendableCharSequence arg0) {
        // Байткод инструкций: 54
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.findNonWhitespace, io.netty.handler.codec.http.HttpObjectDecoder.findWhitespace, io.netty.handler.codec.http.HttpObjectDecoder.findEndOfString, io.netty.util.internal.AppendableCharSequence.subStringUnsafe и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void splitHeader(io.netty.util.internal.AppendableCharSequence arg0) {
        // Байткод инструкций: 74
        // Строковые константы: ""
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.length, io.netty.handler.codec.http.HttpObjectDecoder.findNonWhitespace, io.netty.util.internal.AppendableCharSequence.charAt, java.lang.Character.isWhitespace, io.netty.util.internal.AppendableCharSequence.subStringUnsafe и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectDecoder.name, io.netty.handler.codec.http.HttpObjectDecoder.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int findNonWhitespace(io.netty.util.internal.AppendableCharSequence arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.length, io.netty.util.internal.AppendableCharSequence.charAtUnsafe, java.lang.Character.isWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int findWhitespace(io.netty.util.internal.AppendableCharSequence arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.length, io.netty.util.internal.AppendableCharSequence.charAtUnsafe, java.lang.Character.isWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int findEndOfString(io.netty.util.internal.AppendableCharSequence arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.length, io.netty.util.internal.AppendableCharSequence.charAtUnsafe, java.lang.Character.isWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
