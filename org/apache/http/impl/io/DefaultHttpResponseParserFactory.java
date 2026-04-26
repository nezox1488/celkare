package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/DefaultHttpResponseParserFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpResponseParserFactory implements org.apache.http.io.HttpMessageParserFactory {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.io.DefaultHttpResponseParserFactory INSTANCE;
    private final org.apache.http.message.LineParser lineParser;
    private final org.apache.http.HttpResponseFactory responseFactory;

    // ========== МЕТОДЫ ==========

    public DefaultHttpResponseParserFactory(org.apache.http.message.LineParser arg0, org.apache.http.HttpResponseFactory arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.message.BasicLineParser.INSTANCE, org.apache.http.impl.io.DefaultHttpResponseParserFactory.lineParser, org.apache.http.impl.DefaultHttpResponseFactory.INSTANCE, org.apache.http.impl.io.DefaultHttpResponseParserFactory.responseFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpResponseParserFactory() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpResponseParserFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.io.HttpMessageParser create(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.config.MessageConstraints arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpResponseParser.<init>
        // Доступ к полям: org.apache.http.impl.io.DefaultHttpResponseParserFactory.lineParser, org.apache.http.impl.io.DefaultHttpResponseParserFactory.responseFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
