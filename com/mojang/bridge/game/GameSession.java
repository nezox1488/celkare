package com.mojang.bridge.game;

// Декомпилировано с демаппингом из: com/mojang/bridge/game/GameSession.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface GameSession {

    // ========== МЕТОДЫ ==========

    public abstract int getPlayerCount();

    public abstract boolean isRemoteServer();

    public abstract java.lang.String getDifficulty();

    public abstract java.lang.String getGameMode();

    public abstract java.util.UUID getSessionId();

}
