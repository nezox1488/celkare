package com.mojang.bridge.game;

// Декомпилировано с демаппингом из: com/mojang/bridge/game/PerformanceMetrics.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PerformanceMetrics {

    // ========== МЕТОДЫ ==========

    public abstract int getMinTime();

    public abstract int getMaxTime();

    public abstract int getAverageTime();

    public abstract int getSampleCount();

}
