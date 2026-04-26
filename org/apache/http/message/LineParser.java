package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/LineParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface LineParser {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.ProtocolVersion parseProtocolVersion(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException;

    public abstract boolean hasProtocolVersion(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1);

    public abstract org.apache.http.RequestLine parseRequestLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException;

    public abstract org.apache.http.StatusLine parseStatusLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.message.ParserCursor arg1) throws org.apache.http.ParseException;

    public abstract org.apache.http.Header parseHeader(org.apache.http.util.CharArrayBuffer arg0) throws org.apache.http.ParseException;

}
