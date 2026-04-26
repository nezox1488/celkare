package com.viaversion.viabackwards.api;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/ViaBackwardsPlatform.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaBackwardsPlatform {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MINIMUM_VV_VERSION = "4.5.0";
    public static final java.lang.String IMPL_VERSION = "git-ViaBackwards-4.5.1:01cdc44";

    // ========== МЕТОДЫ ==========

    public void init(java.io.File arg0) {
        // Байткод инструкций: 238
        // Строковые константы: "config.yml", "git-ViaBackwards-4.5.1:01cdc44", "Loading translations..."
        // Вызовы методов: java.io.File.<init>, com.viaversion.viabackwards.ViaBackwardsConfig.<init>, com.viaversion.viabackwards.ViaBackwardsConfig.reloadConfig, com.viaversion.viabackwards.ViaBackwards.init, com.viaversion.viabackwards.api.ViaBackwardsPlatform.isOutdated и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_9_3, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_10, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_11, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_11_1, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.logging.Logger getLogger();

    public boolean isOutdated() {
        // Байткод инструкций: 44
        // Строковые константы: "4.5.0--", "==============================...", "YOUR VIAVERSION IS OUTDATED" и еще 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getPluginVersion, com.viaversion.viaversion.update.Version.<init>, com.viaversion.viaversion.update.Version.compareTo, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOutdatedPostLoad() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract void disable();

    public abstract java.io.File getDataFolder();

}
