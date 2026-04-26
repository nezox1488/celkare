package com.viaversion.viaversion.libs.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/ReflectionAccessFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ReflectionAccessFilter {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.gson.ReflectionAccessFilter BLOCK_INACCESSIBLE_JAVA;
    public static final com.viaversion.viaversion.libs.gson.ReflectionAccessFilter BLOCK_ALL_JAVA;
    public static final com.viaversion.viaversion.libs.gson.ReflectionAccessFilter BLOCK_ALL_ANDROID;
    public static final com.viaversion.viaversion.libs.gson.ReflectionAccessFilter BLOCK_ALL_PLATFORM;

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult check(java.lang.Class arg0);

}
