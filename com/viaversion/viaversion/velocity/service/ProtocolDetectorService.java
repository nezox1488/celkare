package com.viaversion.viaversion.velocity.service;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/service/ProtocolDetectorService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ProtocolDetectorService extends com.viaversion.viaversion.platform.AbstractProtocolDetectorService {

    // ========== МЕТОДЫ ==========

    public ProtocolDetectorService() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.platform.AbstractProtocolDetectorService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void probeAllServers() {
        // Байткод инструкций: 59
        // Вызовы методов: com.velocitypowered.api.proxy.ProxyServer.getAllServers, java.util.Collection.size, java.util.HashSet.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY, com.viaversion.viaversion.velocity.service.ProtocolDetectorService.lock, com.viaversion.viaversion.velocity.service.ProtocolDetectorService.detectedProtocolIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void probeServer(com.velocitypowered.api.proxy.server.RegisteredServer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.velocitypowered.api.proxy.server.RegisteredServer.getServerInfo, com.velocitypowered.api.proxy.server.ServerInfo.getName, com.velocitypowered.api.proxy.server.RegisteredServer.ping, java.util.concurrent.CompletableFuture.thenAccept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map configuredServers() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.velocity.platform.VelocityViaConfig.getVelocityServerProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int lowestSupportedProtocolVersion() {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getInjector, com.viaversion.viaversion.api.platform.ViaInjector.getServerProtocolVersion, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getProtocol, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion
        // Доступ к полям: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lambda$probeServer$0(java.lang.String arg0, com.velocitypowered.api.proxy.server.ServerPing arg1) {
        // Байткод инструкций: 81
        // Вызовы методов: com.velocitypowered.api.proxy.server.ServerPing.getVersion, com.viaversion.viaversion.velocity.service.ProtocolDetectorService.serverProtocolVersion, com.velocitypowered.api.proxy.server.ServerPing$Version.getProtocol, com.viaversion.viaversion.velocity.service.ProtocolDetectorService.setProtocolVersion, com.viaversion.viaversion.api.Via.getConfig и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
