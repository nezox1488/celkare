package com.viaversion.viaversion.bukkit.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/providers/BukkitViaMovementTransmitter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BukkitViaMovementTransmitter extends com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.MovementTransmitterProvider {

    // ========== ПОЛЯ ==========
    private static boolean USE_NMS;
    private java.lang.Object idlePacket;
    private java.lang.Object idlePacket2;
    private java.lang.reflect.Method getHandle;
    private java.lang.reflect.Field connection;
    private java.lang.reflect.Method handleFlying;

    // ========== МЕТОДЫ ==========

    public BukkitViaMovementTransmitter() {
        // Байткод инструкций: 110
        // Строковые константы: "PacketPlayInFlying", "f", "Couldn't make player idle pack..." и еще 9
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.MovementTransmitterProvider.<init>, com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isNMSPlayerTicking, com.viaversion.viaversion.bukkit.util.NMSUtil.nms, java.lang.Class.newInstance и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.USE_NMS, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.idlePacket, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.idlePacket2, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.getHandle, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getFlyingPacket() {
        // Байткод инструкций: 12
        // Строковые константы: "Could not locate flying packet"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.idlePacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getGroundPacket() {
        // Байткод инструкций: 12
        // Строковые константы: "Could not locate flying packet"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.idlePacket, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.idlePacket2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendPlayer(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getUuid, org.bukkit.Bukkit.getPlayer, java.lang.reflect.Method.invoke, java.lang.reflect.Field.get и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.USE_NMS, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.getHandle, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.connection, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.handleFlying, com.viaversion.viaversion.bukkit.providers.BukkitViaMovementTransmitter.idlePacket2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
