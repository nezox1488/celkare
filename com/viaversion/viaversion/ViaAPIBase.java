package com.viaversion.viaversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/ViaAPIBase.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ViaAPIBase implements com.viaversion.viaversion.api.ViaAPI {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.legacy.LegacyAPI legacy;

    // ========== МЕТОДЫ ==========

    public ViaAPIBase() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.legacy.LegacyAPI.<init>
        // Доступ к полям: com.viaversion.viaversion.ViaAPIBase.legacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion getServerVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProtocolManager, com.viaversion.viaversion.api.protocol.ProtocolManager.getServerProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPlayerVersion(java.util.UUID arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, com.viaversion.viaversion.api.connection.ConnectionManager.getConnectedClient, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getVersion() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getPluginVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInjected(java.util.UUID arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, com.viaversion.viaversion.api.connection.ConnectionManager.isClientConnected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.connection.UserConnection getConnection(java.util.UUID arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, com.viaversion.viaversion.api.connection.ConnectionManager.getConnectedClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendRawPacket(java.util.UUID arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 19
        // Строковые константы: "This player is not controlled ..."
        // Вызовы методов: com.viaversion.viaversion.ViaAPIBase.isInjected, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, com.viaversion.viaversion.api.connection.ConnectionManager.getConnectedClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.SortedSet getSupportedVersions() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProtocolManager, com.viaversion.viaversion.api.protocol.ProtocolManager.getSupportedVersions, java.util.TreeSet.<init>, com.viaversion.viaversion.api.Via.getPlatform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet getFullSupportedVersions() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProtocolManager, com.viaversion.viaversion.api.protocol.ProtocolManager.getSupportedVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.LegacyViaAPI legacyAPI() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.ViaAPIBase.legacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
