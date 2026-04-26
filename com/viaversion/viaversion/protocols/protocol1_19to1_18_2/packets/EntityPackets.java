package com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19to1_18_2/packets/EntityPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EntityPackets extends com.viaversion.viaversion.rewriter.EntityRewriter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String CHAT_REGISTRY_SNBT = "{
  "minecraft:chat_type": {
    "type": "minecraft:chat_type",
    "value": [
      {
        "name": "minecraft:system",
        "id": 1,
        "element": {
          "chat": {},
          "narration": {
            "priority": "system"
          }
        }
      },
      {
        "name": "minecraft:game_info",
        "id": 2,
        "element": {
          "overlay": {}
        }
      }
    ]
  }
}";
    public static final com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag CHAT_REGISTRY;

    // ========== МЕТОДЫ ==========

    public EntityPackets(com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerPackets() {
        // Байткод инструкций: 78
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.registerTracker, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.registerMetadataRewriter, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.registerRemoveEntities, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets$1.<init>, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.registerClientbound и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.SPAWN_PLAYER, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.PLAYER, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.ENTITY_METADATA, com.viaversion.viaversion.api.type.types.version.Types1_18.METADATA_LIST, com.viaversion.viaversion.api.type.types.version.Types1_19.METADATA_LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeDimensionKey(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.storage.DimensionRegistryStorage arg1) throws java.lang.Exception {
        // Байткод инструкций: 60
        // Строковые константы: "The server tried to send dimen...", ". Known dimensions: "
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.addMonsterSpawnData, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.storage.DimensionRegistryStorage.dimensionKey, com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isSuppressConversionWarnings и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.NBT, com.viaversion.viaversion.api.type.Type.STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int to3dId(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Unknown 2d id: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void addMonsterSpawnData(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "monster_spawn_block_light_limi...", "monster_spawn_light_level"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.registerMetaTypeHandler, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.index
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_19.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.itemType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.particleType, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.MINECART_ABSTRACT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onMappingDataLoaded() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.mapTypes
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

    private static void lambda$registerRewrites$6(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_19.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.catVariantType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerRewrites$5(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, java.lang.Integer.intValue, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.getMappingData, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.data.MappingData.getNewBlockStateId, java.lang.Integer.valueOf
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerRewrites$4(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_19.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_19.META_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.IllegalArgumentException lambda$writeDimensionKey$3(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Dimension not found in registr..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int lambda$writeDimensionKey$2(com.viaversion.viaversion.util.Pair arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.util.Pair.value, java.util.Map.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean lambda$writeDimensionKey$1(com.viaversion.viaversion.util.Pair arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "min_y", "height"
        // Вызовы методов: com.viaversion.viaversion.util.Pair.value, java.util.Map.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.viaversion.viaversion.util.Pair lambda$writeDimensionKey$0(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.getValue, java.util.Map$Entry.getKey, com.google.common.collect.Maps.difference, com.google.common.collect.MapDifference.entriesInCommon, com.viaversion.viaversion.util.Pair.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.to3dId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$200(com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.addMonsterSpawnData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$400(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.storage.DimensionRegistryStorage arg1) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.writeDimensionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
