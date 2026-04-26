package com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_19_1to1_19_3/packets/EntityPackets1_19_3.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EntityPackets1_19_3 extends com.viaversion.viabackwards.api.rewriters.EntityRewriter {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.type.types.BitSetType PROFILE_ACTIONS_ENUM_TYPE;
    private static final int[] PROFILE_ACTIONS;
    private static final int ADD_PLAYER = 0;
    private static final int INITIALIZE_CHAT = 1;
    private static final int UPDATE_GAMEMODE = 2;
    private static final int UPDATE_LISTED = 3;
    private static final int UPDATE_LATENCY = 4;
    private static final int UPDATE_DISPLAYNAME = 5;

    // ========== МЕТОДЫ ==========

    public EntityPackets1_19_3(com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.registerMetadataRewriter, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.registerRemoveEntities, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.registerTrackerWithData1_19, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3$1.<init>, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.registerClientbound и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.ENTITY_METADATA, com.viaversion.viaversion.api.type.types.version.Types1_19_3.METADATA_LIST, com.viaversion.viaversion.api.type.types.version.Types1_19.METADATA_LIST, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.REMOVE_ENTITIES, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.SPAWN_ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendPlayerProfileUpdate(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3$PlayerProfileUpdate[] arg2) throws java.lang.Exception {
        // Байткод инструкций: 87
        // Строковые константы: "Invalid action: "
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3$PlayerProfileUpdate.uuid, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3$PlayerProfileUpdate.gamemode и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.PLAYER_INFO, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.UUID, com.viaversion.viaversion.api.type.Type.OPTIONAL_COMPONENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerRewrites() {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.registerMetaTypeHandler, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.index
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_19.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.itemType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.particleType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.optionalComponentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onMappingDataLoaded() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.mapTypes, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.mapEntityTypeWithData, com.viaversion.viabackwards.api.entities.storage.EntityData.jsonName
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_19_3Types.CAMEL, com.viaversion.viaversion.api.minecraft.entities.Entity1_19_3Types.DONKEY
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
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.getMappingData, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.data.BackwardsMappings.getNewBlockStateId, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_19.META_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.type.types.BitSetType access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.PROFILE_ACTIONS_ENUM_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.PROFILE_ACTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3 arg0, com.viaversion.viaversion.api.connection.UserConnection arg1, int arg2, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3$PlayerProfileUpdate[] arg3) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.sendPlayerProfileUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
