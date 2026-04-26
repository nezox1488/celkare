package com.viaversion.viaversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/SpongePlugin.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongePlugin implements com.viaversion.viaversion.api.platform.ViaPlatform {

    // ========== ПОЛЯ ==========
    public static final net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer LEGACY_SERIALIZER;
    private final com.viaversion.viaversion.sponge.platform.SpongeViaAPI api;
    private final org.spongepowered.plugin.PluginContainer container;
    private final org.spongepowered.api.Game game;
    private final java.util.logging.Logger logger;
    private com.viaversion.viaversion.sponge.platform.SpongeViaConfig conf;
    private java.nio.file.Path configDir;

    // ========== МЕТОДЫ ==========

    SpongePlugin(org.spongepowered.plugin.PluginContainer arg0, org.spongepowered.api.Game arg1, org.apache.logging.log4j.Logger arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.sponge.platform.SpongeViaAPI.<init>, com.viaversion.viaversion.sponge.util.LoggerWrapper.<init>
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.api, com.viaversion.viaversion.SpongePlugin.container, com.viaversion.viaversion.SpongePlugin.game, com.viaversion.viaversion.SpongePlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void constructPlugin(org.spongepowered.api.event.lifecycle.ConstructPluginEvent arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "ViaVersion ", " is now loaded!"
        // Вызовы методов: java.nio.file.Path.toFile, com.viaversion.viaversion.sponge.platform.SpongeViaConfig.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.SpongePlugin.getPluginVersion
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.configDir, com.viaversion.viaversion.SpongePlugin.conf, com.viaversion.viaversion.SpongePlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onServerStart(org.spongepowered.api.event.lifecycle.StartingEngineEvent arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "viaversion", "viaver", "vvsponge" и еще 2
        // Вызовы методов: org.spongepowered.api.Sponge.server, org.spongepowered.api.Server.commandManager, org.spongepowered.api.command.manager.CommandManager.registrar, java.util.Optional.get, com.viaversion.viaversion.api.Via.getManager
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.container, com.viaversion.viaversion.SpongePlugin.game, com.viaversion.viaversion.SpongePlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onServerStop(org.spongepowered.api.event.lifecycle.StoppingEngineEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.ViaManagerImpl.destroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPlatformName() {
        // Байткод инструкций: 11
        // Строковые константы: "unknown"
        // Вызовы методов: org.spongepowered.api.Game.platform, org.spongepowered.api.Platform.container, org.spongepowered.plugin.PluginContainer.metadata, org.spongepowered.plugin.metadata.PluginMetadata.name, java.util.Optional.orElse
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.game, org.spongepowered.api.Platform$Component.IMPLEMENTATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPlatformVersion() {
        // Байткод инструкций: 9
        // Вызовы методов: org.spongepowered.api.Game.platform, org.spongepowered.api.Platform.container, org.spongepowered.plugin.PluginContainer.metadata, org.spongepowered.plugin.metadata.PluginMetadata.version, java.lang.Object.toString
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.game, org.spongepowered.api.Platform$Component.IMPLEMENTATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPluginVersion() {
        // Байткод инструкций: 6
        // Вызовы методов: org.spongepowered.plugin.PluginContainer.metadata, org.spongepowered.plugin.metadata.PluginMetadata.version, java.lang.Object.toString
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runAsync(java.lang.Runnable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.spongepowered.api.scheduler.Task.builder, org.spongepowered.api.scheduler.Task$Builder.plugin, org.spongepowered.api.scheduler.Task$Builder.execute, org.spongepowered.api.scheduler.Task$Builder.build, org.spongepowered.api.Game.asyncScheduler
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.container, com.viaversion.viaversion.SpongePlugin.game
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.spongepowered.api.scheduler.Task.builder, org.spongepowered.api.scheduler.Task$Builder.plugin, org.spongepowered.api.scheduler.Task$Builder.execute, org.spongepowered.api.scheduler.Task$Builder.build, org.spongepowered.api.Game.server
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.container, com.viaversion.viaversion.SpongePlugin.game
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0, long arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.spongepowered.api.scheduler.Task.builder, org.spongepowered.api.scheduler.Task$Builder.plugin, org.spongepowered.api.scheduler.Task$Builder.execute, org.spongepowered.api.util.Ticks.of, org.spongepowered.api.scheduler.Task$Builder.delay
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.container, com.viaversion.viaversion.SpongePlugin.game
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runRepeatingSync(java.lang.Runnable arg0, long arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.spongepowered.api.scheduler.Task.builder, org.spongepowered.api.scheduler.Task$Builder.plugin, org.spongepowered.api.scheduler.Task$Builder.execute, org.spongepowered.api.util.Ticks.of, org.spongepowered.api.scheduler.Task$Builder.interval
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.container, com.viaversion.viaversion.SpongePlugin.game
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.command.ViaCommandSender[] getOnlinePlayers() {
        // Байткод инструкций: 34
        // Вызовы методов: org.spongepowered.api.Game.server, org.spongepowered.api.Server.onlinePlayers, java.util.Collection.size, java.util.Collection.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.game
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendMessage(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.spongepowered.api.Game.server, org.spongepowered.api.Server.player, java.util.Optional.ifPresent
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.game
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean kickPlayer(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.spongepowered.api.Game.server, org.spongepowered.api.Server.player, java.util.Optional.map, java.lang.Boolean.valueOf, java.util.Optional.orElse
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.game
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

    public com.viaversion.viaversion.api.configuration.ConfigurationProvider getConfigurationProvider() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.conf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getDataFolder() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.file.Path.toFile
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.configDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onReload() {
        // Байткод инструкций: 5
        // Строковые константы: "ViaVersion is already loaded, ..."
        // Вызовы методов: java.util.logging.Logger.severe
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.JsonObject getDump() {
        // Байткод инструкций: 62
        // Строковые константы: "Unknown", "plugins"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.<init>, java.util.ArrayList.<init>, org.spongepowered.api.Game.pluginManager, org.spongepowered.api.plugin.PluginManager.plugins, java.util.Collection.iterator и другие...
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.game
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

    public boolean hasPlugin(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.spongepowered.api.Game.pluginManager, org.spongepowered.api.plugin.PluginManager.plugin, java.util.Optional.isPresent
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.game
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.sponge.platform.SpongeViaAPI getApi() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.api
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.sponge.platform.SpongeViaConfig getConf() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.conf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.logging.Logger getLogger() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.spongepowered.plugin.PluginContainer container() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.container
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.configuration.ViaVersionConfig getConf() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.SpongePlugin.getConf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.ViaAPI getApi() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.SpongePlugin.getApi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$kickPlayer$1(java.lang.String arg0, org.spongepowered.api.entity.living.player.server.ServerPlayer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection, net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize, org.spongepowered.api.entity.living.player.server.ServerPlayer.kick, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$sendMessage$0(java.lang.String arg0, org.spongepowered.api.entity.living.player.server.ServerPlayer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize, org.spongepowered.api.entity.living.player.server.ServerPlayer.sendMessage
        // Доступ к полям: com.viaversion.viaversion.SpongePlugin.LEGACY_SERIALIZER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
