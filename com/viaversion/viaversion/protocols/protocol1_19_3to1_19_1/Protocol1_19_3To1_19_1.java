package com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19_3to1_19_1/Protocol1_19_3To1_19_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_19_3To1_19_1 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.api.data.MappingData MAPPINGS;
    private static final com.viaversion.viaversion.api.type.types.ByteArrayType$OptionalByteArrayType OPTIONAL_MESSAGE_SIGNATURE_BYTES_TYPE;
    private static final com.viaversion.viaversion.api.type.types.ByteArrayType MESSAGE_SIGNATURE_BYTES_TYPE;
    private static final com.viaversion.viaversion.api.type.types.BitSetType ACKNOWLEDGED_BIT_SET_TYPE;
    private static final java.util.UUID ZERO_UUID;
    private static final byte[] EMPTY_BYTES;
    private final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets entityRewriter;
    private final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.InventoryPackets itemRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_19_3To1_19_1() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.<init>, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.InventoryPackets.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.entityRewriter, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 170
        // Строковые константы: "minecraft:bookshelf_books", "minecraft:hanging_signs", "minecraft:stripped_logs" и еще 5
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.<init>, com.viaversion.viaversion.rewriter.TagRewriter.addEmptyTags, com.viaversion.viaversion.rewriter.TagRewriter.registerGeneric, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.register, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.InventoryPackets.register и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.RegistryType.ITEM, com.viaversion.viaversion.api.minecraft.RegistryType.BLOCK, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.TAGS, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.entityRewriter, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 37
        // Строковые константы: "block", "block_marker", "dust" и еще 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.packets.EntityPackets.onMappingDataLoaded, com.viaversion.viaversion.api.type.types.minecraft.ParticleType.filler, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller.reader, com.viaversion.viaversion.api.minecraft.entities.Entity1_19_3Types.initialize
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.entityRewriter, com.viaversion.viaversion.api.type.types.version.Types1_19_3.PARTICLE, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.BLOCK, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.DUST, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.DUST_TRANSITION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.addEntityTracker
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_19_3Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.UUID access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.ZERO_UUID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.type.types.BitSetType access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.ACKNOWLEDGED_BIT_SET_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.type.types.ByteArrayType access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.MESSAGE_SIGNATURE_BYTES_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.type.types.ByteArrayType$OptionalByteArrayType access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.OPTIONAL_MESSAGE_SIGNATURE_BYTES_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.Protocol1_19_3To1_19_1.EMPTY_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
