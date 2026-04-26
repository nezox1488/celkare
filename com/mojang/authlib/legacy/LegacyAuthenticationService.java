package com.mojang.authlib.legacy;

// Декомпилировано с демаппингом из: com/mojang/authlib/legacy/LegacyAuthenticationService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LegacyAuthenticationService extends com.mojang.authlib.HttpAuthenticationService {

    // ========== МЕТОДЫ ==========

    protected LegacyAuthenticationService(java.net.Proxy arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.HttpAuthenticationService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.authlib.legacy.LegacyUserAuthentication createUserAuthentication(com.mojang.authlib.Agent arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Legacy authentication cannot h..."
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.IllegalArgumentException.<init>, com.mojang.authlib.legacy.LegacyUserAuthentication.<init>
        // Доступ к полям: com.mojang.authlib.Agent.MINECRAFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.legacy.LegacyMinecraftSessionService createMinecraftSessionService() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.authlib.legacy.LegacyMinecraftSessionService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.GameProfileRepository createProfileRepository() {
        // Байткод инструкций: 5
        // Строковые константы: "Legacy authentication service ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.minecraft.MinecraftSessionService createMinecraftSessionService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.legacy.LegacyAuthenticationService.createMinecraftSessionService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.UserAuthentication createUserAuthentication(com.mojang.authlib.Agent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.legacy.LegacyAuthenticationService.createUserAuthentication
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
