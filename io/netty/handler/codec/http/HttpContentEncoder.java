package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpContentEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class HttpContentEncoder extends io.netty.handler.codec.MessageToMessageCodec {

    // ========== ПОЛЯ ==========
    private static final java.lang.CharSequence ZERO_LENGTH_HEAD;
    private static final java.lang.CharSequence ZERO_LENGTH_CONNECT;
    private static final int CONTINUE_CODE;
    private final java.util.Queue acceptEncodingQueue;
    private io.netty.channel.embedded.EmbeddedChannel encoder;
    private io.netty.handler.codec.http.HttpContentEncoder$State state;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public HttpContentEncoder() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.MessageToMessageCodec.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpContentEncoder.acceptEncodingQueue, io.netty.handler.codec.http.HttpContentEncoder$State.AWAIT_HEADERS, io.netty.handler.codec.http.HttpContentEncoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpRequest arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.HttpRequest.method, java.util.Queue.add, io.netty.util.ReferenceCountUtil.retain
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.ACCEPT_ENCODING, io.netty.handler.codec.http.HttpContentDecoder.IDENTITY, io.netty.handler.codec.http.HttpMethod.HEAD, io.netty.handler.codec.http.HttpContentEncoder.ZERO_LENGTH_HEAD, io.netty.handler.codec.http.HttpMethod.CONNECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpObject arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 214
        // Строковые константы: "cannot send more responses tha..."
        // Вызовы методов: io.netty.handler.codec.http.HttpContentEncoder$State.ordinal, io.netty.handler.codec.http.HttpContentEncoder.ensureHeaders, java.lang.AssertionError.<init>, io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.code и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpContentEncoder$1.$SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State, io.netty.handler.codec.http.HttpContentEncoder.state, io.netty.handler.codec.http.HttpContentEncoder.$assertionsDisabled, io.netty.handler.codec.http.HttpContentEncoder.encoder, io.netty.handler.codec.http.HttpContentEncoder.CONTINUE_CODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeFullResponse(io.netty.handler.codec.http.HttpResponse arg0, io.netty.handler.codec.http.HttpContent arg1, java.util.List arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.List.size, io.netty.handler.codec.http.HttpContentEncoder.encodeContent, io.netty.handler.codec.http.HttpUtil.isContentLengthSet, java.util.List.get, io.netty.handler.codec.http.HttpContent.content и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING, io.netty.handler.codec.http.HttpHeaderValues.CHUNKED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isPassthru(io.netty.handler.codec.http.HttpVersion arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 29
        // Доступ к полям: io.netty.handler.codec.http.HttpContentEncoder.ZERO_LENGTH_HEAD, io.netty.handler.codec.http.HttpContentEncoder.ZERO_LENGTH_CONNECT, io.netty.handler.codec.http.HttpVersion.HTTP_1_0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void ensureHeaders(io.netty.handler.codec.http.HttpObject arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "unexpected message type: ", " (expected: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void ensureContent(io.netty.handler.codec.http.HttpObject arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "unexpected message type: ", " (expected: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean encodeContent(io.netty.handler.codec.http.HttpContent arg0, java.util.List arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.handler.codec.http.HttpContent.content, io.netty.handler.codec.http.HttpContentEncoder.encode, io.netty.handler.codec.http.HttpContentEncoder.finishEncode, io.netty.handler.codec.http.LastHttpContent.trailingHeaders, io.netty.handler.codec.http.HttpHeaders.isEmpty
        // Доступ к полям: io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract io.netty.handler.codec.http.HttpContentEncoder$Result beginEncode(io.netty.handler.codec.http.HttpResponse arg0, java.lang.String arg1) throws java.lang.Exception;

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpContentEncoder.cleanupSafely, io.netty.handler.codec.MessageToMessageCodec.handlerRemoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpContentEncoder.cleanupSafely, io.netty.handler.codec.MessageToMessageCodec.channelInactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanup() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finishAndReleaseAll
        // Доступ к полям: io.netty.handler.codec.http.HttpContentEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanupSafely(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.HttpContentEncoder.cleanup, io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encode(io.netty.buffer.ByteBuf arg0, java.util.List arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.ByteBuf.retain, io.netty.channel.embedded.EmbeddedChannel.writeOutbound, io.netty.handler.codec.http.HttpContentEncoder.fetchEncoderOutput
        // Доступ к полям: io.netty.handler.codec.http.HttpContentEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishEncode(java.util.List arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finish, io.netty.handler.codec.http.HttpContentEncoder.fetchEncoderOutput
        // Доступ к полям: io.netty.handler.codec.http.HttpContentEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchEncoderOutput(java.util.List arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.readOutbound, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.release, io.netty.handler.codec.http.DefaultHttpContent.<init>, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.http.HttpContentEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpContentEncoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpContentEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
