package fr.litarvan.openauth;

// Декомпилировано с демаппингом из: fr/litarvan/openauth/Authenticator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Authenticator {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MOJANG_AUTH_URL = "https://authserver.mojang.com/";
    private final java.lang.String authURL;
    private final fr.litarvan.openauth.AuthPoints authPoints;

    // ========== МЕТОДЫ ==========

    public Authenticator(java.lang.String arg0, fr.litarvan.openauth.AuthPoints arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: fr.litarvan.openauth.Authenticator.authURL, fr.litarvan.openauth.Authenticator.authPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public fr.litarvan.openauth.model.response.AuthResponse authenticate(fr.litarvan.openauth.model.AuthAgent arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 8
        // Вызовы методов: fr.litarvan.openauth.Authenticator.authenticate
        // Доступ к полям: java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public fr.litarvan.openauth.model.response.AuthResponse authenticate(fr.litarvan.openauth.model.AuthAgent arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.net.Proxy arg4) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 18
        // Вызовы методов: fr.litarvan.openauth.model.request.AuthRequest.<init>, fr.litarvan.openauth.AuthPoints.getAuthenticatePoint, fr.litarvan.openauth.Authenticator.sendRequest
        // Доступ к полям: fr.litarvan.openauth.Authenticator.authPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public fr.litarvan.openauth.model.response.RefreshResponse refresh(java.lang.String arg0, java.lang.String arg1) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 6
        // Вызовы методов: fr.litarvan.openauth.Authenticator.refresh
        // Доступ к полям: java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public fr.litarvan.openauth.model.response.RefreshResponse refresh(java.lang.String arg0, java.lang.String arg1, java.net.Proxy arg2) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 16
        // Вызовы методов: fr.litarvan.openauth.model.request.RefreshRequest.<init>, fr.litarvan.openauth.AuthPoints.getRefreshPoint, fr.litarvan.openauth.Authenticator.sendRequest
        // Доступ к полям: fr.litarvan.openauth.Authenticator.authPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void validate(java.lang.String arg0) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 5
        // Вызовы методов: fr.litarvan.openauth.Authenticator.validate
        // Доступ к полям: java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validate(java.lang.String arg0, java.net.Proxy arg1) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 15
        // Вызовы методов: fr.litarvan.openauth.model.request.ValidateRequest.<init>, fr.litarvan.openauth.AuthPoints.getValidatePoint, fr.litarvan.openauth.Authenticator.sendRequest
        // Доступ к полям: fr.litarvan.openauth.Authenticator.authPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void signout(java.lang.String arg0, java.lang.String arg1) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 6
        // Вызовы методов: fr.litarvan.openauth.Authenticator.signout
        // Доступ к полям: java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void signout(java.lang.String arg0, java.lang.String arg1, java.net.Proxy arg2) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 16
        // Вызовы методов: fr.litarvan.openauth.model.request.SignoutRequest.<init>, fr.litarvan.openauth.AuthPoints.getSignoutPoint, fr.litarvan.openauth.Authenticator.sendRequest
        // Доступ к полям: fr.litarvan.openauth.Authenticator.authPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidate(java.lang.String arg0, java.lang.String arg1) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 6
        // Вызовы методов: fr.litarvan.openauth.Authenticator.invalidate
        // Доступ к полям: java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidate(java.lang.String arg0, java.lang.String arg1, java.net.Proxy arg2) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 16
        // Вызовы методов: fr.litarvan.openauth.model.request.InvalidateRequest.<init>, fr.litarvan.openauth.AuthPoints.getInvalidatePoint, fr.litarvan.openauth.Authenticator.sendRequest
        // Доступ к полям: fr.litarvan.openauth.Authenticator.authPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object sendRequest(java.lang.Object arg0, java.lang.Class arg1, java.lang.String arg2) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 7
        // Вызовы методов: fr.litarvan.openauth.Authenticator.sendRequest
        // Доступ к полям: java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object sendRequest(java.lang.Object arg0, java.lang.Class arg1, java.lang.String arg2, java.net.Proxy arg3) throws fr.litarvan.openauth.AuthenticationException {
        // Байткод инструкций: 56
        // Строковые константы: "Can't send the request : ", "Unknown"
        // Вызовы методов: com.google.gson.Gson.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.gson.Gson.toJson и другие...
        // Доступ к полям: fr.litarvan.openauth.Authenticator.authURL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String sendPostRequest(java.lang.String arg0, java.lang.String arg1) throws fr.litarvan.openauth.AuthenticationException, java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: fr.litarvan.openauth.Authenticator.sendPostRequest
        // Доступ к полям: java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String sendPostRequest(java.lang.String arg0, java.lang.String arg1, java.net.Proxy arg2) throws fr.litarvan.openauth.AuthenticationException, java.io.IOException {
        // Байткод инструкций: 153
        // Строковые константы: "POST", "Accept-Charset", "UTF-8" и еще 7
        // Вызовы методов: java.lang.String.getBytes, java.net.URL.<init>, java.net.URL.openConnection, java.net.HttpURLConnection.setRequestMethod, java.net.HttpURLConnection.setDoOutput и другие...
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8, java.net.Proxy.NO_PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
