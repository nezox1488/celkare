package com.viaversion.viaversion.bungee.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bungee/platform/BungeeViaConfig.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BungeeViaConfig extends com.viaversion.viaversion.configuration.AbstractViaConfig {

    // ========== ПОЛЯ ==========
    private static final java.util.List UNSUPPORTED;
    private int bungeePingInterval;
    private boolean bungeePingSave;
    private java.util.Map bungeeServerProtocols;

    // ========== МЕТОДЫ ==========

    public BungeeViaConfig(java.io.File arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "config.yml"
        // Вызовы методов: java.io.File.<init>, com.viaversion.viaversion.configuration.AbstractViaConfig.<init>, com.viaversion.viaversion.bungee.platform.BungeeViaConfig.reloadConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void loadFields() {
        // Байткод инструкций: 25
        // Строковые константы: "bungee-ping-interval", "bungee-ping-save", "bungee-servers"
        // Вызовы методов: com.viaversion.viaversion.configuration.AbstractViaConfig.loadFields, com.viaversion.viaversion.bungee.platform.BungeeViaConfig.getInt, com.viaversion.viaversion.bungee.platform.BungeeViaConfig.getBoolean, java.util.HashMap.<init>, com.viaversion.viaversion.bungee.platform.BungeeViaConfig.get
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaConfig.bungeePingInterval, com.viaversion.viaversion.bungee.platform.BungeeViaConfig.bungeePingSave, com.viaversion.viaversion.bungee.platform.BungeeViaConfig.bungeeServerProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleConfig(java.util.Map arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "bungee-servers", "bungee-servers", "default" и еще 2
        // Вызовы методов: java.util.Map.get, java.util.HashMap.<init>, java.util.Map.entrySet, java.util.HashSet.<init>, java.util.HashSet.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getUnsupportedOptions() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaConfig.UNSUPPORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isItemCache() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNMSPlayerTicking() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getBungeePingInterval() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaConfig.bungeePingInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isBungeePingSave() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaConfig.bungeePingSave
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getBungeeServerProtocols() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaConfig.bungeeServerProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
