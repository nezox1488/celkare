package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpExpectationVerifier.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpExpectationVerifier {

    // ========== МЕТОДЫ ==========

    public abstract void verify(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException;

}
