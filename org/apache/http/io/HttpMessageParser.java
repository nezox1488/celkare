package org.apache.http.io;

// Декомпилировано с демаппингом из: org/apache/http/io/HttpMessageParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpMessageParser {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpMessage parse() throws java.io.IOException, org.apache.http.HttpException;

}
