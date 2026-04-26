package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/SchemePortResolver.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface SchemePortResolver {

    // ========== МЕТОДЫ ==========

    public abstract int resolve(org.apache.http.HttpHost arg0) throws org.apache.http.conn.UnsupportedSchemeException;

}
