package com.viaversion.viaversion.bukkit.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/platform/BukkitViaConfig.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BukkitViaConfig extends com.viaversion.viaversion.configuration.AbstractViaConfig {

    // ========== ПОЛЯ ==========
    private static final java.util.List UNSUPPORTED;
    private boolean antiXRay;
    private boolean quickMoveActionFix;
    private boolean hitboxFix1_9;
    private boolean hitboxFix1_14;
    private java.lang.String blockConnectionMethod;

    // ========== МЕТОДЫ ==========

    public BukkitViaConfig() {
        // Байткод инструкций: 12
        // Строковые константы: "config.yml"
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, org.bukkit.plugin.Plugin.getDataFolder, java.io.File.<init>, com.viaversion.viaversion.configuration.AbstractViaConfig.<init>, com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.reloadConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void loadFields() {
        // Байткод инструкций: 33
        // Строковые константы: "anti-xray-patch", "quick-move-action-fix", "change-1_9-hitbox" и еще 3
        // Вызовы методов: com.viaversion.viaversion.configuration.AbstractViaConfig.loadFields, com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.getBoolean, com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.getString
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.antiXRay, com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.quickMoveActionFix, com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.hitboxFix1_9, com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.hitboxFix1_14, com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.blockConnectionMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleConfig(java.util.Map arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAntiXRay() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.antiXRay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_12QuickMoveActionFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.quickMoveActionFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_9HitboxFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.hitboxFix1_9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_14HitboxFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.hitboxFix1_14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getBlockConnectionMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.blockConnectionMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getUnsupportedOptions() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaConfig.UNSUPPORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
