package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultClientConnectionOperator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultClientConnectionOperator implements org.apache.http.conn.ClientConnectionOperator {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    protected final org.apache.http.conn.scheme.SchemeRegistry schemeRegistry;
    protected final org.apache.http.conn.DnsResolver dnsResolver;

    // ========== МЕТОДЫ ==========

    public DefaultClientConnectionOperator(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Scheme registry"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.impl.conn.SystemDefaultDnsResolver.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnectionOperator.log, org.apache.http.impl.conn.DefaultClientConnectionOperator.schemeRegistry, org.apache.http.impl.conn.DefaultClientConnectionOperator.dnsResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultClientConnectionOperator(org.apache.http.conn.scheme.SchemeRegistry arg0, org.apache.http.conn.DnsResolver arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "Scheme registry", "DNS resolver"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnectionOperator.log, org.apache.http.impl.conn.DefaultClientConnectionOperator.schemeRegistry, org.apache.http.impl.conn.DefaultClientConnectionOperator.dnsResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.OperatedClientConnection createConnection() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.DefaultClientConnection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.conn.scheme.SchemeRegistry getSchemeRegistry(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "http.scheme-registry"
        // Вызовы методов: org.apache.http.protocol.HttpContext.getAttribute
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnectionOperator.schemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void openConnection(org.apache.http.conn.OperatedClientConnection arg0, org.apache.http.HttpHost arg1, java.net.InetAddress arg2, org.apache.http.protocol.HttpContext arg3, org.apache.http.params.HttpParams arg4) throws java.io.IOException {
        // Байткод инструкций: 178
        // Строковые константы: "Connection", "Target host", "HTTP parameters" и еще 5
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.OperatedClientConnection.isOpen, org.apache.http.util.Asserts.check, org.apache.http.impl.conn.DefaultClientConnectionOperator.getSchemeRegistry, org.apache.http.HttpHost.getSchemeName и другие...
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnectionOperator.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateSecureConnection(org.apache.http.conn.OperatedClientConnection arg0, org.apache.http.HttpHost arg1, org.apache.http.protocol.HttpContext arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException {
        // Байткод инструкций: 60
        // Строковые константы: "Connection", "Target host", "Parameters" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.OperatedClientConnection.isOpen, org.apache.http.util.Asserts.check, org.apache.http.impl.conn.DefaultClientConnectionOperator.getSchemeRegistry, org.apache.http.HttpHost.getSchemeName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void prepareSocket(java.net.Socket arg0, org.apache.http.protocol.HttpContext arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.http.params.HttpConnectionParams.getTcpNoDelay, java.net.Socket.setTcpNoDelay, org.apache.http.params.HttpConnectionParams.getSoTimeout, java.net.Socket.setSoTimeout, org.apache.http.params.HttpConnectionParams.getLinger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.net.InetAddress[] resolveHostname(java.lang.String arg0) throws java.net.UnknownHostException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.DnsResolver.resolve
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnectionOperator.dnsResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
