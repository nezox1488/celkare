package com.mojang.bridge.game;

// Декомпилировано с демаппингом из: com/mojang/bridge/game/GameVersion.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface GameVersion {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getId();

    public abstract java.lang.String getName();

    public abstract java.lang.String getReleaseTarget();

    public abstract int getWorldVersion();

    public abstract int getProtocolVersion();

    public abstract int getPackVersion();

    public abstract java.util.Date getBuildTime();

    public abstract boolean isStable();

}
