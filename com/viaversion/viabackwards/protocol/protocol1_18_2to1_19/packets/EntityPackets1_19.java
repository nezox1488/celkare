package com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_18_2to1_19/packets/EntityPackets1_19.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EntityPackets1_19 extends com.viaversion.viabackwards.api.rewriters.EntityRewriter {

    // ========== МЕТОДЫ ==========

    public EntityPackets1_19(com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 62
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.registerTracker, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.registerMetadataRewriter, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.registerRemoveEntities, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19$1.<init>, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.registerClientbound и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.SPAWN_EXPERIENCE_ORB, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.EXPERIENCE_ORB, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.SPAWN_PLAYER, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.PLAYER, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.ENTITY_METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 77
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.registerMetaTypeHandler, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.index и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_18.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.itemType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.optionalComponentType, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.MINECART_ABSTRACT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onMappingDataLoaded() {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.mapTypes, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.mapEntityTypeWithData, com.viaversion.viabackwards.api.entities.storage.EntityData.jsonName
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.FROG, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.RABBIT, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.TADPOLE, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.PUFFERFISH, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.CHEST_BOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$registerRewrites$3(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_18.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.varIntType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$2(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.cancel, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.user, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.tracker, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.entityId, com.viaversion.viaversion.api.data.entity.EntityTracker.entityDataIfPresent и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.SPAWN_PAINTING, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.UUID, com.viaversion.viaversion.api.type.Type.POSITION1_14, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$1(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.getMappingData, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.data.BackwardsMappings.getNewBlockStateId, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 85
        // Строковые константы: "sculk_charge", "shriek", "vibration"
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_18.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.poseType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.particleType, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.minecraft.entities.EntityType access$000(com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19 arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.setOldEntityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$100(com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
