package com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_13to1_13_1/packets/EntityPackets1_13_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityPackets1_13_1 extends com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter {

    // ========== МЕТОДЫ ==========

    public EntityPackets1_13_1(com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.Protocol1_13To1_13_1 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 54
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1$1.<init>, com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.Protocol1_13To1_13_1.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1.registerTracker, com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1$2.<init>, com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1$3.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1.protocol, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.SPAWN_ENTITY, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.SPAWN_EXPERIENCE_ORB, com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types$EntityType.EXPERIENCE_ORB, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.SPAWN_GLOBAL_ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.cancel, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.type
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types$EntityType.ABSTRACT_ARROW, com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types$EntityType.SPECTRAL_ARROW, com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types$EntityType.TRIDENT, com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types$EntityType.MINECART_ABSTRACT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.minecraft.entities.EntityType getObjectTypeFromId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$registerRewrites$1(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue, com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.Protocol1_13To1_13_1.getMappingData, com.viaversion.viabackwards.api.data.BackwardsMappings.getNewBlockStateId, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.Protocol1_13To1_13_1.getItemRewriter, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, com.viaversion.viaversion.api.rewriter.ItemRewriter.handleItemToClient, java.lang.Integer.intValue
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13.itemType, com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1.protocol, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13.particleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$100(com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1.getTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$200(com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1 arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.minecraft.entities.EntityType arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13to1_13_1.packets.EntityPackets1_13_1.getTrackerAndMetaHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
