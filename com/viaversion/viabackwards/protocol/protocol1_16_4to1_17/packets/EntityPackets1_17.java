package com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_16_4to1_17/packets/EntityPackets1_17.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EntityPackets1_17 extends com.viaversion.viabackwards.api.rewriters.EntityRewriter {

    // ========== ПОЛЯ ==========
    private boolean warned;

    // ========== МЕТОДЫ ==========

    public EntityPackets1_17(com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 92
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.registerTrackerWithData, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.registerSpawnTracker, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.registerTracker, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.registerMetadataRewriter, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17$1.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.SPAWN_ENTITY, com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.FALLING_BLOCK, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.SPAWN_MOB, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.SPAWN_EXPERIENCE_ORB, com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.EXPERIENCE_ORB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 82
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.registerMetaTypeHandler, com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.values, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.mapTypes и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_16.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.itemType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.optionalComponentType, com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.AXOLOTL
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

    private void reduceExtendedHeight(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 71
        // Строковые константы: "min_y", "height", "logical_height" и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntTag.asInt, com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger, java.util.logging.Logger.warning и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.warned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_16.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.particleType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.poseType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$000(com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17 arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.getTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$100(com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17 arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.reduceExtendedHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
