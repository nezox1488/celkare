package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/YggdrasilAuthenticationService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class YggdrasilAuthenticationService extends com.mojang.authlib.HttpAuthenticationService {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final com.mojang.authlib.minecraft.client.ObjectMapper objectMapper;
    private final java.lang.String clientToken;
    private final com.mojang.authlib.Environment environment;
    private final com.mojang.authlib.yggdrasil.ServicesKeyInfo servicesKey;
    private final com.mojang.authlib.yggdrasil.ServicesKeySet servicesKeySet;

    // ========== МЕТОДЫ ==========

    public YggdrasilAuthenticationService(java.net.Proxy arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.determineEnvironment, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public YggdrasilAuthenticationService(java.net.Proxy arg0, com.mojang.authlib.Environment arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public YggdrasilAuthenticationService(java.net.Proxy arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.determineEnvironment, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public YggdrasilAuthenticationService(java.net.Proxy arg0, java.lang.String arg1, com.mojang.authlib.Environment arg2) {
        // Байткод инструкций: 43
        // Строковые константы: "Environment: ", "/publickeys"
        // Вызовы методов: com.mojang.authlib.HttpAuthenticationService.<init>, com.mojang.authlib.minecraft.client.ObjectMapper.create, com.mojang.authlib.yggdrasil.YggdrasilServicesKeyInfo.createFromResources, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.objectMapper, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.servicesKey, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.clientToken, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.environment, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getClientToken() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.clientToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.authlib.Environment determineEnvironment() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.authlib.EnvironmentParser.getEnvironmentFromProperties, java.util.Optional.orElse
        // Доступ к полям: by.ely.authlib.ElyEnvironment.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.UserAuthentication createUserAuthentication(com.mojang.authlib.Agent arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Missing client token"
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication.<init>
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.clientToken, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.environment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.minecraft.MinecraftSessionService createMinecraftSessionService() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.<init>
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.environment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.GameProfileRepository createProfileRepository() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.<init>
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.environment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.yggdrasil.ServicesKeyInfo getServicesKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.servicesKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.yggdrasil.ServicesKeySet getServicesKeySet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.servicesKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.authlib.yggdrasil.response.Response makeRequest(java.net.URL arg0, java.lang.Object arg1, java.lang.Class arg2) throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.makeRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.authlib.yggdrasil.response.Response makeRequest(java.net.URL arg0, java.lang.Object arg1, java.lang.Class arg2, java.lang.String arg3) throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 100
        // Строковые константы: "application/json", "UserMigratedException", "ForbiddenOperationException" и еще 3
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.performGetRequest, com.mojang.authlib.minecraft.client.ObjectMapper.writeValueAsString, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.performPostRequest, com.mojang.authlib.minecraft.client.ObjectMapper.readValue, com.mojang.authlib.yggdrasil.response.Response.getError и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.objectMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.yggdrasil.YggdrasilSocialInteractionsService createSocialInteractionsService(java.lang.String arg0) throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilSocialInteractionsService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.minecraft.UserApiService createUserApiService(java.lang.String arg0) throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.getProxy, com.mojang.authlib.yggdrasil.YggdrasilUserApiService.<init>
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.environment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
