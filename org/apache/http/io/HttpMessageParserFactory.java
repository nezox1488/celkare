package org.apache.http.io;

// Декомпилировано с демаппингом из: org/apache/http/io/HttpMessageParserFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpMessageParserFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.io.HttpMessageParser create(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.config.MessageConstraints arg1);

}
