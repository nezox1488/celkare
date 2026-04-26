package com.mojang.authlib;

// Декомпилировано с демаппингом из: com/mojang/authlib/EnvironmentParser.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EnvironmentParser {

    // ========== ПОЛЯ ==========
    private static java.lang.String environmentOverride;
    private static final java.lang.String PROP_PREFIX = "minecraft.api.";
    private static final org.apache.logging.log4j.Logger LOGGER;
    public static final java.lang.String PROP_ENV = "minecraft.api.env";
    public static final java.lang.String PROP_AUTH_HOST = "minecraft.api.auth.host";
    public static final java.lang.String PROP_ACCOUNT_HOST = "minecraft.api.account.host";
    public static final java.lang.String PROP_SESSION_HOST = "minecraft.api.session.host";
    public static final java.lang.String PROP_SERVICES_HOST = "minecraft.api.services.host";

    // ========== МЕТОДЫ ==========

    public EnvironmentParser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setEnvironmentOverride(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.EnvironmentParser.environmentOverride
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Optional getEnvironmentFromProperties() {
        // Байткод инструкций: 21
        // Строковые константы: "minecraft.api.env"
        // Вызовы методов: java.lang.System.getProperty, com.mojang.authlib.yggdrasil.YggdrasilEnvironment.fromString, java.util.Optional.isPresent, com.mojang.authlib.EnvironmentParser.fromHostNames
        // Доступ к полям: com.mojang.authlib.EnvironmentParser.environmentOverride
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional fromHostNames() {
        // Байткод инструкций: 61
        // Строковые константы: "minecraft.api.auth.host", "minecraft.api.account.host", "minecraft.api.session.host" и еще 6
        // Вызовы методов: java.lang.System.getProperty, com.mojang.authlib.Environment.create, java.util.Optional.of, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.mojang.authlib.EnvironmentParser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
