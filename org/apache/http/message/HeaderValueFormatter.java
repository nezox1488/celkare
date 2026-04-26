package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/HeaderValueFormatter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HeaderValueFormatter {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.util.CharArrayBuffer formatElements(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.HeaderElement[] arg1, boolean arg2);

    public abstract org.apache.http.util.CharArrayBuffer formatHeaderElement(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.HeaderElement arg1, boolean arg2);

    public abstract org.apache.http.util.CharArrayBuffer formatParameters(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.NameValuePair[] arg1, boolean arg2);

    public abstract org.apache.http.util.CharArrayBuffer formatNameValuePair(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.NameValuePair arg1, boolean arg2);

}
