package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpHost.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class HttpHost implements java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7529410654042457626;
    public static final java.lang.String DEFAULT_SCHEME_NAME = "http";
    protected final java.lang.String hostname;
    protected final java.lang.String lcHostname;
    protected final int port;
    protected final java.lang.String schemeName;
    protected final java.net.InetAddress address;

    // ========== МЕТОДЫ ==========

    public HttpHost(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 33
        // Строковые константы: "Host name", "http"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notBlank, java.lang.String.toLowerCase
        // Доступ к полям: org.apache.http.HttpHost.hostname, java.util.Locale.ENGLISH, org.apache.http.HttpHost.lcHostname, org.apache.http.HttpHost.schemeName, org.apache.http.HttpHost.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpHost(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.HttpHost.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpHost(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.HttpHost.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpHost(java.net.InetAddress arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "Inet address", "http"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.net.InetAddress.getHostAddress, java.lang.String.toLowerCase
        // Доступ к полям: org.apache.http.HttpHost.address, org.apache.http.HttpHost.hostname, java.util.Locale.ENGLISH, org.apache.http.HttpHost.lcHostname, org.apache.http.HttpHost.schemeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpHost(java.net.InetAddress arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.HttpHost.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpHost(java.net.InetAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.HttpHost.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpHost(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "HTTP host"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.HttpHost.hostname, org.apache.http.HttpHost.lcHostname, org.apache.http.HttpHost.schemeName, org.apache.http.HttpHost.port, org.apache.http.HttpHost.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getHostName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.HttpHost.hostname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPort() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.HttpHost.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getSchemeName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.HttpHost.schemeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetAddress getAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.HttpHost.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toURI() {
        // Байткод инструкций: 36
        // Строковые константы: "://"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.HttpHost.schemeName, org.apache.http.HttpHost.hostname, org.apache.http.HttpHost.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toHostString() {
        // Байткод инструкций: 35
        // Строковые константы: ":"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.HttpHost.port, org.apache.http.HttpHost.hostname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.HttpHost.toURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: org.apache.http.HttpHost.lcHostname, org.apache.http.HttpHost.port, org.apache.http.HttpHost.schemeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode
        // Доступ к полям: org.apache.http.HttpHost.lcHostname, org.apache.http.HttpHost.port, org.apache.http.HttpHost.schemeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
