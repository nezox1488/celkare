package com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_16_2to1_16_1/Protocol1_16_2To1_16_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_16_2To1_16_1 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.data.MappingData MAPPINGS;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter metadataRewriter;
    private final com.viaversion.viaversion.api.rewriter.ItemRewriter itemRewriter;
    private com.viaversion.viaversion.rewriter.TagRewriter tagRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_16_2To1_16_1() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.metadata.MetadataRewriter1_16_2To1_16_1.<init>, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.packets.InventoryPackets.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 54
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.register, com.viaversion.viaversion.api.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.packets.EntityPackets.register, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.packets.WorldPackets.register, com.viaversion.viaversion.rewriter.TagRewriter.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.itemRewriter, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.tagRewriter, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.TAGS, com.viaversion.viaversion.api.minecraft.RegistryType.ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 145
        // Строковые константы: "minecraft:stone_crafting_mater...", "minecraft:mushroom_grow_block", "minecraft:soul_fire_base_block..." и еще 27
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.addTag, com.viaversion.viaversion.rewriter.TagRewriter.addEmptyTag, com.viaversion.viaversion.rewriter.TagRewriter.addEmptyTags и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.tagRewriter, com.viaversion.viaversion.api.minecraft.RegistryType.ITEM, com.viaversion.viaversion.api.minecraft.RegistryType.BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_16_2Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.metadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.Protocol1_16_2To1_16_1.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
