package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicLineParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicLineParser implements org.apache.http.message.LineParser {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.message.BasicLineParser DEFAULT;
    public static final org.apache.http.message.BasicLineParser INSTANCE;
    protected final org.apache.http.ProtocolVersion protocol;

    // ========== МЕТОДЫ ==========

    public BasicLineParser(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.HttpVersion.HTTP_1_1, org.apache.http.message.BasicLineParser.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicLineParser() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.message.BasicLineParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.ProtocolVersion parseProtocolVersion(java.lang.String arg0, org.apache.http.message.LineParser arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 31
        // Строковые константы: "Value"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.message.BasicLineParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.ProtocolVersion parseProtocolVersion(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 220
        // Строковые константы: "Char array buffer", "Parser cursor", "Not a valid protocol version: " и еще 4
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.ProtocolVersion.getProtocol, java.lang.String.length, org.apache.http.message.ParserCursor.getPos, org.apache.http.message.ParserCursor.getUpperBound и другие...
        // Доступ к полям: org.apache.http.message.BasicLineParser.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.ProtocolVersion createProtocolVersion(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.ProtocolVersion.forVersion
        // Доступ к полям: org.apache.http.message.BasicLineParser.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasProtocolVersion(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) {
        // Байткод инструкций: 110
        // Строковые константы: "Char array buffer", "Parser cursor"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.ParserCursor.getPos, org.apache.http.ProtocolVersion.getProtocol, java.lang.String.length, org.apache.http.util.CharArrayBuffer.length и другие...
        // Доступ к полям: org.apache.http.message.BasicLineParser.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.http.RequestLine parseRequestLine(java.lang.String arg0, org.apache.http.message.LineParser arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 31
        // Строковые константы: "Value"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.message.BasicLineParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.RequestLine parseRequestLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 145
        // Строковые константы: "Char array buffer", "Parser cursor", "Invalid request line: " и еще 3
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.ParserCursor.getPos, org.apache.http.message.ParserCursor.getUpperBound, org.apache.http.message.BasicLineParser.skipWhitespace, org.apache.http.util.CharArrayBuffer.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.RequestLine createRequestLine(java.lang.String arg0, java.lang.String arg1, org.apache.http.ProtocolVersion arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.message.BasicRequestLine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.StatusLine parseStatusLine(java.lang.String arg0, org.apache.http.message.LineParser arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 31
        // Строковые константы: "Value"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.message.BasicLineParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.StatusLine parseStatusLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 136
        // Строковые константы: "Char array buffer", "Parser cursor", "Status line contains invalid s..." и еще 3
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.ParserCursor.getPos, org.apache.http.message.ParserCursor.getUpperBound, org.apache.http.message.BasicLineParser.parseProtocolVersion, org.apache.http.message.BasicLineParser.skipWhitespace и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.StatusLine createStatusLine(org.apache.http.ProtocolVersion arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.message.BasicStatusLine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.Header parseHeader(java.lang.String arg0, org.apache.http.message.LineParser arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 23
        // Строковые константы: "Value"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.LineParser.parseHeader
        // Доступ к полям: org.apache.http.message.BasicLineParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header parseHeader(org.apache.http.util.CharArrayBuffer arg0) throws org.apache.http.ParseException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.BufferedHeader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void skipWhitespace(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.message.ParserCursor.getPos, org.apache.http.message.ParserCursor.getUpperBound, org.apache.http.util.CharArrayBuffer.charAt, org.apache.http.protocol.HTTP.isWhitespace, org.apache.http.message.ParserCursor.updatePos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
