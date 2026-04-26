package fr.litarvan.openauth.microsoft;

// Декомпилировано с демаппингом из: fr/litarvan/openauth/microsoft/MicrosoftAuthenticator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MicrosoftAuthenticator {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MICROSOFT_AUTHORIZATION_ENDPOINT = "https://login.live.com/oauth20_authorize.srf";
    public static final java.lang.String MICROSOFT_TOKEN_ENDPOINT = "https://login.live.com/oauth20_token.srf";
    public static final java.lang.String MICROSOFT_REDIRECTION_ENDPOINT = "https://login.live.com/oauth20_desktop.srf";
    public static final java.lang.String XBOX_LIVE_AUTH_HOST = "user.auth.xboxlive.com";
    public static final java.lang.String XBOX_LIVE_CLIENT_ID = "000000004C12AE6F";
    public static final java.lang.String XBOX_LIVE_SERVICE_SCOPE = "service::user.auth.xboxlive.com::MBI_SSL";
    public static final java.lang.String XBOX_LIVE_AUTHORIZATION_ENDPOINT = "https://user.auth.xboxlive.com/user/authenticate";
    public static final java.lang.String XSTS_AUTHORIZATION_ENDPOINT = "https://xsts.auth.xboxlive.com/xsts/authorize";
    public static final java.lang.String MINECRAFT_AUTH_ENDPOINT = "https://api.minecraftservices.com/authentication/login_with_xbox";
    public static final java.lang.String XBOX_LIVE_AUTH_RELAY = "http://auth.xboxlive.com";
    public static final java.lang.String MINECRAFT_AUTH_RELAY = "rp://api.minecraftservices.com/";
    public static final java.lang.String MINECRAFT_STORE_ENDPOINT = "https://api.minecraftservices.com/entitlements/mcstore";
    public static final java.lang.String MINECRAFT_PROFILE_ENDPOINT = "https://api.minecraftservices.com/minecraft/profile";
    public static final java.lang.String MINECRAFT_STORE_IDENTIFIER = "game_minecraft";
    private final fr.litarvan.openauth.microsoft.HttpClient http;

    // ========== МЕТОДЫ ==========

    public MicrosoftAuthenticator() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, fr.litarvan.openauth.microsoft.HttpClient.<init>
        // Доступ к полям: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public fr.litarvan.openauth.microsoft.MicrosoftAuthResult loginWithCredentials(java.lang.String arg0, java.lang.String arg1) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 87
        // Строковые константы: "login", "loginfmt", "passwd" и еще 3
        // Вызовы методов: java.net.CookieHandler.getDefault, java.net.CookieManager.<init>, java.net.CookieHandler.setDefault, java.util.HashMap.<init>, java.util.Map.put и другие...
        // Доступ к полям: java.net.CookiePolicy.ACCEPT_ALL, fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public fr.litarvan.openauth.microsoft.MicrosoftAuthResult loginWithWebview() throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 14
        // Вызовы методов: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.loginWithAsyncWebview, java.util.concurrent.CompletableFuture.get, fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.CompletableFuture loginWithAsyncWebview() {
        // Байткод инструкций: 28
        // Строковые константы: "%s?%s", "https://login.live.com/oauth20..."
        // Вызовы методов: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.getLoginParams, fr.litarvan.openauth.microsoft.HttpClient.buildParams, java.lang.String.format, fr.litarvan.openauth.microsoft.LoginFrame.<init>, fr.litarvan.openauth.microsoft.LoginFrame.start
        // Доступ к полям: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public fr.litarvan.openauth.microsoft.MicrosoftAuthResult loginWithRefreshToken(java.lang.String arg0) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 32
        // Строковые константы: "refresh_token", "grant_type", "refresh_token" и еще 1
        // Вызовы методов: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.getLoginParams, java.util.Map.put, fr.litarvan.openauth.microsoft.HttpClient.postFormGetJson, fr.litarvan.openauth.microsoft.model.response.MicrosoftRefreshResponse.getAccessToken, fr.litarvan.openauth.microsoft.model.response.MicrosoftRefreshResponse.getRefreshToken
        // Доступ к полям: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public fr.litarvan.openauth.microsoft.MicrosoftAuthResult loginWithTokens(fr.litarvan.openauth.microsoft.AuthTokens arg0) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 5
        // Вызовы методов: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.loginWithTokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public fr.litarvan.openauth.microsoft.MicrosoftAuthResult loginWithTokens(fr.litarvan.openauth.microsoft.AuthTokens arg0, boolean arg1) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 67
        // Строковые константы: "https://api.minecraftservices....", "Player didn't buy Minecraft Ja...", "https://api.minecraftservices...."
        // Вызовы методов: fr.litarvan.openauth.microsoft.AuthTokens.getAccessToken, fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.xboxLiveLogin, fr.litarvan.openauth.microsoft.model.response.XboxLoginResponse.getToken, fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.xstsLogin, fr.litarvan.openauth.microsoft.model.response.XboxLoginResponse.getDisplayClaims и другие...
        // Доступ к полям: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected fr.litarvan.openauth.microsoft.PreAuthData preAuthRequest() throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 35
        // Строковые константы: "display", "touch", "locale" и еще 4
        // Вызовы методов: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.getLoginParams, java.util.Map.put, fr.litarvan.openauth.microsoft.HttpClient.getText, fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.match, fr.litarvan.openauth.microsoft.PreAuthData.<init>
        // Доступ к полям: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected fr.litarvan.openauth.microsoft.model.response.XboxLoginResponse xboxLiveLogin(java.lang.String arg0) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 22
        // Строковые константы: "RPS", "user.auth.xboxlive.com", "http://auth.xboxlive.com" и еще 2
        // Вызовы методов: fr.litarvan.openauth.microsoft.model.request.XboxLiveLoginProperties.<init>, fr.litarvan.openauth.microsoft.model.request.XboxLoginRequest.<init>, fr.litarvan.openauth.microsoft.HttpClient.postJson
        // Доступ к полям: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected fr.litarvan.openauth.microsoft.model.response.XboxLoginResponse xstsLogin(java.lang.String arg0) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 26
        // Строковые константы: "RETAIL", "rp://api.minecraftservices.com...", "JWT" и еще 1
        // Вызовы методов: fr.litarvan.openauth.microsoft.model.request.XSTSAuthorizationProperties.<init>, fr.litarvan.openauth.microsoft.model.request.XboxLoginRequest.<init>, fr.litarvan.openauth.microsoft.HttpClient.postJson
        // Доступ к полям: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected fr.litarvan.openauth.microsoft.model.response.MinecraftLoginResponse minecraftLogin(java.lang.String arg0, java.lang.String arg1) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 24
        // Строковые константы: "XBL3.0 x=%s;%s", "https://api.minecraftservices...."
        // Вызовы методов: java.lang.String.format, fr.litarvan.openauth.microsoft.model.request.MinecraftLoginRequest.<init>, fr.litarvan.openauth.microsoft.HttpClient.postJson
        // Доступ к полям: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.http
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map getLoginParams() {
        // Байткод инструкций: 26
        // Строковые константы: "client_id", "000000004C12AE6F", "redirect_uri" и еще 5
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected fr.litarvan.openauth.microsoft.AuthTokens extractTokens(java.lang.String arg0) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 12
        // Строковые константы: "access_token", "refresh_token"
        // Вызовы методов: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.extractValue, fr.litarvan.openauth.microsoft.AuthTokens.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String extractValue(java.lang.String arg0, java.lang.String arg1) throws fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException {
        // Байткод инструкций: 32
        // Строковые константы: "=([^&]*)", "Invalid credentials or tokens", "UTF-8"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.match, fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String match(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.regex.Pattern.compile, java.util.regex.Pattern.matcher, java.util.regex.Matcher.find, java.util.regex.Matcher.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$loginWithTokens$1(fr.litarvan.openauth.microsoft.model.response.MinecraftStoreResponse$StoreProduct arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "game_minecraft"
        // Вызовы методов: fr.litarvan.openauth.microsoft.model.response.MinecraftStoreResponse$StoreProduct.getName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private fr.litarvan.openauth.microsoft.MicrosoftAuthResult lambda$loginWithAsyncWebview$0(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.extractTokens, fr.litarvan.openauth.microsoft.MicrosoftAuthenticator.loginWithTokens, java.util.concurrent.CompletionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
