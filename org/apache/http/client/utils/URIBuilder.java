package org.apache.http.client.utils;

// Декомпилировано с демаппингом из: org/apache/http/client/utils/URIBuilder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class URIBuilder {

    // ========== ПОЛЯ ==========
    private java.lang.String scheme;
    private java.lang.String encodedSchemeSpecificPart;
    private java.lang.String encodedAuthority;
    private java.lang.String userInfo;
    private java.lang.String encodedUserInfo;
    private java.lang.String host;
    private int port;
    private java.lang.String path;
    private java.lang.String encodedPath;
    private java.lang.String encodedQuery;
    private java.util.List queryParams;
    private java.lang.String query;
    private java.lang.String fragment;
    private java.lang.String encodedFragment;

    // ========== МЕТОДЫ ==========

    public URIBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public URIBuilder(java.lang.String arg0) throws java.net.URISyntaxException {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.net.URI.<init>, org.apache.http.client.utils.URIBuilder.digestURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public URIBuilder(java.net.URI arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.client.utils.URIBuilder.digestURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List parseQuery(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.length, org.apache.http.client.utils.URLEncodedUtils.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.URI build() throws java.net.URISyntaxException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.utils.URIBuilder.buildString, java.net.URI.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String buildString() {
        // Байткод инструкций: 191
        // Строковые константы: "//", "//", "@" и еще 9
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.client.utils.URIBuilder.encodeUserInfo, org.apache.http.conn.util.InetAddressUtils.isIPv6Address, org.apache.http.client.utils.URIBuilder.normalizePath и другие...
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.scheme, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.encodedAuthority, org.apache.http.client.utils.URIBuilder.host, org.apache.http.client.utils.URIBuilder.encodedUserInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void digestURI(java.net.URI arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.net.URI.getScheme, java.net.URI.getRawSchemeSpecificPart, java.net.URI.getRawAuthority, java.net.URI.getHost, java.net.URI.getPort и другие...
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.scheme, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.encodedAuthority, org.apache.http.client.utils.URIBuilder.host, org.apache.http.client.utils.URIBuilder.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String encodeUserInfo(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.encUserInfo
        // Доступ к полям: org.apache.http.Consts.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String encodePath(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.encPath
        // Доступ к полям: org.apache.http.Consts.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String encodeUrlForm(java.util.List arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.format
        // Доступ к полям: org.apache.http.Consts.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String encodeUric(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.encUric
        // Доступ к полям: org.apache.http.Consts.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setScheme(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setUserInfo(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.userInfo, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.encodedAuthority, org.apache.http.client.utils.URIBuilder.encodedUserInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setUserInfo(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.http.client.utils.URIBuilder.setUserInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setHost(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.host, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.encodedAuthority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setPort(int arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.port, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.encodedAuthority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setPath(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.path, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.encodedPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder removeQuery() {
        // Байткод инструкций: 14
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.queryParams, org.apache.http.client.utils.URIBuilder.query, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setQuery(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.client.utils.URIBuilder.parseQuery
        // Доступ к полям: org.apache.http.Consts.UTF_8, org.apache.http.client.utils.URIBuilder.queryParams, org.apache.http.client.utils.URIBuilder.query, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setParameters(java.util.List arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.clear, java.util.List.addAll
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.queryParams, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder addParameters(java.util.List arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.addAll
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.queryParams, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setParameters(org.apache.http.NameValuePair[] arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.clear, java.util.List.add
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.queryParams, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder addParameter(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.http.message.BasicNameValuePair.<init>, java.util.List.add
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.queryParams, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setParameter(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.isEmpty, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.queryParams, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.query
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder clearParameters() {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.queryParams, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setCustomQuery(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.query, org.apache.http.client.utils.URIBuilder.encodedQuery, org.apache.http.client.utils.URIBuilder.encodedSchemeSpecificPart, org.apache.http.client.utils.URIBuilder.queryParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.utils.URIBuilder setFragment(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.fragment, org.apache.http.client.utils.URIBuilder.encodedFragment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAbsolute() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOpaque() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getScheme() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUserInfo() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.userInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPort() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getQueryParams() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.queryParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFragment() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.utils.URIBuilder.fragment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.client.utils.URIBuilder.buildString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String normalizePath(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
