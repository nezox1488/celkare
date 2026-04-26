package com.mojang.authlib.legacy;

// Декомпилировано с демаппингом из: com/mojang/authlib/legacy/LegacyMinecraftSessionService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LegacyMinecraftSessionService extends com.mojang.authlib.minecraft.HttpMinecraftSessionService {

    // ========== ПОЛЯ ==========
    private static final java.lang.String BASE_URL = "http://session.minecraft.net/game/";
    private static final java.net.URL JOIN_URL;
    private static final java.net.URL CHECK_URL;

    // ========== МЕТОДЫ ==========

    protected LegacyMinecraftSessionService(com.mojang.authlib.legacy.LegacyAuthenticationService arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.minecraft.HttpMinecraftSessionService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void joinServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1, java.lang.String arg2) throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 51
        // Строковые константы: "user", "sessionId", "serverId" и еще 1
        // Вызовы методов: java.util.HashMap.<init>, com.mojang.authlib.GameProfile.getName, java.util.HashMap.put, com.mojang.authlib.HttpAuthenticationService.buildQuery, com.mojang.authlib.HttpAuthenticationService.concatenateURL и другие...
        // Доступ к полям: com.mojang.authlib.legacy.LegacyMinecraftSessionService.JOIN_URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.authlib.GameProfile hasJoinedServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.legacy.LegacyMinecraftSessionService.hasJoinedServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.GameProfile hasJoinedServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1, java.net.InetAddress arg2) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException {
        // Байткод инструкций: 43
        // Строковые константы: "user", "serverId", "YES"
        // Вызовы методов: java.util.HashMap.<init>, com.mojang.authlib.GameProfile.getName, java.util.HashMap.put, com.mojang.authlib.HttpAuthenticationService.buildQuery, com.mojang.authlib.HttpAuthenticationService.concatenateURL
        // Доступ к полям: com.mojang.authlib.legacy.LegacyMinecraftSessionService.CHECK_URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getTextures(com.mojang.authlib.GameProfile arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.GameProfile fillProfileProperties(com.mojang.authlib.GameProfile arg0, boolean arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSecurePropertyValue(com.mojang.authlib.properties.Property arg0) throws com.mojang.authlib.minecraft.InsecurePublicKeyException {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.properties.Property.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.legacy.LegacyAuthenticationService getAuthenticationService() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.minecraft.HttpMinecraftSessionService.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.HttpAuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.legacy.LegacyMinecraftSessionService.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.AuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.legacy.LegacyMinecraftSessionService.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
