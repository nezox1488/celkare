package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/LineFormatter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface LineFormatter {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.util.CharArrayBuffer appendProtocolVersion(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.ProtocolVersion arg1);

    public abstract org.apache.http.util.CharArrayBuffer formatRequestLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.RequestLine arg1);

    public abstract org.apache.http.util.CharArrayBuffer formatStatusLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.StatusLine arg1);

    public abstract org.apache.http.util.CharArrayBuffer formatHeader(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.Header arg1);

}
