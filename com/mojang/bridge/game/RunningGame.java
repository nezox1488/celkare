package com.mojang.bridge.game;

// Декомпилировано с демаппингом из: com/mojang/bridge/game/RunningGame.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface RunningGame {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.bridge.game.GameVersion getVersion();

    public abstract com.mojang.bridge.game.Language getSelectedLanguage();

    public abstract com.mojang.bridge.game.GameSession getCurrentSession();

    public abstract com.mojang.bridge.game.PerformanceMetrics getPerformanceMetrics();

    public abstract void setSessionEventListener(com.mojang.bridge.launcher.SessionEventListener arg0);

}
