package com.mojang.authlib.minecraft;

// Декомпилировано с демаппингом из: com/mojang/authlib/minecraft/MinecraftSessionService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MinecraftSessionService {

    // ========== МЕТОДЫ ==========

    public abstract void joinServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1, java.lang.String arg2) throws com.mojang.authlib.exceptions.AuthenticationException;

    public abstract com.mojang.authlib.GameProfile hasJoinedServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException;

    public abstract com.mojang.authlib.GameProfile hasJoinedServer(com.mojang.authlib.GameProfile arg0, java.lang.String arg1, java.net.InetAddress arg2) throws com.mojang.authlib.exceptions.AuthenticationUnavailableException;

    public abstract java.util.Map getTextures(com.mojang.authlib.GameProfile arg0, boolean arg1) throws com.mojang.authlib.minecraft.InsecurePublicKeyException;

    public abstract com.mojang.authlib.GameProfile fillProfileProperties(com.mojang.authlib.GameProfile arg0, boolean arg1);

    public abstract java.lang.String getSecurePropertyValue(com.mojang.authlib.properties.Property arg0) throws com.mojang.authlib.minecraft.InsecurePublicKeyException;

}
