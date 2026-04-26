package com.viaversion.viaversion.api;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/ViaAPI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaAPI {

    // ========== МЕТОДЫ ==========

    public int majorVersion() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int apiVersion() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion getServerVersion();

    public abstract int getPlayerVersion(java.lang.Object arg0);

    public abstract int getPlayerVersion(java.util.UUID arg0);

    public abstract boolean isInjected(java.util.UUID arg0);

    public abstract com.viaversion.viaversion.api.connection.UserConnection getConnection(java.util.UUID arg0);

    public abstract java.lang.String getVersion();

    public abstract void sendRawPacket(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1);

    public abstract void sendRawPacket(java.util.UUID arg0, io.netty.buffer.ByteBuf arg1);

    public abstract java.util.SortedSet getSupportedVersions();

    public abstract java.util.SortedSet getFullSupportedVersions();

    public abstract com.viaversion.viaversion.api.legacy.LegacyViaAPI legacyAPI();

}
