package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/DefaultLastHttpContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultLastHttpContent extends io.netty.handler.codec.http.DefaultHttpContent implements io.netty.handler.codec.http.LastHttpContent {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http.HttpHeaders trailingHeaders;
    private final boolean validateHeaders;

    // ========== МЕТОДЫ ==========

    public DefaultLastHttpContent() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.handler.codec.http.DefaultLastHttpContent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultLastHttpContent(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultLastHttpContent(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpContent.<init>, io.netty.handler.codec.http.DefaultLastHttpContent$TrailingHttpHeaders.<init>
        // Доступ к полям: io.netty.handler.codec.http.DefaultLastHttpContent.trailingHeaders, io.netty.handler.codec.http.DefaultLastHttpContent.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.LastHttpContent copy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.content, io.netty.buffer.ByteBuf.copy, io.netty.handler.codec.http.DefaultLastHttpContent.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent duplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.content, io.netty.buffer.ByteBuf.duplicate, io.netty.handler.codec.http.DefaultLastHttpContent.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retainedDuplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.content, io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.codec.http.DefaultLastHttpContent.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.<init>, io.netty.handler.codec.http.DefaultLastHttpContent.trailingHeaders, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.DefaultLastHttpContent.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent touch() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.LastHttpContent touch(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders trailingHeaders() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultLastHttpContent.trailingHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpContent.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.http.DefaultLastHttpContent.appendHeaders, java.lang.StringBuilder.length
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendHeaders(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 35
        // Строковые константы: ": "
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.trailingHeaders, io.netty.handler.codec.http.HttpHeaders.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpContent touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultLastHttpContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
