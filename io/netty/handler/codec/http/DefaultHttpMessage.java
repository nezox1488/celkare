package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/DefaultHttpMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class DefaultHttpMessage extends io.netty.handler.codec.http.DefaultHttpObject implements io.netty.handler.codec.http.HttpMessage {

    // ========== ПОЛЯ ==========
    private static final int HASH_CODE_PRIME = 31;
    private io.netty.handler.codec.http.HttpVersion version;
    private final io.netty.handler.codec.http.HttpHeaders headers;

    // ========== МЕТОДЫ ==========

    protected DefaultHttpMessage(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DefaultHttpMessage(io.netty.handler.codec.http.HttpVersion arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders.<init>, io.netty.handler.codec.http.DefaultHttpHeaders.<init>, io.netty.handler.codec.http.DefaultHttpMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DefaultHttpMessage(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpHeaders arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "version", "headers"
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpObject.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpMessage.version, io.netty.handler.codec.http.DefaultHttpMessage.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpHeaders headers() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpMessage.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpVersion getProtocolVersion() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpMessage.protocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpVersion protocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpMessage.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.hashCode, io.netty.handler.codec.http.HttpVersion.hashCode, io.netty.handler.codec.http.DefaultHttpObject.hashCode
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpMessage.headers, io.netty.handler.codec.http.DefaultHttpMessage.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpMessage.headers, java.lang.Object.equals, io.netty.handler.codec.http.DefaultHttpMessage.protocolVersion, io.netty.handler.codec.http.HttpVersion.equals, io.netty.handler.codec.http.DefaultHttpObject.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http.HttpMessage setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "version"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpMessage.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
