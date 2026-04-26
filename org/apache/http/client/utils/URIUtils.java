package org.apache.http.client.utils;

// Декомпилировано с демаппингом из: org/apache/http/client/utils/URIUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class URIUtils {

    // ========== МЕТОДЫ ==========

    public static java.net.URI createURI(java.lang.String arg0, java.lang.String arg1, int arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5) throws java.net.URISyntaxException {
        // Байткод инструкций: 79
        // Строковые константы: "://", "/"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.startsWith, java.lang.StringBuilder.toString, java.net.URI.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URI rewriteURI(java.net.URI arg0, org.apache.http.HttpHost arg1, boolean arg2) throws java.net.URISyntaxException {
        // Байткод инструкций: 66
        // Строковые константы: "URI", "/"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.net.URI.isOpaque, org.apache.http.client.utils.URIBuilder.<init>, org.apache.http.HttpHost.getSchemeName, org.apache.http.client.utils.URIBuilder.setScheme и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URI rewriteURI(java.net.URI arg0, org.apache.http.HttpHost arg1) throws java.net.URISyntaxException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.client.utils.URIUtils.rewriteURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URI rewriteURI(java.net.URI arg0) throws java.net.URISyntaxException {
        // Байткод инструкций: 50
        // Строковые константы: "URI", "/"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.net.URI.isOpaque, org.apache.http.client.utils.URIBuilder.<init>, org.apache.http.client.utils.URIBuilder.getUserInfo, org.apache.http.client.utils.URIBuilder.setUserInfo
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URI resolve(java.net.URI arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.net.URI.create, org.apache.http.client.utils.URIUtils.resolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URI resolve(java.net.URI arg0, java.net.URI arg1) {
        // Байткод инструкций: 58
        // Строковые константы: "Base URI", "Reference URI", "?" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, java.net.URI.toString, java.lang.String.startsWith, org.apache.http.client.utils.URIUtils.resolveReferenceStartingWithQueryString, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.URI resolveReferenceStartingWithQueryString(java.net.URI arg0, java.net.URI arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.net.URI.toString, java.lang.String.indexOf, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.URI normalizeSyntax(java.net.URI arg0) {
        // Байткод инструкций: 180
        // Строковые константы: "Base URI must be absolute", "", "/" и еще 2
        // Вызовы методов: java.net.URI.isOpaque, java.net.URI.getAuthority, java.net.URI.isAbsolute, org.apache.http.util.Args.check, java.net.URI.getPath и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.HttpHost extractHost(java.net.URI arg0) {
        // Байткод инструкций: 113
        // Вызовы методов: java.net.URI.isAbsolute, java.net.URI.getPort, java.net.URI.getHost, java.net.URI.getAuthority, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URI resolve(java.net.URI arg0, org.apache.http.HttpHost arg1, java.util.List arg2) throws java.net.URISyntaxException {
        // Байткод инструкций: 88
        // Строковые константы: "Request URI"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.List.isEmpty, org.apache.http.client.utils.URIBuilder.<init>, java.util.List.size, java.util.List.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private URIUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
