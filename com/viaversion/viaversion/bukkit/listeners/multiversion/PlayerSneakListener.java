package com.viaversion.viaversion.bukkit.listeners.multiversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/listeners/multiversion/PlayerSneakListener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class PlayerSneakListener extends com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener {

    // ========== ПОЛЯ ==========
    private static final float STANDING_HEIGHT = 1.8;
    private static final float HEIGHT_1_14 = 1.5;
    private static final float HEIGHT_1_9 = 1.6;
    private static final float DEFAULT_WIDTH = 0.6;
    private final boolean is1_9Fix;
    private final boolean is1_14Fix;
    private java.util.Map sneaking;
    private java.util.Set sneakingUuids;
    private final java.lang.reflect.Method getHandle;
    private java.lang.reflect.Method setSize;
    private boolean useCache;

    // ========== МЕТОДЫ ==========

    public PlayerSneakListener(com.viaversion.viaversion.ViaVersionPlugin arg0, boolean arg1, boolean arg2) throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 116
        // Строковые константы: ".entity.CraftPlayer", "getHandle", "org.bukkit.craftbukkit" и еще 4
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener.<init>, com.viaversion.viaversion.ViaVersionPlugin.getServer, java.lang.Object.getClass, java.lang.Class.getPackage, java.lang.Package.getName и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.is1_9Fix, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.is1_14Fix, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.getHandle, java.lang.Float.TYPE, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.setSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playerToggleSneak(org.bukkit.event.player.PlayerToggleSneakEvent arg0) {
        // Байткод инструкций: 123
        // Числовые константы: 1.5, 1.8, 1.6, 1.8
        // Вызовы методов: org.bukkit.event.player.PlayerToggleSneakEvent.getPlayer, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.getUserConnection, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getProtocolVersion, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.is1_14Fix, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_14, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.sneakingUuids, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.useCache, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.sneaking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playerDamage(org.bukkit.event.entity.EntityDamageEvent arg0) {
        // Байткод инструкций: 50
        // Числовые константы: 0.045, 0.09
        // Вызовы методов: org.bukkit.event.entity.EntityDamageEvent.getCause, org.bukkit.event.entity.EntityDamageEvent.getEntityType, org.bukkit.event.entity.EntityDamageEvent.getEntity, org.bukkit.entity.Player.getUniqueId, java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.is1_14Fix, org.bukkit.event.entity.EntityDamageEvent$DamageCause.SUFFOCATION, org.bukkit.entity.EntityType.PLAYER, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.sneakingUuids
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void playerQuit(org.bukkit.event.player.PlayerQuitEvent arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.bukkit.event.player.PlayerQuitEvent.getPlayer, java.util.Map.remove, org.bukkit.entity.Player.getUniqueId, java.util.Set.remove
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.sneaking, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.sneakingUuids
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setHeight(org.bukkit.entity.Player arg0, float arg1) {
        // Байткод инструкций: 31
        // Числовые константы: 0.6
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.Float.valueOf, java.lang.ReflectiveOperationException.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.setSize, com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.getHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map access$000(com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.sneaking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener arg0, org.bukkit.entity.Player arg1, float arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.multiversion.PlayerSneakListener.setHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
