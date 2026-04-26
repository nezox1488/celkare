package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultHttpResponseParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpResponseParser extends org.apache.http.impl.io.AbstractMessageParser {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.HttpResponseFactory responseFactory;
    private final org.apache.http.util.CharArrayBuffer lineBuf;

    // ========== МЕТОДЫ ==========

    public DefaultHttpResponseParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.message.LineParser arg1, org.apache.http.HttpResponseFactory arg2, org.apache.http.params.HttpParams arg3) {
        // Байткод инструкций: 24
        // Строковые константы: "Response factory"
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageParser.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultHttpResponseParser.log, org.apache.http.impl.conn.DefaultHttpResponseParser.responseFactory, org.apache.http.impl.conn.DefaultHttpResponseParser.lineBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpResponseParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.message.LineParser arg1, org.apache.http.HttpResponseFactory arg2, org.apache.http.config.MessageConstraints arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageParser.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultHttpResponseParser.log, org.apache.http.impl.DefaultHttpResponseFactory.INSTANCE, org.apache.http.impl.conn.DefaultHttpResponseParser.responseFactory, org.apache.http.impl.conn.DefaultHttpResponseParser.lineBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpResponseParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.config.MessageConstraints arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.DefaultHttpResponseParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpResponseParser(org.apache.http.io.SessionInputBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.DefaultHttpResponseParser.<init>
        // Доступ к полям: org.apache.http.config.MessageConstraints.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.HttpResponse parseHead(org.apache.http.io.SessionInputBuffer arg0) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 91
        // Строковые константы: "The target server failed to re...", "The server failed to respond w...", "Garbage in response: "
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.clear, org.apache.http.io.SessionInputBuffer.readLine, org.apache.http.NoHttpResponseException.<init>, org.apache.http.util.CharArrayBuffer.length, org.apache.http.message.ParserCursor.<init> и другие...
        // Доступ к полям: org.apache.http.impl.conn.DefaultHttpResponseParser.lineBuf, org.apache.http.impl.conn.DefaultHttpResponseParser.lineParser, org.apache.http.impl.conn.DefaultHttpResponseParser.log, org.apache.http.impl.conn.DefaultHttpResponseParser.responseFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean reject(org.apache.http.util.CharArrayBuffer arg0, int arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected org.apache.http.HttpMessage parseHead(org.apache.http.io.SessionInputBuffer arg0) throws java.io.IOException, org.apache.http.HttpException, org.apache.http.ParseException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.DefaultHttpResponseParser.parseHead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
