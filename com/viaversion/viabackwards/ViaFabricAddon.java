package com.viaversion.viabackwards;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/ViaFabricAddon.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ViaFabricAddon implements com.viaversion.viabackwards.api.ViaBackwardsPlatform, java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final java.util.logging.Logger logger;
    private java.io.File configDir;

    // ========== МЕТОДЫ ==========

    public ViaFabricAddon() {
        // Байткод инструкций: 10
        // Строковые константы: "ViaBackwards"
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.LogManager.getLogger, com.viaversion.viabackwards.fabric.util.LoggerWrapper.<init>
        // Доступ к полям: com.viaversion.viabackwards.ViaFabricAddon.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 14
        // Строковые константы: "ViaBackwards"
        // Вызовы методов: net.fabricmc.loader.api.FabricLoader.getInstance, net.fabricmc.loader.api.FabricLoader.getConfigDir, java.nio.file.Path.resolve, java.nio.file.Path.toFile, com.viaversion.viabackwards.ViaFabricAddon.getDataFolder
        // Доступ к полям: com.viaversion.viabackwards.ViaFabricAddon.configDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.File getDataFolder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.ViaFabricAddon.configDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.logging.Logger getLogger() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.ViaFabricAddon.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
