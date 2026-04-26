package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpClientCodec$Decoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HttpClientCodec$Decoder extends io.netty.handler.codec.http.HttpResponseDecoder {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http.HttpClientCodec this$0;

    // ========== МЕТОДЫ ==========

    HttpClientCodec$Decoder(io.netty.handler.codec.http.HttpClientCodec arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec$Decoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    HttpClientCodec$Decoder(io.netty.handler.codec.http.HttpClientCodec arg0, int arg1, int arg2, int arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec$Decoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.access$100, io.netty.handler.codec.http.HttpClientCodec$Decoder.actualReadableBytes, io.netty.buffer.ByteBuf.readBytes, java.util.List.add, java.util.List.size
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec$Decoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decrement(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.access$400, java.util.concurrent.atomic.AtomicLong.decrementAndGet
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec$Decoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.code, io.netty.handler.codec.http.HttpResponseDecoder.isContentAlwaysEmpty, io.netty.handler.codec.http.HttpClientCodec.access$200, java.util.Queue.poll и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec$Decoder.this$0, io.netty.handler.codec.http.HttpMethod.HEAD, io.netty.handler.codec.http.HttpMethod.CONNECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Строковые константы: "channel gone inactive with ", " missing response(s)"
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseDecoder.channelInactive, io.netty.handler.codec.http.HttpClientCodec.access$300, io.netty.handler.codec.http.HttpClientCodec.access$400, java.util.concurrent.atomic.AtomicLong.get, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpClientCodec$Decoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
