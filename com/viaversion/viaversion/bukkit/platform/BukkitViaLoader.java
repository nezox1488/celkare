package com.viaversion.viaversion.bukkit.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/platform/BukkitViaLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BukkitViaLoader implements com.viaversion.viaversion.api.platform.ViaPlatformLoader {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.ViaVersionPlugin plugin;
    private final java.util.Set listeners;
    private final java.util.Set tasks;
    private com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.HandItemCache handItemCache;

    // ========== МЕТОДЫ ==========

    public BukkitViaLoader(com.viaversion.viaversion.ViaVersionPlugin arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.listeners, com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.tasks, com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.plugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerListener(org.bukkit.event.Listener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.bukkit.Bukkit.getPluginManager, com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.storeListener, org.bukkit.plugin.PluginManager.registerEvents
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.plugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.bukkit.event.Listener storeListener(org.bukkit.event.Listener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void load() {
        // Байткод инструкций: 262
        // Строковые константы: "ViaVersion", "Could not load hitbox fix - pl...", "org.bukkit.event.entity.Entity..." и еще 4
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.UpdateListener.<init>, com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.registerListener, com.viaversion.viaversion.bukkit.listeners.JoinListener.<init>, org.bukkit.Bukkit.getPluginManager, org.bukkit.plugin.PluginManager.getPlugin и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_9, com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.handItemCache, com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.tasks, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_14, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unload() {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.bukkit.event.HandlerList.unregisterAll, java.util.Set.clear
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.listeners, com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.HandItemCache access$000(com.viaversion.viaversion.bukkit.platform.BukkitViaLoader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaLoader.handItemCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
