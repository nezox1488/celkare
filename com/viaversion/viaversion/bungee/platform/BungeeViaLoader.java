package com.viaversion.viaversion.bungee.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bungee/platform/BungeeViaLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BungeeViaLoader implements com.viaversion.viaversion.api.platform.ViaPlatformLoader {

    // ========== ПОЛЯ ==========
    private final java.util.Set listeners;
    private final java.util.Set tasks;
    private final com.viaversion.viaversion.BungeePlugin plugin;

    // ========== МЕТОДЫ ==========

    public BungeeViaLoader(com.viaversion.viaversion.BungeePlugin arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaLoader.listeners, com.viaversion.viaversion.bungee.platform.BungeeViaLoader.tasks, com.viaversion.viaversion.bungee.platform.BungeeViaLoader.plugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void registerListener(net.md_5.bungee.api.plugin.Listener arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Set.add, net.md_5.bungee.api.ProxyServer.getInstance, net.md_5.bungee.api.ProxyServer.getPluginManager, net.md_5.bungee.api.plugin.PluginManager.registerListener
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaLoader.listeners, com.viaversion.viaversion.bungee.platform.BungeeViaLoader.plugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void load() {
        // Байткод инструкций: 94
        // Вызовы методов: com.viaversion.viaversion.bungee.platform.BungeeViaLoader.registerListener, com.viaversion.viaversion.bungee.listeners.UpdateListener.<init>, com.viaversion.viaversion.bungee.handlers.BungeeServerHandler.<init>, com.viaversion.viaversion.api.Via.getAPI, com.viaversion.viaversion.api.ViaAPI.getServerVersion и другие...
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaLoader.plugin, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_9, com.viaversion.viaversion.bungee.platform.BungeeViaLoader.tasks, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unload() {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, net.md_5.bungee.api.ProxyServer.getInstance, net.md_5.bungee.api.ProxyServer.getPluginManager
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaLoader.listeners, com.viaversion.viaversion.bungee.platform.BungeeViaLoader.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$load$0() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.proxyPlatform, com.viaversion.viaversion.api.platform.ViaServerProxyPlatform.protocolDetectorService, com.viaversion.viaversion.api.platform.ProtocolDetectorService.probeAllServers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
