package com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_10to1_11/packets/EntityPackets1_11.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityPackets1_11 extends com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter {

    // ========== МЕТОДЫ ==========

    public EntityPackets1_11(com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 72
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11$1.<init>, com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11$2.<init>, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.registerTracker, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11$3.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.protocol, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.EFFECT, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SPAWN_ENTITY, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SPAWN_EXPERIENCE_ORB, com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.EXPERIENCE_ORB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 239
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.mapEntityTypeWithData, com.viaversion.viabackwards.api.entities.storage.EntityData.spawnMetadata, com.viaversion.viabackwards.api.entities.storage.EntityData.plainName, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.mapObjectType, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.filter и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.ELDER_GUARDIAN, com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.GUARDIAN, com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.WITHER_SKELETON, com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.SKELETON, com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.STRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.api.minecraft.metadata.Metadata getSkeletonTypeMeta(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.VarInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.minecraft.metadata.Metadata getZombieTypeMeta(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.VarInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void handleZombieType(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.get, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getZombieTypeMeta, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.api.minecraft.metadata.Metadata getHorseMetaType(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.VarInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.minecraft.entities.EntityType getObjectTypeFromId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$registerRewrites$20(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue, java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$19(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.storedEntityData, com.viaversion.viaversion.api.data.entity.StoredEntityData.get, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.index, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$18(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.storedEntityData, com.viaversion.viaversion.api.data.entity.StoredEntityData.get, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Boolean.booleanValue, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage.setChested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$17(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.storedEntityData, com.viaversion.viaversion.api.data.entity.StoredEntityData.has, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage.<init>, com.viaversion.viaversion.api.data.entity.StoredEntityData.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$16(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.storedEntityData, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Byte.byteValue, com.viaversion.viaversion.api.data.entity.StoredEntityData.has, com.viaversion.viaversion.api.data.entity.StoredEntityData.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$15(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.setIndex, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Number.intValue, java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setTypeAndValue
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.VarInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$14(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Byte.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$13(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.setIndex, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Byte.intValue, java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setTypeAndValue
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.VarInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$12(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.id, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.cancel, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.setIndex, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$11(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Boolean.booleanValue, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.entityType, java.lang.Byte.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setTypeAndValue
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.ELDER_GUARDIAN, com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.Byte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$10(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getHorseMetaType, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$9(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.valueOf, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.VarInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$8(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getHorseMetaType, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$7(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getHorseMetaType, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$6(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getHorseMetaType, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$5(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getHorseMetaType, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$4(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getHorseMetaType, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$3(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.handleZombieType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$2(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.handleZombieType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$1(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getSkeletonTypeMeta, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$0(com.viaversion.viabackwards.api.entities.storage.WrappedMetadata arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getSkeletonTypeMeta, com.viaversion.viabackwards.api.entities.storage.WrappedMetadata.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$000(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getObjectTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$100(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11 arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getObjectRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$200(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$300(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11 arg0, com.viaversion.viaversion.api.type.Type arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getTrackerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viabackwards.api.entities.storage.EntityData access$400(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11 arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.entityDataForType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$500(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11 arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.minecraft.entities.EntityType arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.getTrackerAndMetaHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
