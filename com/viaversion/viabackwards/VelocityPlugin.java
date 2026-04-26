package com.viaversion.viabackwards;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/VelocityPlugin.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityPlugin implements com.viaversion.viabackwards.api.ViaBackwardsPlatform {

    // ========== ПОЛЯ ==========
    private java.util.logging.Logger logger;
    private org.slf4j.Logger loggerSlf4j;
    private java.nio.file.Path configPath;

    // ========== МЕТОДЫ ==========

    public VelocityPlugin() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onProxyStart(com.velocitypowered.api.event.proxy.ProxyInitializeEvent arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.velocity.util.LoggerWrapper.<init>, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.addEnableListener
        // Доступ к полям: com.viaversion.viabackwards.VelocityPlugin.loggerSlf4j, com.viaversion.viabackwards.VelocityPlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.File getDataFolder() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.file.Path.toFile
        // Доступ к полям: com.viaversion.viabackwards.VelocityPlugin.configPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.logging.Logger getLogger() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.VelocityPlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$onProxyStart$0() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.VelocityPlugin.getDataFolder, com.viaversion.viabackwards.VelocityPlugin.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
