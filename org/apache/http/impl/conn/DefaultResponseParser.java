package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultResponseParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultResponseParser extends org.apache.http.impl.io.AbstractMessageParser {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.HttpResponseFactory responseFactory;
    private final org.apache.http.util.CharArrayBuffer lineBuf;
    private final int maxGarbageLines;

    // ========== МЕТОДЫ ==========

    public DefaultResponseParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.message.LineParser arg1, org.apache.http.HttpResponseFactory arg2, org.apache.http.params.HttpParams arg3) {
        // Байткод инструкций: 29
        // Строковые константы: "Response factory"
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageParser.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultResponseParser.log, org.apache.http.impl.conn.DefaultResponseParser.responseFactory, org.apache.http.impl.conn.DefaultResponseParser.lineBuf, org.apache.http.impl.conn.DefaultResponseParser.maxGarbageLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getMaxGarbageLines(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.connection.max-status-lin..."
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.http.params.HttpParams.getIntParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected org.apache.http.HttpMessage parseHead(org.apache.http.io.SessionInputBuffer arg0) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 89
        // Строковые константы: "The target server failed to re...", "The server failed to respond w...", "Garbage in response: "
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.clear, org.apache.http.io.SessionInputBuffer.readLine, org.apache.http.NoHttpResponseException.<init>, org.apache.http.util.CharArrayBuffer.length, org.apache.http.message.ParserCursor.<init> и другие...
        // Доступ к полям: org.apache.http.impl.conn.DefaultResponseParser.lineBuf, org.apache.http.impl.conn.DefaultResponseParser.lineParser, org.apache.http.impl.conn.DefaultResponseParser.maxGarbageLines, org.apache.http.impl.conn.DefaultResponseParser.log, org.apache.http.impl.conn.DefaultResponseParser.responseFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
