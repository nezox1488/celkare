package com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/listeners/protocol1_9to1_8/DeathListener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DeathListener extends com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener {

    // ========== МЕТОДЫ ==========

    public DeathListener(org.bukkit.plugin.Plugin arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onDeath(org.bukkit.event.entity.PlayerDeathEvent arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.bukkit.event.entity.PlayerDeathEvent.getEntity, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.DeathListener.isOnPipe, com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isShowNewDeathMessages, org.bukkit.entity.Player.getWorld
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean checkGamerule(org.bukkit.World arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "showDeathMessages"
        // Вызовы методов: org.bukkit.World.getGameRuleValue, java.lang.Boolean.parseBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void sendPacket(org.bukkit.entity.Player arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.DeathListener$1.<init>, com.viaversion.viaversion.api.platform.ViaPlatform.runSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.connection.UserConnection access$000(com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.DeathListener arg0, org.bukkit.entity.Player arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.DeathListener.getUserConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
