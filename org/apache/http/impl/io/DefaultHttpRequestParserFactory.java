package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/DefaultHttpRequestParserFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpRequestParserFactory implements org.apache.http.io.HttpMessageParserFactory {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.io.DefaultHttpRequestParserFactory INSTANCE;
    private final org.apache.http.message.LineParser lineParser;
    private final org.apache.http.HttpRequestFactory requestFactory;

    // ========== МЕТОДЫ ==========

    public DefaultHttpRequestParserFactory(org.apache.http.message.LineParser arg0, org.apache.http.HttpRequestFactory arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.message.BasicLineParser.INSTANCE, org.apache.http.impl.io.DefaultHttpRequestParserFactory.lineParser, org.apache.http.impl.DefaultHttpRequestFactory.INSTANCE, org.apache.http.impl.io.DefaultHttpRequestParserFactory.requestFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequestParserFactory() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpRequestParserFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.io.HttpMessageParser create(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.config.MessageConstraints arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpRequestParser.<init>
        // Доступ к полям: org.apache.http.impl.io.DefaultHttpRequestParserFactory.lineParser, org.apache.http.impl.io.DefaultHttpRequestParserFactory.requestFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
