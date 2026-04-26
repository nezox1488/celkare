package com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19_3to1_19_1/packets/EntityPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EntityPackets extends com.viaversion.viaversion.rewriter.EntityRewriter {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.type.types.BitSetType PROFILE_ACTIONS_ENUM_TYPE;

    // ========== МЕТОДЫ ==========

    public EntityPackets(com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerPackets() {
        // Байткод инструкций: 41
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.registerTrackerWithData1_19, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.registerMetadataRewriter, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.registerRemoveEntities, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets$1.<init>, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.SPAWN_ENTITY, com.viaversion.viaversion.api.minecraft.entities.Entity1_19_3Types.FALLING_BLOCK, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.ENTITY_METADATA, com.viaversion.viaversion.api.type.types.version.Types1_19.METADATA_LIST, com.viaversion.viaversion.api.type.types.version.Types1_19_3.METADATA_LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.registerMetaTypeHandler, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.index
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_19_3.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19_3.itemType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19_3.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19_3.particleType, com.viaversion.viaversion.api.minecraft.entities.Entity1_19_3Types.MINECART_ABSTRACT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onMappingDataLoaded() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.mapTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_19_3Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$registerRewrites$1(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.getMappingData, com.viaversion.viaversion.api.data.MappingData.getNewBlockStateId, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19_3.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_19_3.META_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.type.types.BitSetType access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.PROFILE_ACTIONS_ENUM_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
