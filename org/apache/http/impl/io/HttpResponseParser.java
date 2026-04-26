package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/HttpResponseParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpResponseParser extends org.apache.http.impl.io.AbstractMessageParser {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpResponseFactory responseFactory;
    private final org.apache.http.util.CharArrayBuffer lineBuf;

    // ========== МЕТОДЫ ==========

    public HttpResponseParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.message.LineParser arg1, org.apache.http.HttpResponseFactory arg2, org.apache.http.params.HttpParams arg3) {
        // Байткод инструкций: 18
        // Строковые константы: "Response factory"
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageParser.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.io.HttpResponseParser.responseFactory, org.apache.http.impl.io.HttpResponseParser.lineBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.HttpMessage parseHead(org.apache.http.io.SessionInputBuffer arg0) throws java.io.IOException, org.apache.http.HttpException, org.apache.http.ParseException {
        // Байткод инструкций: 38
        // Строковые константы: "The target server failed to re..."
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.clear, org.apache.http.io.SessionInputBuffer.readLine, org.apache.http.NoHttpResponseException.<init>, org.apache.http.util.CharArrayBuffer.length, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.impl.io.HttpResponseParser.lineBuf, org.apache.http.impl.io.HttpResponseParser.lineParser, org.apache.http.impl.io.HttpResponseParser.responseFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
