package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/DefaultFullHttpRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultFullHttpRequest extends io.netty.handler.codec.http.DefaultHttpRequest implements io.netty.handler.codec.http.FullHttpRequest {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf content;
    private final io.netty.handler.codec.http.HttpHeaders trailingHeader;
    private int hash;

    // ========== МЕТОДЫ ==========

    public DefaultFullHttpRequest(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpMethod arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.handler.codec.http.DefaultFullHttpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultFullHttpRequest(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpMethod arg1, java.lang.String arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultFullHttpRequest(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpMethod arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.handler.codec.http.DefaultFullHttpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultFullHttpRequest(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpMethod arg1, java.lang.String arg2, io.netty.buffer.ByteBuf arg3, boolean arg4) {
        // Байткод инструкций: 19
        // Строковые константы: "content"
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.DefaultHttpHeaders.<init>
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content, io.netty.handler.codec.http.DefaultFullHttpRequest.trailingHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultFullHttpRequest(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpMethod arg1, java.lang.String arg2, io.netty.buffer.ByteBuf arg3, io.netty.handler.codec.http.HttpHeaders arg4, io.netty.handler.codec.http.HttpHeaders arg5) {
        // Байткод инструкций: 19
        // Строковые константы: "content", "trailingHeader"
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content, io.netty.handler.codec.http.DefaultFullHttpRequest.trailingHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpHeaders trailingHeaders() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.trailingHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.refCnt
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http.FullHttpRequest retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http.FullHttpRequest setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.setProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest setMethod(io.netty.handler.codec.http.HttpMethod arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.setMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest setUri(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.setUri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest copy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.content, io.netty.buffer.ByteBuf.copy, io.netty.handler.codec.http.DefaultFullHttpRequest.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest duplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.content, io.netty.buffer.ByteBuf.duplicate, io.netty.handler.codec.http.DefaultFullHttpRequest.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest retainedDuplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.content, io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.codec.http.DefaultFullHttpRequest.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpRequest replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.protocolVersion, io.netty.handler.codec.http.DefaultFullHttpRequest.method, io.netty.handler.codec.http.DefaultFullHttpRequest.uri, io.netty.handler.codec.http.DefaultFullHttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.content, io.netty.buffer.ByteBuf.refCnt, io.netty.buffer.ByteBuf.hashCode, io.netty.handler.codec.http.DefaultFullHttpRequest.trailingHeaders, java.lang.Object.hashCode
        // Доступ к полям: io.netty.handler.codec.http.DefaultFullHttpRequest.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.equals, io.netty.handler.codec.http.DefaultFullHttpRequest.content, io.netty.buffer.ByteBuf.equals, io.netty.handler.codec.http.DefaultFullHttpRequest.trailingHeaders, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.handler.codec.http.HttpMessageUtil.appendFullRequest, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpRequest setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.setProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpRequest setUri(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.setUri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpRequest setMethod(io.netty.handler.codec.http.HttpMethod arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.setMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpMessage setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.setProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.FullHttpMessage copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
