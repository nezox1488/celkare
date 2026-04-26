package com.viaversion.viaversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/BungeePlugin.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BungeePlugin extends net.md_5.bungee.api.plugin.Plugin implements com.viaversion.viaversion.api.platform.ViaServerProxyPlatform, net.md_5.bungee.api.plugin.Listener {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.bungee.service.ProtocolDetectorService protocolDetectorService;
    private com.viaversion.viaversion.bungee.platform.BungeeViaAPI api;
    private com.viaversion.viaversion.bungee.platform.BungeeViaConfig config;

    // ========== МЕТОДЫ ==========

    public BungeePlugin() {
        // Байткод инструкций: 8
        // Вызовы методов: net.md_5.bungee.api.plugin.Plugin.<init>, com.viaversion.viaversion.bungee.service.ProtocolDetectorService.<init>
        // Доступ к полям: com.viaversion.viaversion.BungeePlugin.protocolDetectorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onLoad() {
        // Байткод инструкций: 79
        // Строковые константы: "MINECRAFT_1_19_1", "      / \", "     /   \" и еще 5
        // Вызовы методов: java.lang.Class.getField, com.viaversion.viaversion.BungeePlugin.getLogger, java.util.logging.Logger.warning, com.viaversion.viaversion.bungee.platform.BungeeViaAPI.<init>, com.viaversion.viaversion.BungeePlugin.getDataFolder и другие...
        // Доступ к полям: com.viaversion.viaversion.BungeePlugin.api, com.viaversion.viaversion.BungeePlugin.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onEnable() {
        // Байткод инструкций: 11
        // Строковые константы: "ViaBackwards"
        // Вызовы методов: net.md_5.bungee.api.ProxyServer.getInstance, net.md_5.bungee.api.ProxyServer.getPluginManager, net.md_5.bungee.api.plugin.PluginManager.getPlugin, com.viaversion.viaversion.api.data.MappingDataLoader.enableMappingsCache, com.viaversion.viaversion.api.Via.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPlatformName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPlatformVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isProxy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getPluginVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getDescription, net.md_5.bungee.api.plugin.PluginDescription.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runAsync(java.lang.Runnable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getScheduler, net.md_5.bungee.api.scheduler.TaskScheduler.runAsync, com.viaversion.viaversion.bungee.platform.BungeeViaTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.runAsync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0, long arg1) {
        // Байткод инструкций: 14
        // Числовые константы: 50
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getScheduler, net.md_5.bungee.api.scheduler.TaskScheduler.schedule, com.viaversion.viaversion.bungee.platform.BungeeViaTask.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runRepeatingSync(java.lang.Runnable arg0, long arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 50
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getScheduler, net.md_5.bungee.api.scheduler.TaskScheduler.schedule, com.viaversion.viaversion.bungee.platform.BungeeViaTask.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.command.ViaCommandSender[] getOnlinePlayers() {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getPlayers, java.util.Collection.size, java.util.Collection.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendMessage(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getPlayer, net.md_5.bungee.api.connection.ProxiedPlayer.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean kickPlayer(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getPlayer, net.md_5.bungee.api.connection.ProxiedPlayer.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPluginEnabled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.ViaAPI getApi() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.BungeePlugin.api
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.bungee.platform.BungeeViaConfig getConf() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.BungeePlugin.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.configuration.ConfigurationProvider getConfigurationProvider() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.BungeePlugin.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onReload() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.JsonObject getDump() {
        // Байткод инструкций: 59
        // Строковые константы: "plugins", "servers"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.<init>, java.util.ArrayList.<init>, net.md_5.bungee.api.ProxyServer.getInstance, net.md_5.bungee.api.ProxyServer.getPluginManager, net.md_5.bungee.api.plugin.PluginManager.getPlugins и другие...
        // Доступ к полям: com.viaversion.viaversion.BungeePlugin.protocolDetectorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOldClientsAllowed() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection getUnsupportedSoftwareClasses() {
        // Байткод инструкций: 22
        // Строковые константы: "FlameCord", "dev._2lstudios.flamecord.Flame...", "You are using proxy software t..."
        // Вызовы методов: com.viaversion.viaversion.api.platform.ViaServerProxyPlatform.getUnsupportedSoftwareClasses, java.util.ArrayList.<init>, com.viaversion.viaversion.unsupported.UnsupportedServerSoftware$Builder.<init>, com.viaversion.viaversion.unsupported.UnsupportedServerSoftware$Builder.name, com.viaversion.viaversion.unsupported.UnsupportedServerSoftware$Builder.addClassName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasPlugin(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getProxy, net.md_5.bungee.api.ProxyServer.getPluginManager, net.md_5.bungee.api.plugin.PluginManager.getPlugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.bungee.service.ProtocolDetectorService protocolDetectorService() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.BungeePlugin.protocolDetectorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.ProtocolDetectorService protocolDetectorService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.protocolDetectorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.configuration.ViaVersionConfig getConf() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.BungeePlugin.getConf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
