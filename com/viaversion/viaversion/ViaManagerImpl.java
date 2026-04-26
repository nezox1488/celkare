package com.viaversion.viaversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/ViaManagerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ViaManagerImpl implements com.viaversion.viaversion.api.ViaManager {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.protocol.ProtocolManagerImpl protocolManager;
    private final com.viaversion.viaversion.api.connection.ConnectionManager connectionManager;
    private final com.viaversion.viaversion.api.debug.DebugHandler debugHandler;
    private final com.viaversion.viaversion.api.platform.providers.ViaProviders providers;
    private final com.viaversion.viaversion.api.platform.ViaPlatform platform;
    private final com.viaversion.viaversion.api.platform.ViaInjector injector;
    private final com.viaversion.viaversion.commands.ViaCommandHandler commandHandler;
    private final com.viaversion.viaversion.api.platform.ViaPlatformLoader loader;
    private final java.util.Set subPlatforms;
    private java.util.List enableListeners;
    private com.viaversion.viaversion.api.platform.PlatformTask mappingLoadingTask;
    private boolean debug;

    // ========== МЕТОДЫ ==========

    public ViaManagerImpl(com.viaversion.viaversion.api.platform.ViaPlatform arg0, com.viaversion.viaversion.api.platform.ViaInjector arg1, com.viaversion.viaversion.commands.ViaCommandHandler arg2, com.viaversion.viaversion.api.platform.ViaPlatformLoader arg3) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.protocol.ProtocolManagerImpl.<init>, com.viaversion.viaversion.connection.ConnectionManagerImpl.<init>, com.viaversion.viaversion.debug.DebugHandlerImpl.<init>, com.viaversion.viaversion.api.platform.providers.ViaProviders.<init>
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.protocolManager, com.viaversion.viaversion.ViaManagerImpl.connectionManager, com.viaversion.viaversion.ViaManagerImpl.debugHandler, com.viaversion.viaversion.ViaManagerImpl.providers, com.viaversion.viaversion.ViaManagerImpl.subPlatforms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.ViaManagerImpl$ViaManagerBuilder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.ViaManagerImpl$ViaManagerBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void init() {
        // Байткод инструкций: 73
        // Строковые константы: "ViaVersion", "ViaVersion failed to inject:", "ViaVersion"
        // Вызовы методов: java.lang.System.getProperty, com.viaversion.viaversion.api.platform.ViaPlatform.onReload, com.viaversion.viaversion.api.platform.ViaPlatform.getConf, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isCheckForUpdates, com.viaversion.viaversion.update.UpdateUtil.sendUpdateMessage и другие...
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.platform, com.viaversion.viaversion.ViaManagerImpl.injector, com.viaversion.viaversion.ViaManagerImpl.protocolManager, com.viaversion.viaversion.ViaManagerImpl.enableListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onServerLoaded() {
        // Байткод инструкций: 182
        // Строковые константы: "ViaVersion detected lowest sup...", "Highest supported version by t...", "Supported version range: " и еще 7
        // Числовые константы: 10
        // Вызовы методов: com.viaversion.viaversion.protocol.ProtocolManagerImpl.getServerProtocolVersion, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.isKnown, com.viaversion.viaversion.ViaManagerImpl.loadServerProtocol, com.viaversion.viaversion.api.platform.ViaPlatform.isProxy, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger и другие...
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.protocolManager, com.viaversion.viaversion.ViaManagerImpl.platform, com.viaversion.viaversion.ViaManagerImpl.debug, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_12_2, com.viaversion.viaversion.ViaManagerImpl.loader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadServerProtocol() {
        // Байткод инструкций: 49
        // Строковые константы: "ViaVersion failed to get the s..."
        // Вызовы методов: com.viaversion.viaversion.api.platform.ViaInjector.getServerProtocolVersion, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getProtocol, com.viaversion.viaversion.api.platform.ViaPlatform.isProxy, com.viaversion.viaversion.api.platform.ViaInjector.getServerProtocolVersions, com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet.firstInt
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.injector, com.viaversion.viaversion.ViaManagerImpl.platform, com.viaversion.viaversion.ViaManagerImpl.protocolManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void destroy() {
        // Байткод инструкций: 25
        // Строковые константы: "ViaVersion is disabling, if th...", "ViaVersion failed to uninject:"
        // Вызовы методов: com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.info, com.viaversion.viaversion.api.platform.ViaInjector.uninject, java.util.logging.Logger.severe, java.lang.Exception.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.platform, com.viaversion.viaversion.ViaManagerImpl.injector, com.viaversion.viaversion.ViaManagerImpl.loader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void checkJavaVersion() {
        // Байткод инструкций: 72
        // Строковые константы: "java.version", "(?:1\.)?(\d+)", "Failed to determine Java versi..." и еще 3
        // Вызовы методов: java.lang.System.getProperty, java.util.regex.Pattern.compile, java.util.regex.Pattern.matcher, java.util.regex.Matcher.find, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger и другие...
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void unsupportedSoftwareWarning() {
        // Байткод инструкций: 82
        // Строковые константы: "******************************...", "You are using unsupported soft...", "" и еще 5
        // Вызовы методов: com.viaversion.viaversion.api.platform.ViaPlatform.getUnsupportedSoftwareClasses, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.platform.UnsupportedSoftware.findMatch и другие...
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.platform.ViaPlatform getPlatform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.connection.ConnectionManager getConnectionManager() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.connectionManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.ProtocolManager getProtocolManager() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.protocolManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.providers.ViaProviders getProviders() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.providers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.debug.DebugHandler debugHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.debugHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.ViaInjector getInjector() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.injector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.commands.ViaCommandHandler getCommandHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.commandHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.platform.ViaPlatformLoader getLoader() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.loader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getSubPlatforms() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.subPlatforms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addEnableListener(java.lang.Runnable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.enableListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.command.ViaVersionCommand getCommandHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.ViaManagerImpl.getCommandHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$onServerLoaded$0() {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.protocol.ProtocolManagerImpl.checkForMappingCompletion, com.viaversion.viaversion.api.platform.PlatformTask.cancel
        // Доступ к полям: com.viaversion.viaversion.ViaManagerImpl.protocolManager, com.viaversion.viaversion.ViaManagerImpl.mappingLoadingTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
