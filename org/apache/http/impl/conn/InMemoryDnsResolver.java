package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/InMemoryDnsResolver.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class InMemoryDnsResolver implements org.apache.http.conn.DnsResolver {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final java.util.Map dnsMap;

    // ========== МЕТОДЫ ==========

    public InMemoryDnsResolver() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.logging.LogFactory.getLog, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.http.impl.conn.InMemoryDnsResolver.log, org.apache.http.impl.conn.InMemoryDnsResolver.dnsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.String arg0, java.net.InetAddress[] arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Host name", "Array of IP addresses"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Map.put
        // Доступ к полям: org.apache.http.impl.conn.InMemoryDnsResolver.dnsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetAddress[] resolve(java.lang.String arg0) throws java.net.UnknownHostException {
        // Байткод инструкций: 44
        // Строковые константы: "Resolving ", " to ", " cannot be resolved"
        // Вызовы методов: java.util.Map.get, org.apache.commons.logging.Log.isInfoEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.deepToString
        // Доступ к полям: org.apache.http.impl.conn.InMemoryDnsResolver.dnsMap, org.apache.http.impl.conn.InMemoryDnsResolver.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
