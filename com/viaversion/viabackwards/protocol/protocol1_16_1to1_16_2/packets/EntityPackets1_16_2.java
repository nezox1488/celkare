package com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_16_1to1_16_2/packets/EntityPackets1_16_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityPackets1_16_2 extends com.viaversion.viabackwards.api.rewriters.EntityRewriter {

    // ========== ПОЛЯ ==========
    private final java.util.Set oldDimensions;
    private boolean warned;

    // ========== МЕТОДЫ ==========

    public EntityPackets1_16_2(com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2 arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "minecraft:overworld", "minecraft:the_nether", "minecraft:the_end"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.<init>, com.google.common.collect.Sets.newHashSet
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.oldDimensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 45
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.registerTrackerWithData, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.registerSpawnTracker, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.registerTracker, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.registerRemoveEntities, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.registerMetadataRewriter
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.SPAWN_ENTITY, com.viaversion.viaversion.api.minecraft.entities.Entity1_16_2Types.FALLING_BLOCK, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.SPAWN_MOB, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.SPAWN_EXPERIENCE_ORB, com.viaversion.viaversion.api.minecraft.entities.Entity1_16_2Types.EXPERIENCE_ORB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getDimensionFromData(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "effects", "minecraft:overworld"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, java.util.Set.contains
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.oldDimensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void registerRewrites() {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.registerMetaTypeHandler, com.viaversion.viaversion.api.minecraft.entities.Entity1_16_2Types.values, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.mapTypes, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.mapEntityTypeWithData, com.viaversion.viabackwards.api.entities.storage.EntityData.jsonName
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_16.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.itemType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.particleType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.optionalComponentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_16_2Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$000(com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2 arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.getTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.warned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$102(com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2 arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.warned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String access$200(com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2 arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.getDimensionFromData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
