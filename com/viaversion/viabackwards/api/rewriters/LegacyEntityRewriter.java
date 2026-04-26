package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/LegacyEntityRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class LegacyEntityRewriter extends com.viaversion.viabackwards.api.rewriters.EntityRewriterBase {

    // ========== ПОЛЯ ==========
    private final java.util.Map objectTypes;

    // ========== МЕТОДЫ ==========

    protected LegacyEntityRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.String, com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.Boolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected LegacyEntityRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg1, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.objectTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viabackwards.api.entities.storage.EntityObjectData mapObjectType(com.viaversion.viaversion.api.minecraft.entities.ObjectType arg0, com.viaversion.viaversion.api.minecraft.entities.ObjectType arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.ObjectType.getType, com.viaversion.viaversion.api.minecraft.entities.EntityType.name, com.viaversion.viaversion.api.minecraft.entities.ObjectType.getId, com.viaversion.viabackwards.api.entities.storage.EntityObjectData.<init>, java.util.Map.put
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.protocol, com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.objectTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viabackwards.api.entities.storage.EntityData getObjectData(com.viaversion.viaversion.api.minecraft.entities.ObjectType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.objectTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void registerRespawn(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter$1.<init>, com.viaversion.viabackwards.api.BackwardsProtocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerJoinGame(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter$2.<init>, com.viaversion.viabackwards.api.BackwardsProtocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerMetadataRewriter(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter$3.<init>, com.viaversion.viabackwards.api.BackwardsProtocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerMetadataRewriter(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.registerMetadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.api.protocol.remapper.PacketHandler getMobSpawnRewriter(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.protocol.remapper.PacketHandler getObjectTrackerHandler() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.protocol.remapper.PacketHandler getTrackerAndMetaHandler(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.protocol.remapper.PacketHandler getObjectRewriter(java.util.function.Function arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.minecraft.entities.EntityType getObjectTypeFromId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.typeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void addTrackedEntity(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, int arg1, com.viaversion.viaversion.api.minecraft.entities.EntityType arg2) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.tracker, com.viaversion.viaversion.api.data.entity.EntityTracker.addEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getObjectRewriter$3(java.util.function.Function arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 54
        // Строковые константы: "Could not find Entity Type"
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.util.function.Function.apply, com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.BYTE, com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getTrackerAndMetaHandler$2(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.addTrackedEntity, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.handleMetadata
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getObjectTrackerHandler$1(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, java.lang.Byte.byteValue, com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.getObjectTypeFromId, com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.addTrackedEntity
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getMobSpawnRewriter$0(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viabackwards.api.rewriters.LegacyEntityRewriter.tracker, com.viaversion.viaversion.api.data.entity.EntityTracker.entityType и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
