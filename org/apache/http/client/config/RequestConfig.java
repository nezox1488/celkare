package org.apache.http.client.config;

// Декомпилировано с демаппингом из: org/apache/http/client/config/RequestConfig.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestConfig implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.client.config.RequestConfig DEFAULT;
    private final boolean expectContinueEnabled;
    private final org.apache.http.HttpHost proxy;
    private final java.net.InetAddress localAddress;
    private final boolean staleConnectionCheckEnabled;
    private final java.lang.String cookieSpec;
    private final boolean redirectsEnabled;
    private final boolean relativeRedirectsAllowed;
    private final boolean circularRedirectsAllowed;
    private final int maxRedirects;
    private final boolean authenticationEnabled;
    private final java.util.Collection targetPreferredAuthSchemes;
    private final java.util.Collection proxyPreferredAuthSchemes;
    private final int connectionRequestTimeout;
    private final int connectTimeout;
    private final int socketTimeout;

    // ========== МЕТОДЫ ==========

    RequestConfig(boolean arg0, org.apache.http.HttpHost arg1, java.net.InetAddress arg2, boolean arg3, java.lang.String arg4, boolean arg5, boolean arg6, boolean arg7, int arg8, boolean arg9, java.util.Collection arg10, java.util.Collection arg11, int arg12, int arg13, int arg14) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.client.config.RequestConfig.expectContinueEnabled, org.apache.http.client.config.RequestConfig.proxy, org.apache.http.client.config.RequestConfig.localAddress, org.apache.http.client.config.RequestConfig.staleConnectionCheckEnabled, org.apache.http.client.config.RequestConfig.cookieSpec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isExpectContinueEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.expectContinueEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HttpHost getProxy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetAddress getLocalAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isStaleConnectionCheckEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.staleConnectionCheckEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getCookieSpec() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.cookieSpec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRedirectsEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.redirectsEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRelativeRedirectsAllowed() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.relativeRedirectsAllowed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCircularRedirectsAllowed() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.circularRedirectsAllowed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMaxRedirects() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.maxRedirects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isAuthenticationEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.authenticationEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection getTargetPreferredAuthSchemes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.targetPreferredAuthSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getProxyPreferredAuthSchemes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.proxyPreferredAuthSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getConnectionRequestTimeout() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.connectionRequestTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getConnectTimeout() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.connectTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSocketTimeout() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.config.RequestConfig.socketTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected org.apache.http.client.config.RequestConfig clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 116
        // Строковые константы: ", expectContinueEnabled=", ", proxy=", ", localAddress=" и еще 13
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.client.config.RequestConfig.expectContinueEnabled, org.apache.http.client.config.RequestConfig.proxy, org.apache.http.client.config.RequestConfig.localAddress, org.apache.http.client.config.RequestConfig.staleConnectionCheckEnabled, org.apache.http.client.config.RequestConfig.cookieSpec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.config.RequestConfig$Builder custom() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.config.RequestConfig$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.config.RequestConfig$Builder copy(org.apache.http.client.config.RequestConfig arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.http.client.config.RequestConfig$Builder.<init>, org.apache.http.client.config.RequestConfig.isExpectContinueEnabled, org.apache.http.client.config.RequestConfig$Builder.setExpectContinueEnabled, org.apache.http.client.config.RequestConfig.getProxy, org.apache.http.client.config.RequestConfig$Builder.setProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.client.config.RequestConfig.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
