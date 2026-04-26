package com.mojang.authlib.legacy;

// Декомпилировано с демаппингом из: com/mojang/authlib/legacy/LegacyUserAuthentication.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LegacyUserAuthentication extends com.mojang.authlib.HttpUserAuthentication {

    // ========== ПОЛЯ ==========
    private static final java.net.URL AUTHENTICATION_URL;
    private static final int AUTHENTICATION_VERSION = 14;
    private static final int RESPONSE_PART_PROFILE_NAME = 2;
    private static final int RESPONSE_PART_SESSION_TOKEN = 3;
    private static final int RESPONSE_PART_PROFILE_ID = 4;
    private java.lang.String sessionToken;

    // ========== МЕТОДЫ ==========

    protected LegacyUserAuthentication(com.mojang.authlib.legacy.LegacyAuthenticationService arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.HttpUserAuthentication.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIn() throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 130
        // Строковые константы: "Invalid username", "Invalid password", "user" и еще 6
        // Вызовы методов: com.mojang.authlib.legacy.LegacyUserAuthentication.getUsername, org.apache.commons.lang3.StringUtils.isBlank, com.mojang.authlib.exceptions.InvalidCredentialsException.<init>, com.mojang.authlib.legacy.LegacyUserAuthentication.getPassword, java.util.HashMap.<init> и другие...
        // Доступ к полям: com.mojang.authlib.legacy.LegacyUserAuthentication.AUTHENTICATION_URL, com.mojang.authlib.legacy.LegacyUserAuthentication.sessionToken, com.mojang.authlib.UserType.LEGACY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logOut() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.HttpUserAuthentication.logOut
        // Доступ к полям: com.mojang.authlib.legacy.LegacyUserAuthentication.sessionToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canPlayOnline() {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.authlib.legacy.LegacyUserAuthentication.isLoggedIn, com.mojang.authlib.legacy.LegacyUserAuthentication.getSelectedProfile, com.mojang.authlib.legacy.LegacyUserAuthentication.getAuthenticatedToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.mojang.authlib.GameProfile[] getAvailableProfiles() {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.authlib.legacy.LegacyUserAuthentication.getSelectedProfile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void selectGameProfile(com.mojang.authlib.GameProfile arg0) throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 5
        // Строковые константы: "Game profiles cannot be change..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getAuthenticatedToken() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.legacy.LegacyUserAuthentication.sessionToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUserID() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.legacy.LegacyUserAuthentication.getUsername
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.legacy.LegacyAuthenticationService getAuthenticationService() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.HttpUserAuthentication.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.HttpAuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.legacy.LegacyUserAuthentication.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.AuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.legacy.LegacyUserAuthentication.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
