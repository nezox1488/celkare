package com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_17to1_16_4/packets/EntityPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EntityPackets extends com.viaversion.viaversion.rewriter.EntityRewriter {

    // ========== МЕТОДЫ ==========

    public EntityPackets(com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4 arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.<init>, com.viaversion.viaversion.api.minecraft.entities.Entity1_16_2Types.values, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.mapTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerPackets() {
        // Байткод инструкций: 78
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.registerTrackerWithData, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.registerTracker, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.registerMetadataRewriter, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets$1.<init>, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.registerClientbound и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.SPAWN_ENTITY, com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.FALLING_BLOCK, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.SPAWN_MOB, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.SPAWN_PLAYER, com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.registerMetaTypeHandler, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.addIndex
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_17.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.itemType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.particleType, com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addNewDimensionData(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "min_y", "height"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$1(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.getMappingData, com.viaversion.viaversion.api.data.MappingData.getNewBlockStateId, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType, com.viaversion.viaversion.api.minecraft.metadata.Metadata.value
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_17.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.poseType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.addNewDimensionData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
