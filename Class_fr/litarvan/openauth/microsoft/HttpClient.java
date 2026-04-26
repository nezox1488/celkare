package fr.litarvan.openauth.microsoft;

// Декомпилировано с демаппингом из: fr/litarvan/openauth/microsoft/HttpClient.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class HttpClient {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MIME_TYPE_JSON = "application/json";
    public static final java.lang.String MIME_TYPE_URLENCODED_FORM = "application/x-www-form-urlencoded";
    private final com.google.gson.Gson gson;
    private final java.net.Proxy proxy;

    // ========== МЕТОДЫ ==========

    public HttpClient() {
        // Байткод инструкций: 4
        // Вызовы методов: fr.litarvan.openauth.microsoft.HttpClient.<init>
        // Доступ к полям: java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpClient(java.net.Proxy arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.Gson.<init>
        // Доступ к полям: fr.litarvan.openauth.microsoft.HttpClient.gson, fr.litarvan.openauth.microsoft.HttpClient.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getText(java.lang.String arg0, java.util.Map arg1) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, fr.litarvan.openauth.microsoft.HttpClient.buildParams, java.lang.StringBuilder.toString, fr.litarvan.openauth.microsoft.HttpClient.createConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getJson(java.lang.String arg0, java.lang.String arg1, java.lang.Class arg2) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 24
        // Строковые константы: "Authorization", "Bearer ", "Accept" и еще 1
        // Вызовы методов: fr.litarvan.openauth.microsoft.HttpClient.createConnection, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.net.HttpURLConnection.addRequestProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.HttpURLConnection postForm(java.lang.String arg0, java.util.Map arg1) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 9
        // Строковые константы: "application/x-www-form-urlenco...", "*/*"
        // Вызовы методов: fr.litarvan.openauth.microsoft.HttpClient.buildParams, fr.litarvan.openauth.microsoft.HttpClient.post
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object postJson(java.lang.String arg0, java.lang.Object arg1, java.lang.Class arg2) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 15
        // Строковые константы: "application/json", "application/json"
        // Вызовы методов: com.google.gson.Gson.toJson, fr.litarvan.openauth.microsoft.HttpClient.post, fr.litarvan.openauth.microsoft.HttpClient.readJson
        // Доступ к полям: fr.litarvan.openauth.microsoft.HttpClient.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object postFormGetJson(java.lang.String arg0, java.util.Map arg1, java.lang.Class arg2) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 8
        // Вызовы методов: fr.litarvan.openauth.microsoft.HttpClient.postForm, fr.litarvan.openauth.microsoft.HttpClient.readJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.HttpURLConnection post(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 37
        // Строковые константы: "Content-Type", "Accept", "POST"
        // Вызовы методов: fr.litarvan.openauth.microsoft.HttpClient.createConnection, java.net.HttpURLConnection.setDoOutput, java.net.HttpURLConnection.addRequestProperty, java.net.HttpURLConnection.setRequestMethod, java.net.HttpURLConnection.getOutputStream
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object readJson(java.net.HttpURLConnection arg0, java.lang.Class arg1) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 8
        // Вызовы методов: fr.litarvan.openauth.microsoft.HttpClient.readResponse, com.google.gson.Gson.fromJson
        // Доступ к полям: fr.litarvan.openauth.microsoft.HttpClient.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String readResponse(java.net.HttpURLConnection arg0) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 164
        // Строковые константы: "Location", "UTF-8", "integrity ?=" и еще 3
        // Вызовы методов: java.net.HttpURLConnection.getHeaderField, fr.litarvan.openauth.microsoft.HttpClient.createConnection, fr.litarvan.openauth.microsoft.HttpClient.readResponse, java.lang.StringBuilder.<init>, java.net.HttpURLConnection.getInputStream и другие...
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean checkUrl(java.net.URL arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "login.microsoftonline.com", "/oauth2/authorize", "login.live.com" и еще 13
        // Вызовы методов: java.net.URL.getHost, java.lang.String.equals, java.net.URL.getPath, java.lang.String.endsWith и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.HttpURLConnection followRedirects(java.net.HttpURLConnection arg0) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 15
        // Строковые константы: "Location"
        // Вызовы методов: java.net.HttpURLConnection.getHeaderField, fr.litarvan.openauth.microsoft.HttpClient.createConnection, fr.litarvan.openauth.microsoft.HttpClient.followRedirects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String buildParams(java.util.Map arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Map.forEach, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.HttpURLConnection createConnection(java.lang.String arg0) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 42
        // Строковые константы: "Mozilla/5.0 (XboxReplay; XboxL...", "Accept-Language", "en-US" и еще 3
        // Числовые константы: 60000
        // Вызовы методов: java.net.URL.<init>, java.net.URL.openConnection, fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException.<init>, java.net.HttpURLConnection.setConnectTimeout, java.net.HttpURLConnection.setReadTimeout
        // Доступ к полям: fr.litarvan.openauth.microsoft.HttpClient.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$buildParams$0(java.lang.StringBuilder arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.nio.charset.Charset.name, java.net.URLEncoder.encode
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
