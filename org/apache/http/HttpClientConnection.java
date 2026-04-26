package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpClientConnection implements org.apache.http.HttpConnection {

    // ========== МЕТОДЫ ==========

    public abstract boolean isResponseAvailable(int arg0) throws java.io.IOException;

    public abstract void sendRequestHeader(org.apache.http.HttpRequest arg0) throws org.apache.http.HttpException, java.io.IOException;

    public abstract void sendRequestEntity(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.HttpException, java.io.IOException;

    public abstract org.apache.http.HttpResponse receiveResponseHeader() throws org.apache.http.HttpException, java.io.IOException;

    public abstract void receiveResponseEntity(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException;

    public abstract void flush() throws java.io.IOException;

}
