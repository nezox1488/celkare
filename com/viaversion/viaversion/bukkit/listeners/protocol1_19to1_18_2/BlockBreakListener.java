package com.viaversion.viaversion.bukkit.listeners.protocol1_19to1_18_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/listeners/protocol1_19to1_18_2/BlockBreakListener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BlockBreakListener extends com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener {

    // ========== ПОЛЯ ==========
    private static final java.lang.Class CRAFT_BLOCK_STATE_CLASS;

    // ========== МЕТОДЫ ==========

    public BlockBreakListener(com.viaversion.viaversion.ViaVersionPlugin arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void blockBreak(org.bukkit.event.block.BlockBreakEvent arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 2
        // Вызовы методов: org.bukkit.event.block.BlockBreakEvent.getBlock, org.bukkit.event.block.BlockBreakEvent.isCancelled, org.bukkit.block.Block.getState, com.viaversion.viaversion.bukkit.listeners.protocol1_19to1_18_2.BlockBreakListener.isBlockEntity, com.viaversion.viaversion.api.Via.getAPI
        // Доступ к полям: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_8, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isBlockEntity(org.bukkit.block.BlockState arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.getClass
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.protocol1_19to1_18_2.BlockBreakListener.CRAFT_BLOCK_STATE_CLASS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$blockBreak$0(org.bukkit.block.Block arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.bukkit.block.Block.getState, com.viaversion.viaversion.bukkit.listeners.protocol1_19to1_18_2.BlockBreakListener.isBlockEntity, org.bukkit.block.BlockState.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
