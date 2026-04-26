package by.ely.authlib;

// Декомпилировано с демаппингом из: by/ely/authlib/ElyTextureService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ElyTextureService {

    // ========== ПОЛЯ ==========
    private static final java.lang.String SKIN_SYSTEM_BASE_URL = "http://skinsystem.ely.by";
    private static final java.lang.String OFFLINE_SKIN_REQUEST_URL = "http://skinsystem.ely.by/skins/%s?auth_lib=%s";
    private static final java.lang.String ONLINE_SKIN_REQUEST_URL = "http://skinsystem.ely.by/textures/%s?auth_lib=%s";
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final com.google.gson.Gson gson;
    private final com.google.common.cache.Cache onlineTextureCache;
    static final boolean debug;
    private static final java.util.List FOREGROUND_THREADS;
    private static final java.lang.String LIB_VERSION;

    // ========== МЕТОДЫ ==========

    public ElyTextureService() {
        // Байткод инструкций: 22
        // Числовые константы: 30
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.GsonBuilder.<init>, com.mojang.util.UUIDTypeAdapter.<init>, com.google.gson.GsonBuilder.registerTypeAdapter, com.google.gson.GsonBuilder.create
        // Доступ к полям: by.ely.authlib.ElyTextureService.gson, java.util.concurrent.TimeUnit.MINUTES, by.ely.authlib.ElyTextureService.onlineTextureCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getTextures(com.mojang.authlib.GameProfile arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "Getting textures for {}", "Could not get texture map of ", "Done for {} in {} ms. Textures..."
        // Числовые константы: 1000000.0
        // Вызовы методов: by.ely.authlib.ElyTextureService.ofProfile, by.ely.authlib.ElyTextureService.debug, java.lang.System.nanoTime, by.ely.authlib.ElyTextureService.getTextureMap, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getTextureMap(com.mojang.authlib.GameProfile arg0) {
        // Байткод инструкций: 126
        // Строковые константы: "textures", "No textures in the profile of ...", "Invalid texture payload for {}..." и еще 6
        // Вызовы методов: com.mojang.authlib.GameProfile.getName, com.mojang.authlib.GameProfile.getProperties, com.mojang.authlib.properties.PropertyMap.get, com.google.common.collect.Iterables.getFirst, by.ely.authlib.ElyTextureService.debug и другие...
        // Доступ к полям: by.ely.authlib.ElyTextureService.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload decodePayload(com.mojang.authlib.properties.Property arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "payload"
        // Вызовы методов: java.util.Base64.getDecoder, com.mojang.authlib.properties.Property.getValue, java.util.Base64$Decoder.decode, java.lang.String.<init>, com.google.gson.Gson.fromJson
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8, by.ely.authlib.ElyTextureService.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getTexturesUsingPayload(com.mojang.authlib.GameProfile arg0, com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload arg1) {
        // Байткод инструкций: 48
        // Строковые константы: "Will use Ely for {}", "Texture payload of {} refers t...", "(no profile name)"
        // Вызовы методов: by.ely.authlib.ElyTextureService.isNullSkin, by.ely.authlib.ElyTextureService.isOwnSkin, com.mojang.authlib.GameProfile.getName, by.ely.authlib.ElyTextureService.debug, by.ely.authlib.ElyTextureService.getElyTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getElyTexture(java.lang.String arg0, com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Cannot proceed with null profi...", "Ely does not contain skins for..."
        // Вызовы методов: by.ely.authlib.ElyTextureService.debug, java.util.Collections.emptyMap, by.ely.authlib.ElyTextureService.isForegroundThread, by.ely.authlib.ElyTextureService.getElyTextureOffline, by.ely.authlib.ElyTextureService.getElyTextureOnline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean detectIfNotFoundOnline(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "http://skins.minecraft.net"
        // Вызовы методов: java.util.Map.isEmpty, java.util.Map.containsKey, java.util.Map.get, com.mojang.authlib.minecraft.MinecraftProfileTexture.getUrl, java.lang.String.startsWith
        // Доступ к полям: com.mojang.authlib.minecraft.MinecraftProfileTexture$Type.SKIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Map getElyTextureOffline(java.lang.String arg0, com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "Requesting textures offline fo...", "http://skinsystem.ely.by/skins..."
        // Вызовы методов: by.ely.authlib.ElyTextureService.debug, com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload.getTextures, java.util.Map.get, com.mojang.authlib.minecraft.MinecraftProfileTexture.getHash, java.lang.String.format
        // Доступ к полям: com.mojang.authlib.minecraft.MinecraftProfileTexture$Type.SKIN, by.ely.authlib.ElyTextureService.LIB_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getElyTextureOnline(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "Requesting textures online for...", "Got online textures of {} from..."
        // Вызовы методов: by.ely.authlib.ElyTextureService.debug, com.google.common.cache.Cache.getIfPresent, by.ely.authlib.ElyTextureService.fetchOnlineTextures, by.ely.authlib.ElyTextureService.error, com.google.common.cache.Cache.put
        // Доступ к полям: by.ely.authlib.ElyTextureService.onlineTextureCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map fetchOnlineTextures(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 51
        // Строковые константы: "http://skinsystem.ely.by/textu...", "UTF-8", "could not fetch Ely textures o..." и еще 1
        // Вызовы методов: java.net.URLEncoder.encode, java.lang.String.format, java.net.URL.<init>, by.ely.authlib.ElyTextureService.fetchDebug, by.ely.authlib.ElyTextureService.fetchDefault и другие...
        // Доступ к полям: by.ely.authlib.ElyTextureService.LIB_VERSION, by.ely.authlib.ElyTextureService.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map fetchDebug(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 42
        // Строковые константы: "Request: {}, response: {}", "could not parse response: "", """
        // Вызовы методов: org.apache.commons.io.IOUtils.toString, by.ely.authlib.ElyTextureService.debug, by.ely.authlib.ElyTextureService.textureMapType, com.google.gson.Gson.fromJson, java.lang.StringBuilder.<init>
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8, by.ely.authlib.ElyTextureService.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map fetchDefault(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "could not parse response"
        // Вызовы методов: java.net.URL.openStream, java.io.InputStreamReader.<init>, by.ely.authlib.ElyTextureService.textureMapType, com.google.gson.Gson.fromJson, org.apache.commons.io.IOUtils.closeQuietly
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8, by.ely.authlib.ElyTextureService.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void debug(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.Logger.info
        // Доступ к полям: by.ely.authlib.ElyTextureService.debug, by.ely.authlib.ElyTextureService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void error(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.Logger.error
        // Доступ к полям: by.ely.authlib.ElyTextureService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void error(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.Logger.error
        // Доступ к полям: by.ely.authlib.ElyTextureService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isOwnSkin(com.mojang.authlib.GameProfile arg0, com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.authlib.GameProfile.getName, com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload.getProfileName, org.apache.commons.lang3.StringUtils.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isNullSkin(com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload.getProfileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isForegroundThread() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getName, java.util.List.contains
        // Доступ к полям: by.ely.authlib.ElyTextureService.FOREGROUND_THREADS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object ofProfile(com.mojang.authlib.GameProfile arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "(null profile)"
        // Вызовы методов: com.mojang.authlib.GameProfile.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map ofPayload(com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.authlib.yggdrasil.response.MinecraftTexturesPayload.getTextures, java.util.Collections.emptyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map ofTextureMap(java.util.Map arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collections.emptyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map ofTexture(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.authlib.minecraft.MinecraftProfileTexture.<init>, java.util.Collections.singletonMap
        // Доступ к полям: com.mojang.authlib.minecraft.MinecraftProfileTexture$Type.SKIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Type textureMapType() {
        // Байткод инструкций: 5
        // Вызовы методов: by.ely.authlib.ElyTextureService$1.<init>, by.ely.authlib.ElyTextureService$1.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
