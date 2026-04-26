package de.gerrygames.viarewind;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/VelocityPlugin.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityPlugin implements de.gerrygames.viarewind.api.ViaRewindPlatform {

    // ========== ПОЛЯ ==========
    private java.util.logging.Logger logger;
    private org.slf4j.Logger loggerSlf4j;
    private java.nio.file.Path configDir;

    // ========== МЕТОДЫ ==========

    public VelocityPlugin() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onProxyStart(com.velocitypowered.api.event.proxy.ProxyInitializeEvent arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "config.yml"
        // Вызовы методов: com.viaversion.viaversion.sponge.util.LoggerWrapper.<init>, java.nio.file.Path.resolve, java.nio.file.Path.toFile, de.gerrygames.viarewind.api.ViaRewindConfigImpl.<init>, de.gerrygames.viarewind.api.ViaRewindConfigImpl.reloadConfig
        // Доступ к полям: de.gerrygames.viarewind.VelocityPlugin.loggerSlf4j, de.gerrygames.viarewind.VelocityPlugin.logger, de.gerrygames.viarewind.VelocityPlugin.configDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.logging.Logger getLogger() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.VelocityPlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
