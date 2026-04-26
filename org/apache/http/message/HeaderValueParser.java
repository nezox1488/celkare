package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/HeaderValueParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HeaderValueParser {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HeaderElement[] parseElements(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException;

    public abstract org.apache.http.HeaderElement parseHeaderElement(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException;

    public abstract org.apache.http.NameValuePair[] parseParameters(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException;

    public abstract org.apache.http.NameValuePair parseNameValuePair(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException;

}
