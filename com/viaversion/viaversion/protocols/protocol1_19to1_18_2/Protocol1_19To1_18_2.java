package com.viaversion.viaversion.protocols.protocol1_19to1_18_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19to1_18_2/Protocol1_19To1_18_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_19To1_18_2 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.data.MappingData MAPPINGS;
    private final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets entityRewriter;
    private final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.InventoryPackets itemRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_19To1_18_2() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.<init>, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.InventoryPackets.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.entityRewriter, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isTextComponentNull(com.viaversion.viaversion.libs.gson.JsonElement arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.isJsonNull, com.viaversion.viaversion.libs.gson.JsonElement.isJsonArray, com.viaversion.viaversion.libs.gson.JsonElement.getAsJsonArray, com.viaversion.viaversion.libs.gson.JsonArray.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void registerPackets() {
        // Байткод инструкций: 155
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.<init>, com.viaversion.viaversion.rewriter.TagRewriter.registerGeneric, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.register, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.InventoryPackets.register, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.WorldPackets.register и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.TAGS, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.entityRewriter, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.itemRewriter, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.ADD_VIBRATION_SIGNAL, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.SOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long randomLong() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.ThreadLocalRandom.current, java.util.concurrent.ThreadLocalRandom.nextLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 37
        // Строковые константы: "block", "block_marker", "dust" и еще 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.ParticleType.filler, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller.reader, com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.initialize, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.packets.EntityPackets.onMappingDataLoaded
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_19.PARTICLE, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.BLOCK, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.DUST, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.DUST_TRANSITION, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.VAR_INT_ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(com.viaversion.viaversion.api.platform.providers.ViaProviders arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.provider.AckSequenceProvider.<init>, com.viaversion.viaversion.api.platform.providers.ViaProviders.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.storage.DimensionRegistryStorage.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.storage.SequenceStorage.<init>, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_19to1_18_2.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$registerPackets$0(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.isTextComponentNull, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer.gson, com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.COMPONENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long access$000() {
        // Байткод инструкций: 2
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.randomLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
