package com.viaversion.viaversion.protocols.protocol1_9_1_2to1_9_3_4.chunks;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9_1_2to1_9_3_4/chunks/BlockEntity.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockEntity {

    // ========== ПОЛЯ ==========
    private static final java.util.Map types;

    // ========== МЕТОДЫ ==========

    public BlockEntity() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void handle(java.util.List arg0, com.viaversion.viaversion.api.connection.UserConnection arg1) {
        // Байткод инструкций: 116
        // Строковые константы: "id", "NBT tag not handled because th...", "id" и еще 6
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.contains, java.lang.Exception.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9_1_2to1_9_3_4.chunks.BlockEntity.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void updateBlockEntity(com.viaversion.viaversion.api.minecraft.Position arg0, short arg1, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg2, com.viaversion.viaversion.api.connection.UserConnection arg3) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Short.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.scheduleSend
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.BLOCK_ENTITY_DATA, com.viaversion.viaversion.api.type.Type.POSITION, com.viaversion.viaversion.api.type.Type.UNSIGNED_BYTE, com.viaversion.viaversion.api.type.Type.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
