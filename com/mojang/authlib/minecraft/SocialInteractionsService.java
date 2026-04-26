package com.mojang.authlib.minecraft;

// Декомпилировано с демаппингом из: com/mojang/authlib/minecraft/SocialInteractionsService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface SocialInteractionsService {

    // ========== МЕТОДЫ ==========

    public abstract boolean serversAllowed();

    public abstract boolean realmsAllowed();

    public abstract boolean chatAllowed();

    public abstract boolean telemetryAllowed();

    public abstract boolean isBlockedPlayer(java.util.UUID arg0);

}
