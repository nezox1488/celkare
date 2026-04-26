package com.viaversion.viaversion.velocity.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/platform/VelocityViaConfig.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityViaConfig extends com.viaversion.viaversion.configuration.AbstractViaConfig {

    // ========== ПОЛЯ ==========
    private static final java.util.List UNSUPPORTED;
    private int velocityPingInterval;
    private boolean velocityPingSave;
    private java.util.Map velocityServerProtocols;

    // ========== МЕТОДЫ ==========

    public VelocityViaConfig(java.io.File arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "config.yml"
        // Вызовы методов: java.io.File.<init>, com.viaversion.viaversion.configuration.AbstractViaConfig.<init>, com.viaversion.viaversion.velocity.platform.VelocityViaConfig.reloadConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void loadFields() {
        // Байткод инструкций: 25
        // Строковые константы: "velocity-ping-interval", "velocity-ping-save", "velocity-servers"
        // Вызовы методов: com.viaversion.viaversion.configuration.AbstractViaConfig.loadFields, com.viaversion.viaversion.velocity.platform.VelocityViaConfig.getInt, com.viaversion.viaversion.velocity.platform.VelocityViaConfig.getBoolean, java.util.HashMap.<init>, com.viaversion.viaversion.velocity.platform.VelocityViaConfig.get
        // Доступ к полям: com.viaversion.viaversion.velocity.platform.VelocityViaConfig.velocityPingInterval, com.viaversion.viaversion.velocity.platform.VelocityViaConfig.velocityPingSave, com.viaversion.viaversion.velocity.platform.VelocityViaConfig.velocityServerProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleConfig(java.util.Map arg0) {
        // Байткод инструкций: 97
        // Строковые константы: "velocity-servers", "velocity-servers", "default" и еще 2
        // Вызовы методов: java.util.Map.get, java.util.HashMap.<init>, java.util.Map.entrySet, java.util.HashSet.<init>, java.util.HashSet.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getUnsupportedOptions() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.velocity.platform.VelocityViaConfig.UNSUPPORTED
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

    public int getVelocityPingInterval() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.velocity.platform.VelocityViaConfig.velocityPingInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isVelocityPingSave() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.velocity.platform.VelocityViaConfig.velocityPingSave
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getVelocityServerProtocols() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.velocity.platform.VelocityViaConfig.velocityServerProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
