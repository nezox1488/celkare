package com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_13_2to1_14/packets/EntityPackets1_14.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityPackets1_14 extends com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter {

    // ========== ПОЛЯ ==========
    private com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler positionHandler;

    // ========== МЕТОДЫ ==========

    public EntityPackets1_14(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.Protocol1_13_2To1_14 arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13_2.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.optionalComponentType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.booleanType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addTrackedEntity(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, int arg1, com.viaversion.viaversion.api.minecraft.entities.EntityType arg2) throws java.lang.Exception {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.addTrackedEntity, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.api.minecraft.Position.getX, com.viaversion.viaversion.api.minecraft.Position.getY, com.viaversion.viaversion.api.minecraft.Position.getZ
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.PAINTING, com.viaversion.viaversion.api.type.Type.POSITION, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.positionHandler, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.JOIN_GAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 124
        // Вызовы методов: com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.<init>, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14$1.<init>, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.Protocol1_13_2To1_14.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14$2.<init>, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14$3.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.positionHandler, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.protocol, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.ENTITY_STATUS, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.ENTITY_TELEPORT, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.ENTITY_POSITION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 238
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.values, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.mapTypes, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.mapEntityTypeWithData, com.viaversion.viabackwards.api.entities.storage.EntityData.jsonName, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.filter и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.CAT, com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.OCELOT, com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.TRADER_LLAMA, com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.LLAMA, com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.FOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int villagerDataToProfession(com.viaversion.viaversion.api.minecraft.VillagerData arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.VillagerData.getProfession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$registerRewrites$10(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "Unhandled metadata: "
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$9(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.index, java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setValue, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Byte.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$8(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.setIndex, java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setTypeAndValue
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13_2.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.varIntType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$7(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.index, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.user, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.entityId и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.USE_BED, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.POSITION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$6(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Byte.byteValue, java.lang.Boolean.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.createExtraMeta
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13_2.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.booleanType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$5(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Byte.byteValue, java.lang.Boolean.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.createExtraMeta
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13_2.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.booleanType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$4(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.villagerDataToProfession, java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setTypeAndValue, com.viaversion.viaversion.api.minecraft.metadata.Metadata.id
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13_2.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.varIntType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$3(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setValue
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13_2.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.varIntType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$2(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.rewriteParticle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$1(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.entityType, com.viaversion.viaversion.api.minecraft.entities.EntityType.isOrHasParent, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.index, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.cancel, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.setIndex
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.ABSTRACT_ILLAGER_BASE, com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.RAVAGER, com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.WITCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13_2.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.itemType, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.protocol, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_13_2.blockStateType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler access$000(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.positionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$100(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.getObjectTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$200(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viabackwards.api.entities.storage.EntityData access$300(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14 arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.entityDataForType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$400(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14 arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.getMobSpawnRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$500(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14 arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.minecraft.entities.EntityType arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.getTrackerAndMetaHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$600(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14 arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.getTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$700(com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14 arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.packets.EntityPackets1_14.getDimensionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
