package com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_15_2to1_16/packets/EntityPackets1_16.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityPackets1_16 extends com.viaversion.viabackwards.api.rewriters.EntityRewriter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.protocol.remapper.ValueTransformer dimensionTransformer;

    // ========== МЕТОДЫ ==========

    public EntityPackets1_16(com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16 arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.<init>, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16$1.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.INT, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.dimensionTransformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 69
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16$2.<init>, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.registerSpawnTracker, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16$3.<init>, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16$4.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.protocol, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.SPAWN_ENTITY, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.SPAWN_MOB, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.RESPAWN, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.JOIN_GAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 130
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.mapEntityType, com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.values, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.mapTypes и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.ZOMBIFIED_PIGLIN, com.viaversion.viaversion.api.minecraft.entities.Entity1_15Types.ZOMBIE_PIGMAN, com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.HOGLIN, com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.COW, com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.ZOGLIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$registerRewrites$4(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.user, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.tracker, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.entityId, com.viaversion.viaversion.api.data.entity.EntityTracker.entityDataIfPresent, com.viaversion.viaversion.api.data.entity.StoredEntityData.get и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_14.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.byteType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$3(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.value, java.lang.Byte.byteValue, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.user, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.tracker, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$2(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.index, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$1(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.value, java.lang.Boolean.booleanValue, java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setTypeAndValue
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_14.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.varIntType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 73
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.getItemRewriter и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_14.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.itemType, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.protocol, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.particleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.remapper.ValueTransformer access$000(com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.dimensionTransformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$100(com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$200(com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$300(com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
