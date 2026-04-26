package com.mojang.authlib.minecraft;

// Декомпилировано с демаппингом из: com/mojang/authlib/minecraft/UserApiService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface UserApiService implements com.mojang.authlib.minecraft.SocialInteractionsService {

    // ========== ПОЛЯ ==========
    public static final com.mojang.authlib.minecraft.UserApiService$UserProperties OFFLINE_PROPERTIES;
    public static final com.mojang.authlib.minecraft.UserApiService OFFLINE;

    // ========== МЕТОДЫ ==========

    public abstract boolean serversAllowed();

    public abstract boolean realmsAllowed();

    public abstract boolean chatAllowed();

    public abstract boolean telemetryAllowed();

    public abstract com.mojang.authlib.minecraft.UserApiService$UserProperties properties();

    public abstract boolean isBlockedPlayer(java.util.UUID arg0);

    public abstract void refreshBlockList();

    public abstract com.mojang.authlib.minecraft.TelemetrySession newTelemetrySession(java.util.concurrent.Executor arg0);

    public abstract com.mojang.authlib.yggdrasil.response.KeyPairResponse getKeyPair();

    public abstract void reportAbuse(com.mojang.authlib.yggdrasil.request.AbuseReportRequest arg0);

    public abstract boolean canSendReports();

    public abstract com.mojang.authlib.minecraft.report.AbuseReportLimits getAbuseReportLimits();

}
