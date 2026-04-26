package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/YggdrasilMinecraftSessionService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class YggdrasilMinecraftSessionService extends com.mojang.authlib.minecraft.HttpMinecraftSessionService {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.lang.String baseUrl;
    private final java.net.URL joinUrl;
    private final com.google.common.cache.LoadingCache insecureProfiles;
    private final by.ely.authlib.ElyTextureService elyTextureService;
    private final java.util.concurrent.ExecutorService concurrentExecutor;
    static final boolean debug;

    // ========== МЕТОДЫ ==========

    protected YggdrasilMinecraftSessionService(com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.<init>
        // Доступ к полям: by.ely.authlib.ElyEnvironment.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected YggdrasilMinecraftSessionService(com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService arg0, com.mojang.authlib.Environment arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "-%d", "/", "join"
        // Числовые константы: 6
        // Вызовы методов: com.mojang.authlib.minecraft.HttpMinecraftSessionService.<init>, com.google.common.util.concurrent.ThreadFactoryBuilder.<init>, com.google.common.util.concurrent.ThreadFactoryBuilder.setDaemon, java.lang.StringBuilder.<init>, java.lang.Object.getClass и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.concurrentExecutor, java.util.concurrent.TimeUnit.HOURS, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.insecureProfiles, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.baseUrl, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.joinUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void joinServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 42
        // Строковые константы: "joinServer failed ({})"
        // Вызовы методов: com.mojang.authlib.yggdrasil.request.JoinMinecraftServerRequest.<init>, com.mojang.authlib.GameProfile.getId, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.getAuthenticationService, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.makeRequest, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: com.mojang.authlib.yggdrasil.request.JoinMinecraftServerRequest.accessToken, com.mojang.authlib.yggdrasil.request.JoinMinecraftServerRequest.selectedProfile, com.mojang.authlib.yggdrasil.request.JoinMinecraftServerRequest.serverId, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.joinUrl, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.authlib.GameProfile hasJoinedServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.hasJoinedServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.GameProfile hasJoinedServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1, java.net.InetAddress arg2) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException {
        // Байткод инструкций: 33
        // Строковые константы: "username", "serverId", "ip"
        // Вызовы методов: java.util.HashMap.<init>, com.mojang.authlib.GameProfile.getName, java.util.Map.put, java.net.InetAddress.getHostAddress, com.mojang.authlib.HttpAuthenticationService.buildQuery
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.authlib.GameProfile makeConcurrentHasJoinedRequests(java.lang.String arg0, java.lang.String arg1) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException {
        // Байткод инструкций: 79
        // Строковые константы: "/session/minecraft/", "hasJoined: Ely OK: {} -> {}", "hasJoined: Mojang OK: {} -> {}" и еще 1
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.submitConcurrentHasJoinedRequest, java.lang.StringBuilder.<init>, com.mojang.authlib.Environment.getSessionHost, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.baseUrl, by.ely.authlib.MojangEnvironment.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.concurrent.Future submitConcurrentHasJoinedRequest(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "baseUrl", "hasJoined"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Objects.requireNonNull, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.authlib.HttpAuthenticationService.constantURL
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.concurrentExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.authlib.GameProfile hasJoinedServerSpecificUrl(java.net.URL arg0, java.lang.String arg1, java.lang.String arg2) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException {
        // Байткод инструкций: 68
        // Строковые константы: "Couldn't make hasJoined reques..."
        // Вызовы методов: com.mojang.authlib.HttpAuthenticationService.concatenateURL, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.getAuthenticationService, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService.makeRequest, com.mojang.authlib.yggdrasil.response.HasJoinedMinecraftServerResponse.getId, com.mojang.authlib.GameProfile.<init> и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.authlib.GameProfile getProfileResult(java.util.concurrent.Future arg0) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException {
        // Байткод инструкций: 31
        // Строковые константы: "interrupted", "unexpected exception"
        // Вызовы методов: java.util.concurrent.Future.get, java.lang.RuntimeException.<init>, java.util.concurrent.ExecutionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getTextures(com.mojang.authlib.GameProfile arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: by.ely.authlib.ElyTextureService.getTextures
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.elyTextureService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.GameProfile fillProfileProperties(com.mojang.authlib.GameProfile arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.mojang.authlib.GameProfile.getId, com.google.common.cache.LoadingCache.getUnchecked, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.fillGameProfile
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.insecureProfiles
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

    protected com.mojang.authlib.GameProfile fillGameProfile(com.mojang.authlib.GameProfile arg0, boolean arg1) {
        // Байткод инструкций: 107
        // Строковые константы: "profile/", "unsigned=", "Couldn't fetch profile propert..." и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.authlib.GameProfile.getId, com.mojang.util.UUIDTypeAdapter.fromUUID, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.baseUrl, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService getAuthenticationService() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.authlib.minecraft.HttpMinecraftSessionService.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isAllowedTextureDomain(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Invalid URL '", "'"
        // Вызовы методов: java.net.URI.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void debug(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.Logger.info
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.debug, com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.authlib.HttpAuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.AuthenticationService getAuthenticationService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.getAuthenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.authlib.GameProfile lambda$submitConcurrentHasJoinedRequest$0(java.net.URL arg0, java.lang.String arg1, java.lang.String arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService.hasJoinedServerSpecificUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
