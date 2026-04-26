package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpContentDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class HttpContentDecoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    static final java.lang.String IDENTITY;
    protected io.netty.channel.ChannelHandlerContext ctx;
    private io.netty.channel.embedded.EmbeddedChannel decoder;
    private boolean continueResponse;

    // ========== МЕТОДЫ ==========

    public HttpContentDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpObject arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 218
        // Строковые константы: "Object of class ", " is not a HttpRequest or HttpR..."
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.code, io.netty.util.ReferenceCountUtil.retain, java.util.List.add, io.netty.handler.codec.http.HttpContentDecoder.cleanup и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpContentDecoder.continueResponse, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_ENCODING, io.netty.handler.codec.http.HttpContentDecoder.IDENTITY, io.netty.handler.codec.http.HttpContentDecoder.decoder, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decodeContent(io.netty.handler.codec.http.HttpContent arg0, java.util.List arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.http.HttpContent.content, io.netty.handler.codec.http.HttpContentDecoder.decode, io.netty.handler.codec.http.HttpContentDecoder.finishDecode, io.netty.handler.codec.http.LastHttpContent.trailingHeaders, io.netty.handler.codec.http.HttpHeaders.isEmpty
        // Доступ к полям: io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract io.netty.channel.embedded.EmbeddedChannel newContentDecoder(java.lang.String arg0) throws java.lang.Exception;

    protected java.lang.String getTargetContentEncoding(java.lang.String arg0) throws java.lang.Exception {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.HttpContentDecoder.IDENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpContentDecoder.cleanupSafely, io.netty.handler.codec.MessageToMessageDecoder.handlerRemoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpContentDecoder.cleanupSafely, io.netty.handler.codec.MessageToMessageDecoder.channelInactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.handlerAdded
        // Доступ к полям: io.netty.handler.codec.http.HttpContentDecoder.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanup() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finishAndReleaseAll
        // Доступ к полям: io.netty.handler.codec.http.HttpContentDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanupSafely(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.HttpContentDecoder.cleanup, io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decode(io.netty.buffer.ByteBuf arg0, java.util.List arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.ByteBuf.retain, io.netty.channel.embedded.EmbeddedChannel.writeInbound, io.netty.handler.codec.http.HttpContentDecoder.fetchDecoderOutput
        // Доступ к полям: io.netty.handler.codec.http.HttpContentDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishDecode(java.util.List arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finish, io.netty.handler.codec.http.HttpContentDecoder.fetchDecoderOutput
        // Доступ к полям: io.netty.handler.codec.http.HttpContentDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchDecoderOutput(java.util.List arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.readInbound, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.release, io.netty.handler.codec.http.DefaultHttpContent.<init>, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.http.HttpContentDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpContentDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
