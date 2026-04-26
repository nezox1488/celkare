package com.viaversion.viaversion.protocols.protocol1_16to1_15_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_16to1_15_2/Protocol1_16To1_15_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_16To1_15_2 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    private static final java.util.UUID ZERO_UUID;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.data.MappingData MAPPINGS;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter metadataRewriter;
    private final com.viaversion.viaversion.api.rewriter.ItemRewriter itemRewriter;
    private final com.viaversion.viaversion.rewriter.ComponentRewriter componentRewriter;
    private com.viaversion.viaversion.rewriter.TagRewriter tagRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_16To1_15_2() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.metadata.MetadataRewriter1_16To1_15_2.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.InventoryPackets.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.data.TranslationMappings.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.itemRewriter, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.componentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 107
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.register, com.viaversion.viaversion.api.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.EntityPackets.register, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.WorldPackets.register, com.viaversion.viaversion.rewriter.TagRewriter.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.itemRewriter, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.tagRewriter, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.TAGS, com.viaversion.viaversion.api.minecraft.RegistryType.ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 510
        // Строковые константы: "minecraft:wall_post_override", "minecraft:beacon_base_blocks", "minecraft:climbable" и еще 49
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.addTag, com.viaversion.viaversion.rewriter.TagRewriter.addEmptyTag, com.viaversion.viaversion.rewriter.TagRewriter.addEmptyTags, com.viaversion.viaversion.api.type.types.minecraft.ParticleType.filler, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller.reader и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.tagRewriter, com.viaversion.viaversion.api.minecraft.RegistryType.BLOCK, com.viaversion.viaversion.api.minecraft.RegistryType.ITEM, com.viaversion.viaversion.api.minecraft.RegistryType.ENTITY, com.viaversion.viaversion.api.type.types.version.Types1_16.PARTICLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.storage.InventoryTracker1_16.<init>, com.viaversion.viaversion.api.connection.UserConnection.put
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_16to1_15_2.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.metadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.rewriter.ComponentRewriter getComponentRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.componentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.rewriter.ComponentRewriter access$000(com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.componentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.UUID access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.ZERO_UUID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
