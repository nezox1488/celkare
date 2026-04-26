package com.mojang.authlib;

// Декомпилировано с демаппингом из: com/mojang/authlib/AuthenticationService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface AuthenticationService {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.authlib.UserAuthentication createUserAuthentication(com.mojang.authlib.Agent arg0);

    public abstract com.mojang.authlib.minecraft.MinecraftSessionService createMinecraftSessionService();

    public abstract com.mojang.authlib.GameProfileRepository createProfileRepository();

}
