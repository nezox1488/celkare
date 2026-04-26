package com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/listeners/protocol1_9to1_8/PaperPatch.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class PaperPatch extends com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener {

    // ========== МЕТОДЫ ==========

    public PaperPatch(org.bukkit.plugin.Plugin arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPlace(org.bukkit.event.block.BlockPlaceEvent arg0) {
        // Байткод инструкций: 106
        // Числовые константы: 0.5, 0.5, 0.8, 0.8, 0.1 и еще 1
        // Вызовы методов: org.bukkit.event.block.BlockPlaceEvent.getPlayer, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.PaperPatch.isOnPipe, org.bukkit.event.block.BlockPlaceEvent.getBlockPlaced, org.bukkit.block.Block.getType, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.PaperPatch.isPlacable и другие...
        // Доступ к полям: org.bukkit.block.BlockFace.UP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isPlacable(org.bukkit.Material arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.bukkit.Material.isSolid, org.bukkit.Material.getId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
