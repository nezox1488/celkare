package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/ContentLengthStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ContentLengthStrategy {

    // ========== ПОЛЯ ==========
    public static final int IDENTITY = -1;
    public static final int CHUNKED = -2;

    // ========== МЕТОДЫ ==========

    public abstract long determineLength(org.apache.http.HttpMessage arg0) throws org.apache.http.HttpException;

}
