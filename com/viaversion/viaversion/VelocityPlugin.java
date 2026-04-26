package com.viaversion.viaversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/VelocityPlugin.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityPlugin implements com.viaversion.viaversion.api.platform.ViaServerProxyPlatform {

    // ========== ПОЛЯ ==========
    public static final net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer COMPONENT_SERIALIZER;
    public static com.velocitypowered.api.proxy.ProxyServer PROXY;
    private com.velocitypowered.api.proxy.ProxyServer proxy;
    private org.slf4j.Logger loggerslf4j;
    private java.nio.file.Path configDir;
    private final com.viaversion.viaversion.velocity.service.ProtocolDetectorService protocolDetectorService;
    private com.viaversion.viaversion.velocity.platform.VelocityViaAPI api;
    private java.util.logging.Logger logger;
    private com.viaversion.viaversion.velocity.platform.VelocityViaConfig conf;

    // ========== МЕТОДЫ ==========

    public VelocityPlugin() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.velocity.service.ProtocolDetectorService.<init>
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.protocolDetectorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onProxyInit(com.velocitypowered.api.event.proxy.ProxyInitializeEvent arg0) {
        // Байткод инструкций: 95
        // Строковые константы: "      / \", "     /   \", "    /  |  \" и еще 8
        // Вызовы методов: com.viaversion.viaversion.VelocityPlugin.hasConnectionEvent, org.slf4j.Logger.error, com.viaversion.viaversion.velocity.command.VelocityCommandHandler.<init>, com.velocitypowered.api.proxy.ProxyServer.getCommandManager, com.velocitypowered.api.command.CommandManager.register и другие...
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.loggerslf4j, com.viaversion.viaversion.VelocityPlugin.proxy, com.viaversion.viaversion.VelocityPlugin.PROXY, com.viaversion.viaversion.VelocityPlugin.api, com.viaversion.viaversion.VelocityPlugin.configDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onProxyLateInit(com.velocitypowered.api.event.proxy.ProxyInitializeEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.ViaManagerImpl.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPlatformName() {
        // Байткод инструкций: 12
        // Строковые константы: "Velocity"
        // Вызовы методов: java.lang.Class.getPackage, java.lang.Package.getImplementationTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPlatformVersion() {
        // Байткод инструкций: 12
        // Строковые константы: "Unknown"
        // Вызовы методов: java.lang.Class.getPackage, java.lang.Package.getImplementationVersion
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
        // Байткод инструкций: 2
        // Строковые константы: "4.5.1"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runAsync(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.VelocityPlugin.runSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.VelocityPlugin.runSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runSync(java.lang.Runnable arg0, long arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 50
        // Вызовы методов: com.velocitypowered.api.proxy.ProxyServer.getScheduler, com.velocitypowered.api.scheduler.Scheduler.buildTask, com.velocitypowered.api.scheduler.Scheduler$TaskBuilder.delay, com.velocitypowered.api.scheduler.Scheduler$TaskBuilder.schedule, com.viaversion.viaversion.velocity.platform.VelocityViaTask.<init>
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.PlatformTask runRepeatingSync(java.lang.Runnable arg0, long arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 50
        // Вызовы методов: com.velocitypowered.api.proxy.ProxyServer.getScheduler, com.velocitypowered.api.scheduler.Scheduler.buildTask, com.velocitypowered.api.scheduler.Scheduler$TaskBuilder.repeat, com.velocitypowered.api.scheduler.Scheduler$TaskBuilder.schedule, com.viaversion.viaversion.velocity.platform.VelocityViaTask.<init>
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.command.ViaCommandSender[] getOnlinePlayers() {
        // Байткод инструкций: 9
        // Вызовы методов: com.velocitypowered.api.proxy.ProxyServer.getAllPlayers, java.util.Collection.stream, java.util.stream.Stream.map, java.util.stream.Stream.toArray
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendMessage(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.velocitypowered.api.proxy.ProxyServer.getPlayer, java.util.Optional.ifPresent
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean kickPlayer(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.velocitypowered.api.proxy.ProxyServer.getPlayer, java.util.Optional.map, java.lang.Boolean.valueOf, java.util.Optional.orElse, java.lang.Boolean.booleanValue
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY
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
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.conf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getDataFolder() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.file.Path.toFile
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.configDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.velocity.platform.VelocityViaAPI getApi() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.api
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.velocity.platform.VelocityViaConfig getConf() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.conf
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
        // Байткод инструкций: 76
        // Строковые константы: "Unknown Version", "Unknown", "plugins" и еще 1
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.<init>, java.util.ArrayList.<init>, com.velocitypowered.api.proxy.ProxyServer.getPluginManager, com.velocitypowered.api.plugin.PluginManager.getPlugins, java.util.Collection.iterator и другие...
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY, com.viaversion.viaversion.VelocityPlugin.protocolDetectorService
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
        // Вызовы методов: com.velocitypowered.api.proxy.ProxyServer.getPluginManager, com.velocitypowered.api.plugin.PluginManager.getPlugin, java.util.Optional.isPresent
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.logging.Logger getLogger() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.velocity.service.ProtocolDetectorService protocolDetectorService() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.protocolDetectorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean hasConnectionEvent() {
        // Байткод инструкций: 11
        // Строковые константы: "com.velocitypowered.proxy.prot..."
        // Вызовы методов: java.lang.Class.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.platform.ProtocolDetectorService protocolDetectorService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.VelocityPlugin.protocolDetectorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.configuration.ViaVersionConfig getConf() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.VelocityPlugin.getConf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.ViaAPI getApi() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.VelocityPlugin.getApi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$kickPlayer$2(java.lang.String arg0, com.velocitypowered.api.proxy.Player arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection, net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize, com.velocitypowered.api.proxy.Player.disconnect, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$sendMessage$1(java.lang.String arg0, com.velocitypowered.api.proxy.Player arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize, com.velocitypowered.api.proxy.Player.sendMessage
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.COMPONENT_SERIALIZER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.api.command.ViaCommandSender[] lambda$getOnlinePlayers$0(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
