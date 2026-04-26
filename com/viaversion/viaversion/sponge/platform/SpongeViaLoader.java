package com.viaversion.viaversion.sponge.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/sponge/platform/SpongeViaLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongeViaLoader implements com.viaversion.viaversion.api.platform.ViaPlatformLoader {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.SpongePlugin plugin;
    private final java.util.Set listeners;
    private final java.util.Set tasks;

    // ========== МЕТОДЫ ==========

    public SpongeViaLoader(com.viaversion.viaversion.SpongePlugin arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>
        // Доступ к полям: com.viaversion.viaversion.sponge.platform.SpongeViaLoader.listeners, com.viaversion.viaversion.sponge.platform.SpongeViaLoader.tasks, com.viaversion.viaversion.sponge.platform.SpongeViaLoader.plugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void registerListener(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.spongepowered.api.Sponge.eventManager, com.viaversion.viaversion.SpongePlugin.container, com.viaversion.viaversion.sponge.platform.SpongeViaLoader.storeListener, org.spongepowered.api.event.EventManager.registerListeners
        // Доступ к полям: com.viaversion.viaversion.sponge.platform.SpongeViaLoader.plugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object storeListener(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.sponge.platform.SpongeViaLoader.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void load() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.sponge.listeners.UpdateListener.<init>, com.viaversion.viaversion.sponge.platform.SpongeViaLoader.registerListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unload() {
        // Байткод инструкций: 19
        // Вызовы методов: org.spongepowered.api.Sponge.eventManager, java.lang.Object.getClass, java.util.Set.forEach, java.util.Set.clear
        // Доступ к полям: com.viaversion.viaversion.sponge.platform.SpongeViaLoader.listeners, com.viaversion.viaversion.sponge.platform.SpongeViaLoader.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
