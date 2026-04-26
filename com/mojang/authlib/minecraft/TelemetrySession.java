package com.mojang.authlib.minecraft;

// Декомпилировано с демаппингом из: com/mojang/authlib/minecraft/TelemetrySession.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TelemetrySession {

    // ========== ПОЛЯ ==========
    public static final com.mojang.authlib.minecraft.TelemetrySession DISABLED;

    // ========== МЕТОДЫ ==========

    public abstract boolean isEnabled();

    public abstract com.mojang.authlib.minecraft.TelemetryPropertyContainer globalProperties();

    public abstract void eventSetupFunction(java.util.function.Consumer arg0);

    public abstract com.mojang.authlib.minecraft.TelemetryEvent createNewEvent(java.lang.String arg0);

}
