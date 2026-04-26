package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/DefaultHttpRequestParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpRequestParser extends org.apache.http.impl.io.AbstractMessageParser {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpRequestFactory requestFactory;
    private final org.apache.http.util.CharArrayBuffer lineBuf;

    // ========== МЕТОДЫ ==========

    public DefaultHttpRequestParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.message.LineParser arg1, org.apache.http.HttpRequestFactory arg2, org.apache.http.params.HttpParams arg3) {
        // Байткод инструкций: 18
        // Строковые константы: "Request factory"
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageParser.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.io.DefaultHttpRequestParser.requestFactory, org.apache.http.impl.io.DefaultHttpRequestParser.lineBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequestParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.message.LineParser arg1, org.apache.http.HttpRequestFactory arg2, org.apache.http.config.MessageConstraints arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageParser.<init>, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.DefaultHttpRequestFactory.INSTANCE, org.apache.http.impl.io.DefaultHttpRequestParser.requestFactory, org.apache.http.impl.io.DefaultHttpRequestParser.lineBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequestParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.config.MessageConstraints arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpRequestParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequestParser(org.apache.http.io.SessionInputBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpRequestParser.<init>
        // Доступ к полям: org.apache.http.config.MessageConstraints.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.HttpRequest parseHead(org.apache.http.io.SessionInputBuffer arg0) throws java.io.IOException, org.apache.http.HttpException, org.apache.http.ParseException {
        // Байткод инструкций: 37
        // Строковые константы: "Client closed connection"
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.clear, org.apache.http.io.SessionInputBuffer.readLine, org.apache.http.ConnectionClosedException.<init>, org.apache.http.util.CharArrayBuffer.length, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.impl.io.DefaultHttpRequestParser.lineBuf, org.apache.http.impl.io.DefaultHttpRequestParser.lineParser, org.apache.http.impl.io.DefaultHttpRequestParser.requestFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.HttpMessage parseHead(org.apache.http.io.SessionInputBuffer arg0) throws java.io.IOException, org.apache.http.HttpException, org.apache.http.ParseException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.io.DefaultHttpRequestParser.parseHead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
