package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/HttpClientContext.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpClientContext extends org.apache.http.protocol.HttpCoreContext {

    // ========== ПОЛЯ ==========
    public static final java.lang.String HTTP_ROUTE = "http.route";
    public static final java.lang.String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";
    public static final java.lang.String COOKIESPEC_REGISTRY = "http.cookiespec-registry";
    public static final java.lang.String COOKIE_SPEC = "http.cookie-spec";
    public static final java.lang.String COOKIE_ORIGIN = "http.cookie-origin";
    public static final java.lang.String COOKIE_STORE = "http.cookie-store";
    public static final java.lang.String CREDS_PROVIDER = "http.auth.credentials-provider";
    public static final java.lang.String AUTH_CACHE = "http.auth.auth-cache";
    public static final java.lang.String TARGET_AUTH_STATE = "http.auth.target-scope";
    public static final java.lang.String PROXY_AUTH_STATE = "http.auth.proxy-scope";
    public static final java.lang.String USER_TOKEN = "http.user-token";
    public static final java.lang.String AUTHSCHEME_REGISTRY = "http.authscheme-registry";
    public static final java.lang.String REQUEST_CONFIG = "http.request-config";

    // ========== МЕТОДЫ ==========

    public static org.apache.http.client.protocol.HttpClientContext adapt(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.protocol.HttpClientContext create() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.protocol.BasicHttpContext.<init>, org.apache.http.client.protocol.HttpClientContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public HttpClientContext(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpClientContext() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.routing.RouteInfo getHttpRoute() {
        // Байткод инструкций: 6
        // Строковые константы: "http.route"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getRedirectLocations() {
        // Байткод инструкций: 6
        // Строковые константы: "http.protocol.redirect-locatio..."
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.CookieStore getCookieStore() {
        // Байткод инструкций: 6
        // Строковые константы: "http.cookie-store"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCookieStore(org.apache.http.client.CookieStore arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.cookie-store"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.cookie.CookieSpec getCookieSpec() {
        // Байткод инструкций: 6
        // Строковые константы: "http.cookie-spec"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.cookie.CookieOrigin getCookieOrigin() {
        // Байткод инструкций: 6
        // Строковые константы: "http.cookie-origin"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.config.Lookup getLookup(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.config.Lookup getCookieSpecRegistry() {
        // Байткод инструкций: 5
        // Строковые константы: "http.cookiespec-registry"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCookieSpecRegistry(org.apache.http.config.Lookup arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.cookiespec-registry"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.config.Lookup getAuthSchemeRegistry() {
        // Байткод инструкций: 5
        // Строковые константы: "http.authscheme-registry"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAuthSchemeRegistry(org.apache.http.config.Lookup arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.authscheme-registry"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.CredentialsProvider getCredentialsProvider() {
        // Байткод инструкций: 6
        // Строковые константы: "http.auth.credentials-provider"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCredentialsProvider(org.apache.http.client.CredentialsProvider arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.auth.credentials-provider"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.AuthCache getAuthCache() {
        // Байткод инструкций: 6
        // Строковые константы: "http.auth.auth-cache"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAuthCache(org.apache.http.client.AuthCache arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.auth.auth-cache"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.auth.AuthState getTargetAuthState() {
        // Байткод инструкций: 6
        // Строковые константы: "http.auth.target-scope"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.auth.AuthState getProxyAuthState() {
        // Байткод инструкций: 6
        // Строковые константы: "http.auth.proxy-scope"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getUserToken(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.user-token"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getUserToken() {
        // Байткод инструкций: 4
        // Строковые константы: "http.user-token"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUserToken(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.user-token"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.config.RequestConfig getRequestConfig() {
        // Байткод инструкций: 14
        // Строковые константы: "http.request-config"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.getAttribute
        // Доступ к полям: org.apache.http.client.config.RequestConfig.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRequestConfig(org.apache.http.client.config.RequestConfig arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.request-config"
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
