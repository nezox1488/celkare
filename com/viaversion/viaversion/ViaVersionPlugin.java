package com.viaversion.viaversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/ViaVersionPlugin.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ViaVersionPlugin extends org.bukkit.plugin.java.JavaPlugin implements com.viaversion.viaversion.api.platform.ViaPlatform {

    // ========== ПОЛЯ ==========
    private static com.viaversion.viaversion.ViaVersionPlugin instance;
    private final com.viaversion.viaversion.bukkit.commands.BukkitCommandHandler commandHandler;
    private final com.viaversion.viaversion.bukkit.platform.BukkitViaConfig conf;
    private final com.viaversion.viaversion.api.ViaAPI api;
    private final java.util.List queuedTasks;
    private final java.util.List asyncQueuedTasks;
    private final boolean protocolSupport;
    private boolean lateBind;

    // ========== МЕТОДЫ ==========

    public ViaVersionPlugin() {
        // Байткод инструкций: 61
        // Строковые константы: "ProtocolSupport"
        // Вызовы методов: org.bukkit.plugin.java.JavaPlugin.<init>, com.viaversion.viaversion.bukkit.platform.BukkitViaAPI.<init>, java.util.ArrayList.<init>, com.viaversion.viaversion.bukkit.commands.BukkitCommandHandler.<init>, com.viaversion.viaversion.bukkit.platform.BukkitViaInjector.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.api, com.viaversion.viaversion.ViaVersionPlugin.queuedTasks, com.viaversion.viaversion.ViaVersionPlugin.asyncQueuedTasks, com.viaversion.viaversion.ViaVersionPlugin.instance, com.viaversion.viaversion.ViaVersionPlugin.commandHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onLoad() {
        // Байткод инструкций: 52
        // Строковые константы: "ViaBackwards", "ViaVersion ", " is now loaded" и еще 2
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.getServer, org.bukkit.Server.getPluginManager, org.bukkit.plugin.PluginManager.getPlugin, com.viaversion.viaversion.api.data.MappingDataLoader.enableMappingsCache, com.viaversion.viaversion.api.Via.getManager и другие...
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.lateBind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onEnable() {
        // Байткод инструкций: 76
        // Строковые константы: "viaversion", "viaversion", "You have anti-xray on in your ..."
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.ViaManagerImpl.init, com.viaversion.viaversion.ViaVersionPlugin.getCommand, org.bukkit.command.PluginCommand.setExecutor, org.bukkit.command.PluginCommand.setTabCompleter и другие...
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.lateBind, com.viaversion.viaversion.ViaVersionPlugin.commandHandler, com.viaversion.viaversion.ViaVersionPlugin.conf, com.viaversion.viaversion.ViaVersionPlugin.queuedTasks, com.viaversion.viaversion.ViaVersionPlugin.asyncQueuedTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onDisable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.ViaManagerImpl.destroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPlatformName() {
        // Байткод инструкций: 3
        // Вызовы методов: org.bukkit.Bukkit.getServer, org.bukkit.Server.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPlatformVersion() {
        // Байткод инструкций: 3
        // Вызовы методов: org.bukkit.Bukkit.getServer, org.bukkit.Server.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPluginVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.getDescription, org.bukkit.plugin.PluginDescriptionFile.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runAsync(java.lang.Runnable arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.isPluginEnabled, com.viaversion.viaversion.ViaVersionPlugin.getServer, org.bukkit.Server.getScheduler, org.bukkit.scheduler.BukkitScheduler.runTaskAsynchronously, com.viaversion.viaversion.bukkit.platform.BukkitViaTask.<init>
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.asyncQueuedTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.isPluginEnabled, com.viaversion.viaversion.ViaVersionPlugin.getServer, org.bukkit.Server.getScheduler, org.bukkit.scheduler.BukkitScheduler.runTask, com.viaversion.viaversion.bukkit.platform.BukkitViaTask.<init>
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.queuedTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0, long arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.getServer, org.bukkit.Server.getScheduler, org.bukkit.scheduler.BukkitScheduler.runTaskLater, com.viaversion.viaversion.bukkit.platform.BukkitViaTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runRepeatingSync(java.lang.Runnable arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.getServer, org.bukkit.Server.getScheduler, org.bukkit.scheduler.BukkitScheduler.runTaskTimer, com.viaversion.viaversion.bukkit.platform.BukkitViaTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.command.ViaCommandSender[] getOnlinePlayers() {
        // Байткод инструкций: 29
        // Вызовы методов: org.bukkit.Bukkit.getOnlinePlayers, java.util.Collection.size, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendMessage(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.bukkit.Bukkit.getPlayer, org.bukkit.entity.Player.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean kickPlayer(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.bukkit.Bukkit.getPlayer, org.bukkit.entity.Player.kickPlayer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPluginEnabled() {
        // Байткод инструкций: 5
        // Строковые константы: "ViaVersion"
        // Вызовы методов: org.bukkit.Bukkit.getPluginManager, org.bukkit.plugin.PluginManager.getPlugin, org.bukkit.plugin.Plugin.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.configuration.ConfigurationProvider getConfigurationProvider() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.conf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onReload() {
        // Байткод инструкций: 36
        // Строковые константы: "ProtocolLib", "ViaVersion is already loaded, ...", "ViaVersion is already loaded, ..."
        // Вызовы методов: org.bukkit.Bukkit.getPluginManager, org.bukkit.plugin.PluginManager.getPlugin, com.viaversion.viaversion.ViaVersionPlugin.getLogger, java.util.logging.Logger.severe, org.bukkit.Bukkit.getOnlinePlayers
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.conf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.JsonObject getDump() {
        // Байткод инструкций: 55
        // Строковые константы: "plugins"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.<init>, java.util.ArrayList.<init>, org.bukkit.Bukkit.getPluginManager, org.bukkit.plugin.PluginManager.getPlugins, org.bukkit.plugin.Plugin.isEnabled и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOldClientsAllowed() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.protocolSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.bukkit.platform.BukkitViaConfig getConf() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.conf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.ViaAPI getApi() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.api
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Collection getUnsupportedSoftwareClasses() {
        // Байткод инструкций: 48
        // Строковые константы: "Yatopia", "You are using server software ...", "org.yatopiamc.yatopia.server.Y..." и еще 10
        // Вызовы методов: com.viaversion.viaversion.api.platform.ViaPlatform.getUnsupportedSoftwareClasses, java.util.ArrayList.<init>, com.viaversion.viaversion.unsupported.UnsupportedServerSoftware$Builder.<init>, com.viaversion.viaversion.unsupported.UnsupportedServerSoftware$Builder.name, com.viaversion.viaversion.unsupported.UnsupportedServerSoftware$Builder.reason
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasPlugin(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.getServer, org.bukkit.Server.getPluginManager, org.bukkit.plugin.PluginManager.getPlugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLateBind() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.lateBind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isProtocolSupport() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.protocolSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSpigot() {
        // Байткод инструкций: 13
        // Строковые константы: "org.spigotmc.SpigotConfig"
        // Вызовы методов: java.lang.Class.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.viaversion.viaversion.ViaVersionPlugin getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.ViaVersionPlugin.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.configuration.ViaVersionConfig getConf() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.getConf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
