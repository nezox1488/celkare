package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHeaderValueParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHeaderValueParser implements org.apache.http.message.HeaderValueParser {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.message.BasicHeaderValueParser DEFAULT;
    public static final org.apache.http.message.BasicHeaderValueParser INSTANCE;
    private static final char PARAM_DELIMITER = 59;
    private static final char ELEM_DELIMITER = 44;
    private static final char[] ALL_DELIMITERS;

    // ========== МЕТОДЫ ==========

    public BasicHeaderValueParser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.HeaderElement[] parseElements(java.lang.String arg0, org.apache.http.message.HeaderValueParser arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 31
        // Строковые константы: "Value"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HeaderElement[] parseElements(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Char array buffer", "Parser cursor"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.ArrayList.<init>, org.apache.http.message.ParserCursor.atEnd, org.apache.http.message.BasicHeaderValueParser.parseHeaderElement, org.apache.http.HeaderElement.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.HeaderElement parseHeaderElement(java.lang.String arg0, org.apache.http.message.HeaderValueParser arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 31
        // Строковые константы: "Value"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HeaderElement parseHeaderElement(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "Char array buffer", "Parser cursor"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicHeaderValueParser.parseNameValuePair, org.apache.http.message.ParserCursor.atEnd, org.apache.http.message.ParserCursor.getPos, org.apache.http.util.CharArrayBuffer.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.HeaderElement createHeaderElement(java.lang.String arg0, java.lang.String arg1, org.apache.http.NameValuePair[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.message.BasicHeaderElement.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.NameValuePair[] parseParameters(java.lang.String arg0, org.apache.http.message.HeaderValueParser arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 31
        // Строковые константы: "Value"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.NameValuePair[] parseParameters(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Char array buffer", "Parser cursor"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.ParserCursor.getPos, org.apache.http.message.ParserCursor.getUpperBound, org.apache.http.util.CharArrayBuffer.charAt, org.apache.http.protocol.HTTP.isWhitespace и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.NameValuePair parseNameValuePair(java.lang.String arg0, org.apache.http.message.HeaderValueParser arg1) throws org.apache.http.ParseException {
        // Байткод инструкций: 31
        // Строковые константы: "Value"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.NameValuePair parseNameValuePair(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.message.BasicHeaderValueParser.parseNameValuePair
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.ALL_DELIMITERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isOneOf(char arg0, char[] arg1) {
        // Байткод инструкций: 28
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.NameValuePair parseNameValuePair(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1, char[] arg2) {
        // Байткод инструкций: 198
        // Строковые константы: "Char array buffer", "Parser cursor"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.ParserCursor.getPos, org.apache.http.message.ParserCursor.getUpperBound, org.apache.http.util.CharArrayBuffer.charAt, org.apache.http.message.BasicHeaderValueParser.isOneOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.NameValuePair createNameValuePair(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.message.BasicNameValuePair.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
