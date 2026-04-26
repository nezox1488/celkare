package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/DnsResolver.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface DnsResolver {

    // ========== МЕТОДЫ ==========

    public abstract java.net.InetAddress[] resolve(java.lang.String arg0) throws java.net.UnknownHostException;

}
