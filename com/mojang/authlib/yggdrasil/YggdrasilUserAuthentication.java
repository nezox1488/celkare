package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/YggdrasilUserAuthentication.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class YggdrasilUserAuthentication extends com.mojang.authlib.HttpUserAuthentication {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.net.URL routeAuthenticate;
    private final java.net.URL routeRefresh;
    private final java.net.URL routeValidate;
    private final java.net.URL routeInvalidate;
    private final java.net.URL routeSignout;
    private static final java.lang.String STORAGE_KEY_ACCESS_TOKEN = "accessToken";
    private final com.mojang.authlib.Agent agent;
    private com.mojang.authlib.GameProfile[] profiles;
    private final java.lang.String clientToken;
    private java.lang.String accessToken;
    private boolean isOnline;

    // ========== МЕТОДЫ ==========

    public YggdrasilUserAuthentication(com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService arg0, java.lang.String arg1, com.mojang.authlib.Agent arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.<init>
        // Доступ к полям: by.ely.authlib.ElyEnvironment.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public YggdrasilUserAuthentication(com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService arg0, com.mojang.authlib.Agent arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.getClientToken, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.<init>
        // Доступ к полям: by.ely.authlib.ElyEnvironment.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public YggdrasilUserAuthentication(com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService arg0, java.lang.String arg1, com.mojang.authlib.Agent arg2, com.mojang.authlib.Environment arg3) {
        // Байткод инструкций: 95
        // Строковые константы: "Environment: ", ". AuthHost: ", "/authenticate" и еще 4
        // Вызовы методов: com.mojang.authlib.HttpUserAuthentication.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.authlib.Environment.getName, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.clientToken, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.agent, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.LOGGER, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.routeAuthenticate, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.routeRefresh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canLogIn() {
        // Байткод инструкций: 22
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.canPlayOnline, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getUsername, org.apache.commons.lang3.StringUtils.isNotBlank, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getPassword, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticatedToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void logIn() throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 32
        // Строковые константы: "Invalid username", "Invalid password"
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getUsername, org.apache.commons.lang3.StringUtils.isBlank, com.mojang.authlib.exceptions.InvalidCredentialsException.<init>, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticatedToken, org.apache.commons.lang3.StringUtils.isNotBlank
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logInWithPassword() throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 131
        // Строковые константы: "Invalid username", "Invalid password", "Logging in with username & pas..." и еще 1
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getUsername, org.apache.commons.lang3.StringUtils.isBlank, com.mojang.authlib.exceptions.InvalidCredentialsException.<init>, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getPassword, org.apache.logging.log4j.Logger.info и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.LOGGER, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.clientToken, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.routeAuthenticate, com.mojang.authlib.UserType.LEGACY, com.mojang.authlib.UserType.MOJANG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateUserProperties(com.mojang.authlib.yggdrasil.response.User arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.authlib.yggdrasil.response.User.getProperties, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getModifiableUserProperties, com.mojang.authlib.properties.PropertyMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logInWithToken() throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 149
        // Строковые константы: "Invalid uuid & username", "Invalid access token", "Logging in with access token" и еще 2
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getUserID, org.apache.commons.lang3.StringUtils.isBlank, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getUsername, com.mojang.authlib.exceptions.InvalidCredentialsException.<init>, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.setUserid и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.LOGGER, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.isOnline, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.clientToken, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.routeRefresh, com.mojang.authlib.UserType.LEGACY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean checkTokenValidity() throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 24
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticatedToken, com.mojang.authlib.yggdrasil.request.ValidateRequest.<init>, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticationService, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.makeRequest
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.clientToken, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.routeValidate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void logOut() {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.authlib.HttpUserAuthentication.logOut
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.accessToken, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.profiles, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.isOnline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.authlib.GameProfile[] getAvailableProfiles() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.profiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLoggedIn() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isNotBlank
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.accessToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canPlayOnline() {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.isLoggedIn, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getSelectedProfile
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.isOnline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void selectGameProfile(com.mojang.authlib.GameProfile arg0) throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 84
        // Строковые константы: "Cannot change game profile whi...", "Cannot change game profile. Yo...", "Server requested we change our..." и еще 2
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.isLoggedIn, com.mojang.authlib.exceptions.AuthenticationException.<init>, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getSelectedProfile, org.apache.commons.lang3.ArrayUtils.contains, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticatedToken и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.profiles, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.clientToken, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.routeRefresh, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.isOnline, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.accessToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void loadFromStorage(java.util.Map arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "accessToken"
        // Вызовы методов: com.mojang.authlib.HttpUserAuthentication.loadFromStorage, java.util.Map.get, java.lang.String.valueOf
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.accessToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map saveForStorage() {
        // Байткод инструкций: 16
        // Строковые константы: "accessToken"
        // Вызовы методов: com.mojang.authlib.HttpUserAuthentication.saveForStorage, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticatedToken, org.apache.commons.lang3.StringUtils.isNotBlank, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSessionToken() {
        // Байткод инструкций: 29
        // Строковые константы: "token:%s:%s"
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.isLoggedIn, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getSelectedProfile, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.canPlayOnline, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticatedToken, com.mojang.authlib.GameProfile.getId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getAuthenticatedToken() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.accessToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.Agent getAgent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.agent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 59
        // Строковые константы: "YggdrasilAuthenticationService...", ", profiles=", ", selectedProfile=" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getSelectedProfile, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getUsername и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.agent, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.profiles, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.accessToken, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.clientToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService getAuthenticationService() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.HttpUserAuthentication.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.HttpAuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.AuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
