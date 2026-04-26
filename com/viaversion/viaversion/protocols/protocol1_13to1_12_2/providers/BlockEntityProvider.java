package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/providers/BlockEntityProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockEntityProvider implements com.viaversion.viaversion.api.platform.providers.Provider {

    // ========== ПОЛЯ ==========
    private final java.util.Map handlers;

    // ========== МЕТОДЫ ==========

    public BlockEntityProvider() {
        // Байткод инструкций: 56
        // Строковые константы: "minecraft:flower_pot", "minecraft:bed", "minecraft:banner" и еще 3
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.blockentities.FlowerPotHandler.<init>, java.util.Map.put, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.blockentities.BedHandler.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.BlockEntityProvider.handlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int transform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg2, boolean arg3) throws java.lang.Exception {
        // Байткод инструкций: 61
        // Строковые константы: "id", "Unhandled BlockEntity ", " full tag: "
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.getValue, java.util.Map.get, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.isDebug и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.BlockEntityProvider.handlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void sendBlockChange(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.send
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.BLOCK_CHANGE, com.viaversion.viaversion.api.type.Type.POSITION, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
