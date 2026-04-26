package com.viaversion.viaversion.bungee.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bungee/handlers/BungeeServerHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BungeeServerHandler implements net.md_5.bungee.api.plugin.Listener {

    // ========== ПОЛЯ ==========
    private static java.lang.reflect.Method getHandshake;
    private static java.lang.reflect.Method getRegisteredChannels;
    private static java.lang.reflect.Method getBrandMessage;
    private static java.lang.reflect.Method setProtocol;
    private static java.lang.reflect.Method getEntityMap;
    private static java.lang.reflect.Method setVersion;
    private static java.lang.reflect.Field entityRewrite;
    private static java.lang.reflect.Field channelWrapper;

    // ========== МЕТОДЫ ==========

    public BungeeServerHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onServerConnect(net.md_5.bungee.api.event.ServerConnectEvent arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: net.md_5.bungee.api.event.ServerConnectEvent.isCancelled, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, net.md_5.bungee.api.event.ServerConnectEvent.getPlayer, net.md_5.bungee.api.connection.ProxiedPlayer.getUniqueId и другие...
        // Доступ к полям: com.viaversion.viaversion.bungee.handlers.BungeeServerHandler.getHandshake, com.viaversion.viaversion.bungee.handlers.BungeeServerHandler.setProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onServerConnected(net.md_5.bungee.api.event.ServerConnectedEvent arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, net.md_5.bungee.api.event.ServerConnectedEvent.getPlayer, net.md_5.bungee.api.connection.ProxiedPlayer.getUniqueId, com.viaversion.viaversion.api.connection.ConnectionManager.getConnectedClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onServerSwitch(net.md_5.bungee.api.event.ServerSwitchEvent arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, net.md_5.bungee.api.event.ServerSwitchEvent.getPlayer, net.md_5.bungee.api.connection.ProxiedPlayer.getUniqueId, com.viaversion.viaversion.api.connection.ConnectionManager.getConnectedClient и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkServerChange(net.md_5.bungee.api.event.ServerConnectedEvent arg0, com.viaversion.viaversion.api.connection.UserConnection arg1) throws java.lang.Exception {
        // Байткод инструкций: 422
        // Строковые константы: "viaversion"
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.bungee.storage.BungeeStorage.getPlayer, net.md_5.bungee.api.event.ServerConnectedEvent.getServer, net.md_5.bungee.api.connection.Server.getInfo и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_8, com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.BOSSBAR, com.viaversion.viaversion.api.type.Type.UUID, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
