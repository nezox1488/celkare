package com.viaversion.viaversion.bukkit.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/platform/BukkitViaAPI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BukkitViaAPI extends com.viaversion.viaversion.ViaAPIBase {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.ViaVersionPlugin plugin;

    // ========== МЕТОДЫ ==========

    public BukkitViaAPI(com.viaversion.viaversion.ViaVersionPlugin arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.ViaAPIBase.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaAPI.plugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPlayerVersion(org.bukkit.entity.Player arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.bukkit.entity.Player.getUniqueId, com.viaversion.viaversion.bukkit.platform.BukkitViaAPI.getPlayerVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPlayerVersion(java.util.UUID arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, com.viaversion.viaversion.api.connection.ConnectionManager.getConnectedClient, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void sendRawPacket(org.bukkit.entity.Player arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 6
        // Вызовы методов: org.bukkit.entity.Player.getUniqueId, com.viaversion.viaversion.bukkit.platform.BukkitViaAPI.sendRawPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isProtocolSupport() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.ViaVersionPlugin.isProtocolSupport
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.BukkitViaAPI.plugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void sendRawPacket(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.bukkit.platform.BukkitViaAPI.sendRawPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPlayerVersion(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.bukkit.platform.BukkitViaAPI.getPlayerVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
