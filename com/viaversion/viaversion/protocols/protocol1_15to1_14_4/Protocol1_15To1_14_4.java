package com.viaversion.viaversion.protocols.protocol1_15to1_14_4;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_15to1_14_4/Protocol1_15To1_14_4.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_15To1_14_4 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.data.MappingData MAPPINGS;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter metadataRewriter;
    private final com.viaversion.viaversion.api.rewriter.ItemRewriter itemRewriter;
    private com.viaversion.viaversion.rewriter.TagRewriter tagRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_15To1_14_4() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.metadata.MetadataRewriter1_15To1_14_4.<init>, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.packets.InventoryPackets.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 46
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.register, com.viaversion.viaversion.api.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.packets.EntityPackets.register, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.packets.WorldPackets.register, com.viaversion.viaversion.rewriter.SoundRewriter.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.itemRewriter, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.ENTITY_SOUND, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.SOUND, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.STATISTICS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 27
        // Строковые константы: "minecraft:shulker_boxes"
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.addTag
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.tagRewriter, com.viaversion.viaversion.api.minecraft.RegistryType.BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.addEntityTracker
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_15Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_15to1_14_4.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.metadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.rewriter.ItemRewriter access$000(com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.Protocol1_15To1_14_4.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
