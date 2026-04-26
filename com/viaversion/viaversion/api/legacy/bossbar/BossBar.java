package com.viaversion.viaversion.api.legacy.bossbar;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/legacy/bossbar/BossBar.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BossBar {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getTitle();

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar setTitle(java.lang.String arg0);

    public abstract float getHealth();

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar setHealth(float arg0);

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossColor getColor();

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar setColor(com.viaversion.viaversion.api.legacy.bossbar.BossColor arg0);

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossStyle getStyle();

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar setStyle(com.viaversion.viaversion.api.legacy.bossbar.BossStyle arg0);

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar addPlayer(java.util.UUID arg0);

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar addConnection(com.viaversion.viaversion.api.connection.UserConnection arg0);

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar removePlayer(java.util.UUID arg0);

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar removeConnection(com.viaversion.viaversion.api.connection.UserConnection arg0);

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar addFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0);

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar removeFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0);

    public abstract boolean hasFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0);

    public abstract java.util.Set getPlayers();

    public abstract java.util.Set getConnections();

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar show();

    public abstract com.viaversion.viaversion.api.legacy.bossbar.BossBar hide();

    public abstract boolean isVisible();

    public abstract java.util.UUID getId();

}
