package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/AbstractMessageParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractMessageParser implements org.apache.http.io.HttpMessageParser {

    // ========== ПОЛЯ ==========
    private static final int HEAD_LINE = 0;
    private static final int HEADERS = 1;
    private final org.apache.http.io.SessionInputBuffer sessionBuffer;
    private final org.apache.http.config.MessageConstraints messageConstraints;
    private final java.util.List headerLines;
    protected final org.apache.http.message.LineParser lineParser;
    private int state;
    private org.apache.http.HttpMessage message;

    // ========== МЕТОДЫ ==========

    public AbstractMessageParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.message.LineParser arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "Session input buffer", "HTTP parameters"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.params.HttpParamConfig.getMessageConstraints, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.impl.io.AbstractMessageParser.sessionBuffer, org.apache.http.impl.io.AbstractMessageParser.messageConstraints, org.apache.http.message.BasicLineParser.INSTANCE, org.apache.http.impl.io.AbstractMessageParser.lineParser, org.apache.http.impl.io.AbstractMessageParser.headerLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AbstractMessageParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.message.LineParser arg1, org.apache.http.config.MessageConstraints arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "Session input buffer"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.impl.io.AbstractMessageParser.sessionBuffer, org.apache.http.message.BasicLineParser.INSTANCE, org.apache.http.impl.io.AbstractMessageParser.lineParser, org.apache.http.config.MessageConstraints.DEFAULT, org.apache.http.impl.io.AbstractMessageParser.messageConstraints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.Header[] parseHeaders(org.apache.http.io.SessionInputBuffer arg0, int arg1, int arg2, org.apache.http.message.LineParser arg3) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.http.impl.io.AbstractMessageParser.parseHeaders
        // Доступ к полям: org.apache.http.message.BasicLineParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.Header[] parseHeaders(org.apache.http.io.SessionInputBuffer arg0, int arg1, int arg2, org.apache.http.message.LineParser arg3, java.util.List arg4) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 171
        // Строковые константы: "Session input buffer", "Line parser", "Header line list" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.clear, org.apache.http.io.SessionInputBuffer.readLine, org.apache.http.util.CharArrayBuffer.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract org.apache.http.HttpMessage parseHead(org.apache.http.io.SessionInputBuffer arg0) throws java.io.IOException, org.apache.http.HttpException, org.apache.http.ParseException;

    public org.apache.http.HttpMessage parse() throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 66
        // Строковые константы: "Inconsistent parser state"
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageParser.parseHead, org.apache.http.ParseException.getMessage, org.apache.http.ProtocolException.<init>, org.apache.http.config.MessageConstraints.getMaxHeaderCount, org.apache.http.config.MessageConstraints.getMaxLineLength и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractMessageParser.state, org.apache.http.impl.io.AbstractMessageParser.sessionBuffer, org.apache.http.impl.io.AbstractMessageParser.message, org.apache.http.impl.io.AbstractMessageParser.messageConstraints, org.apache.http.impl.io.AbstractMessageParser.lineParser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
