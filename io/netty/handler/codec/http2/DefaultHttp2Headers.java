package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2Headers.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2Headers extends io.netty.handler.codec.DefaultHeaders implements io.netty.handler.codec.http2.Http2Headers {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.ByteProcessor HTTP2_NAME_VALIDATOR_PROCESSOR;
    static final io.netty.handler.codec.DefaultHeaders$NameValidator HTTP2_NAME_VALIDATOR;
    private io.netty.handler.codec.DefaultHeaders$HeaderEntry firstNonPseudo;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2Headers() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2Headers(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.<init>
        // Доступ к полям: io.netty.util.AsciiString.CASE_SENSITIVE_HASHER, io.netty.handler.codec.CharSequenceValueConverter.INSTANCE, io.netty.handler.codec.http2.DefaultHttp2Headers.HTTP2_NAME_VALIDATOR, io.netty.handler.codec.DefaultHeaders$NameValidator.NOT_NULL, io.netty.handler.codec.http2.DefaultHttp2Headers.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2Headers(boolean arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.<init>
        // Доступ к полям: io.netty.util.AsciiString.CASE_SENSITIVE_HASHER, io.netty.handler.codec.CharSequenceValueConverter.INSTANCE, io.netty.handler.codec.http2.DefaultHttp2Headers.HTTP2_NAME_VALIDATOR, io.netty.handler.codec.DefaultHeaders$NameValidator.NOT_NULL, io.netty.handler.codec.http2.DefaultHttp2Headers.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Headers clear() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.clear
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Headers.head, io.netty.handler.codec.http2.DefaultHttp2Headers.firstNonPseudo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.equals
        // Доступ к полям: io.netty.util.AsciiString.CASE_SENSITIVE_HASHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.hashCode
        // Доступ к полям: io.netty.util.AsciiString.CASE_SENSITIVE_HASHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http2.Http2Headers method(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.set
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers scheme(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.set
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.SCHEME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers authority(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.set
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.AUTHORITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers path(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.set
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers status(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.set
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence method() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence scheme() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.SCHEME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence authority() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.AUTHORITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence path() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence status() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.value, io.netty.handler.codec.http2.DefaultHttp2Headers.get
        // Доступ к полям: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.contains
        // Доступ к полям: io.netty.util.AsciiString.CASE_INSENSITIVE_HASHER, io.netty.util.AsciiString.CASE_SENSITIVE_HASHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final io.netty.handler.codec.DefaultHeaders$HeaderEntry newHeaderEntry(int arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, io.netty.handler.codec.DefaultHeaders$HeaderEntry arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers$Http2HeaderEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.DefaultHeaders$HeaderEntry newHeaderEntry(int arg0, java.lang.Object arg1, java.lang.Object arg2, io.netty.handler.codec.DefaultHeaders$HeaderEntry arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.newHeaderEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers clear() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2Headers.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator valueIterator(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.valueIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.ByteProcessor access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Headers.HTTP2_NAME_VALIDATOR_PROCESSOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.DefaultHeaders$HeaderEntry access$100(io.netty.handler.codec.http2.DefaultHttp2Headers arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Headers.firstNonPseudo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.DefaultHeaders$HeaderEntry access$200(io.netty.handler.codec.http2.DefaultHttp2Headers arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Headers.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.DefaultHeaders$HeaderEntry access$300(io.netty.handler.codec.http2.DefaultHttp2Headers arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Headers.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.DefaultHeaders$HeaderEntry access$400(io.netty.handler.codec.http2.DefaultHttp2Headers arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Headers.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.DefaultHeaders$HeaderEntry access$102(io.netty.handler.codec.http2.DefaultHttp2Headers arg0, io.netty.handler.codec.DefaultHeaders$HeaderEntry arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2Headers.firstNonPseudo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
