package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HeaderElement.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HeaderElement {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract java.lang.String getValue();

    public abstract org.apache.http.NameValuePair[] getParameters();

    public abstract org.apache.http.NameValuePair getParameterByName(java.lang.String arg0);

    public abstract int getParameterCount();

    public abstract org.apache.http.NameValuePair getParameter(int arg0);

}
