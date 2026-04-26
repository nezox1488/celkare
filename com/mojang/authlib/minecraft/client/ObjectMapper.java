package com.mojang.authlib.minecraft.client;

// Декомпилировано с демаппингом из: com/mojang/authlib/minecraft/client/ObjectMapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectMapper {

    // ========== ПОЛЯ ==========
    private final com.google.gson.Gson gson;

    // ========== МЕТОДЫ ==========

    public ObjectMapper(com.google.gson.Gson arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: com.mojang.authlib.minecraft.client.ObjectMapper.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object readValue(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "Failed to read value "
        // Вызовы методов: com.google.gson.Gson.fromJson, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.authlib.exceptions.MinecraftClientException.<init>
        // Доступ к полям: com.mojang.authlib.minecraft.client.ObjectMapper.gson, com.mojang.authlib.exceptions.MinecraftClientException$ErrorType.JSON_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String writeValueAsString(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Failed to write value"
        // Вызовы методов: com.google.gson.Gson.toJson, com.mojang.authlib.exceptions.MinecraftClientException.<init>
        // Доступ к полям: com.mojang.authlib.minecraft.client.ObjectMapper.gson, com.mojang.authlib.exceptions.MinecraftClientException$ErrorType.JSON_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.authlib.minecraft.client.ObjectMapper create() {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.gson.GsonBuilder.<init>, com.mojang.util.UUIDTypeAdapter.<init>, com.google.gson.GsonBuilder.registerTypeAdapter, com.mojang.util.InstantTypeAdapter.<init>, com.mojang.util.ByteBufferTypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
