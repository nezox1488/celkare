package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class HttpObjectAggregator$AggregatedFullHttpMessage implements io.netty.handler.codec.http.FullHttpMessage {

    // ========== ПОЛЯ ==========
    protected final io.netty.handler.codec.http.HttpMessage message;
    private final io.netty.buffer.ByteBuf content;
    private io.netty.handler.codec.http.HttpHeaders trailingHeaders;

    // ========== МЕТОДЫ ==========

    HttpObjectAggregator$AggregatedFullHttpMessage(io.netty.handler.codec.http.HttpMessage arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http.HttpHeaders arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.message, io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content, io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.trailingHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpHeaders trailingHeaders() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.trailingHeaders, io.netty.handler.codec.http.EmptyHttpHeaders.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setTrailingHeaders(io.netty.handler.codec.http.HttpHeaders arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.trailingHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpVersion getProtocolVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.protocolVersion
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpVersion protocolVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.protocolVersion
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.setProtocolVersion
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders headers() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.DecoderResult decoderResult() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.decoderResult
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.DecoderResult getDecoderResult() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.decoderResult
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDecoderResult(io.netty.handler.codec.DecoderResult arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.refCnt
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http.FullHttpMessage retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract io.netty.handler.codec.http.FullHttpMessage copy();

    public abstract io.netty.handler.codec.http.FullHttpMessage duplicate();

    public abstract io.netty.handler.codec.http.FullHttpMessage retainedDuplicate();

    public io.netty.handler.codec.http.HttpMessage setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.setProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
