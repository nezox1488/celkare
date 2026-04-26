package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/EntityRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class EntityRewriter extends com.viaversion.viabackwards.api.rewriters.EntityRewriterBase {

    // ========== МЕТОДЫ ==========

    protected EntityRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_14.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.optionalComponentType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.booleanType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected EntityRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg1, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTrackerWithData(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter$1.<init>, com.viaversion.viabackwards.api.BackwardsProtocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler getSpawnTrackerWithDataHandler(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler getSpawnTrackerWithDataHandler1_19(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void registerSpawnTracker(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter$2.<init>, com.viaversion.viabackwards.api.BackwardsProtocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler worldTrackerHandlerByKey() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.minecraft.entities.EntityType setOldEntityId(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viabackwards.api.rewriters.EntityRewriter.typeFromId, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viabackwards.api.rewriters.EntityRewriter.tracker
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$worldTrackerHandlerByKey$2(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viabackwards.api.rewriters.EntityRewriter.tracker, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.api.data.entity.EntityTracker.currentWorld, java.lang.String.equals
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getSpawnTrackerWithDataHandler1_19$1(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.setOldEntityId, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viabackwards.api.BackwardsProtocol.getMappingData, com.viaversion.viabackwards.api.data.BackwardsMappings.getNewBlockStateId
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viabackwards.api.rewriters.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getSpawnTrackerWithDataHandler$0(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.setOldEntityId, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viabackwards.api.BackwardsProtocol.getMappingData, com.viaversion.viabackwards.api.data.BackwardsMappings.getNewBlockStateId
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.INT, com.viaversion.viabackwards.api.rewriters.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
