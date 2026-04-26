package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/QueryStringEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class QueryStringEncoder {

    // ========== ПОЛЯ ==========
    private final java.lang.String charsetName;
    private final java.lang.StringBuilder uriBuilder;
    private boolean hasParams;

    // ========== МЕТОДЫ ==========

    public QueryStringEncoder(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.QueryStringEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QueryStringEncoder(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.nio.charset.Charset.name
        // Доступ к полям: io.netty.handler.codec.http.QueryStringEncoder.uriBuilder, io.netty.handler.codec.http.QueryStringEncoder.charsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addParam(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "name"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.StringBuilder.append, io.netty.handler.codec.http.QueryStringEncoder.appendComponent
        // Доступ к полям: io.netty.handler.codec.http.QueryStringEncoder.hasParams, io.netty.handler.codec.http.QueryStringEncoder.uriBuilder, io.netty.handler.codec.http.QueryStringEncoder.charsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.URI toUri() throws java.net.URISyntaxException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.QueryStringEncoder.toString, java.net.URI.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http.QueryStringEncoder.uriBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void appendComponent(java.lang.String arg0, java.lang.String arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "%20", "%20"
        // Вызовы методов: java.net.URLEncoder.encode, java.nio.charset.UnsupportedCharsetException.<init>, java.lang.String.indexOf, java.lang.StringBuilder.append, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
