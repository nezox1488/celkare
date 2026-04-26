package com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_14_4to1_15/packets/EntityPackets1_15.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityPackets1_15 extends com.viaversion.viabackwards.api.rewriters.EntityRewriter {

    // ========== МЕТОДЫ ==========

    public EntityPackets1_15(com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 87
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15$1.<init>, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15$2.<init>, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15.registerTrackerWithData, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15$3.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15.protocol, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.UPDATE_HEALTH, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.GAME_EVENT, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.SPAWN_ENTITY, com.viaversion.viaversion.api.minecraft.entities.Entity1_15Types.FALLING_BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 62
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15.registerMetaTypeHandler, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.removeIndex, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.type и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_14.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.itemType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.particleType, com.viaversion.viaversion.api.minecraft.entities.Entity1_15Types.LIVINGENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_15Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int newEntityId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.data.EntityTypeMapping.getOldEntityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void lambda$registerRewrites$1(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.meta, com.viaversion.viaversion.api.minecraft.metadata.Metadata.value, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.createExtraMeta
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_14.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.floatType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$0(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Boolean.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_14.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.booleanType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.varIntType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$000(com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15 arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15.getTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$100(com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15 arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15.getTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
