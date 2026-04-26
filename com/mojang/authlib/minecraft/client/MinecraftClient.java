package com.mojang.authlib.minecraft.client;

// Декомпилировано с демаппингом из: com/mojang/authlib/minecraft/client/MinecraftClient.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MinecraftClient {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    public static final int CONNECT_TIMEOUT_MS = 5000;
    public static final int READ_TIMEOUT_MS = 5000;
    private final java.lang.String accessToken;
    private final java.net.Proxy proxy;
    private final com.mojang.authlib.minecraft.client.ObjectMapper objectMapper;

    // ========== МЕТОДЫ ==========

    public MinecraftClient(java.lang.String arg0, java.net.Proxy arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.mojang.authlib.minecraft.client.ObjectMapper.create, org.apache.commons.lang3.Validate.notNull
        // Доступ к полям: com.mojang.authlib.minecraft.client.MinecraftClient.objectMapper, com.mojang.authlib.minecraft.client.MinecraftClient.accessToken, com.mojang.authlib.minecraft.client.MinecraftClient.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.net.URL arg0, java.lang.Class arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "Authorization", "Bearer "
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, com.mojang.authlib.minecraft.client.MinecraftClient.createUrlConnection, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.authlib.minecraft.client.MinecraftClient.accessToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object post(java.net.URL arg0, java.lang.Object arg1, java.lang.Class arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, com.mojang.authlib.minecraft.client.ObjectMapper.writeValueAsString, java.lang.String.getBytes, com.mojang.authlib.minecraft.client.MinecraftClient.postInternal, com.mojang.authlib.minecraft.client.MinecraftClient.readInputStream
        // Доступ к полям: com.mojang.authlib.minecraft.client.MinecraftClient.objectMapper, org.apache.commons.io.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object post(java.net.URL arg0, java.lang.Class arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, com.mojang.authlib.minecraft.client.MinecraftClient.postInternal, com.mojang.authlib.minecraft.client.MinecraftClient.readInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object readInputStream(java.net.URL arg0, java.lang.Class arg1, java.net.HttpURLConnection arg2) {
        // Байткод инструкций: 86
        // Строковые константы: "Failed to read from ", " due to "
        // Вызовы методов: java.net.HttpURLConnection.getResponseCode, java.net.HttpURLConnection.getErrorStream, org.apache.commons.io.IOUtils.toString, com.mojang.authlib.minecraft.client.ObjectMapper.readValue, com.mojang.authlib.exceptions.MinecraftClientHttpException.<init> и другие...
        // Доступ к полям: org.apache.commons.io.Charsets.UTF_8, com.mojang.authlib.minecraft.client.MinecraftClient.objectMapper, com.mojang.authlib.exceptions.MinecraftClientException$ErrorType.SERVICE_UNAVAILABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.HttpURLConnection postInternal(java.net.URL arg0, byte[] arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "Content-Type", "application/json; charset=utf-...", "Content-Length" и еще 5
        // Вызовы методов: com.mojang.authlib.minecraft.client.MinecraftClient.createUrlConnection, java.net.HttpURLConnection.setRequestProperty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.mojang.authlib.minecraft.client.MinecraftClient.accessToken, com.mojang.authlib.exceptions.MinecraftClientException$ErrorType.SERVICE_UNAVAILABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.HttpURLConnection createUrlConnection(java.net.URL arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Connecting to {}", "Failed connecting to "
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, java.net.URL.openConnection, java.net.HttpURLConnection.setConnectTimeout, java.net.HttpURLConnection.setReadTimeout, java.net.HttpURLConnection.setUseCaches
        // Доступ к полям: com.mojang.authlib.minecraft.client.MinecraftClient.LOGGER, com.mojang.authlib.minecraft.client.MinecraftClient.proxy, com.mojang.authlib.exceptions.MinecraftClientException$ErrorType.SERVICE_UNAVAILABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
