package com.viaversion.viaversion.bungee.service;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bungee/service/ProtocolDetectorService.class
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

    public void probeServer(net.md_5.bungee.api.config.ServerInfo arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: net.md_5.bungee.api.config.ServerInfo.getName, net.md_5.bungee.api.config.ServerInfo.ping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void probeAllServers() {
        // Байткод инструкций: 59
        // Вызовы методов: net.md_5.bungee.api.ProxyServer.getInstance, net.md_5.bungee.api.ProxyServer.getServers, java.util.Map.values, java.util.Collection.size, java.util.HashSet.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.bungee.service.ProtocolDetectorService.lock, com.viaversion.viaversion.bungee.service.ProtocolDetectorService.detectedProtocolIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map configuredServers() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.bungee.platform.BungeeViaConfig.getBungeeServerProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int lowestSupportedProtocolVersion() {
        // Байткод инструкций: 2
        // Вызовы методов: com.viaversion.viaversion.bungee.providers.BungeeVersionProvider.getLowestSupportedVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lambda$probeServer$0(java.lang.String arg0, net.md_5.bungee.api.ServerPing arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 85
        // Вызовы методов: net.md_5.bungee.api.ServerPing.getVersion, net.md_5.bungee.api.ServerPing$Protocol.getProtocol, com.viaversion.viaversion.bungee.service.ProtocolDetectorService.serverProtocolVersion, com.viaversion.viaversion.bungee.service.ProtocolDetectorService.setProtocolVersion, com.viaversion.viaversion.api.Via.getConfig и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
