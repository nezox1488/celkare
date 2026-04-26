package com.viaversion.viaversion.protocols.protocol1_17to1_16_4;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_17to1_16_4/Protocol1_17To1_16_4.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_17To1_16_4 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.api.data.MappingData MAPPINGS;
    private static final java.lang.String[] NEW_GAME_EVENT_TAGS;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter entityRewriter;
    private final com.viaversion.viaversion.api.rewriter.ItemRewriter itemRewriter;
    private final com.viaversion.viaversion.rewriter.TagRewriter tagRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_17To1_16_4() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.EntityPackets.<init>, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.InventoryPackets.<init>, com.viaversion.viaversion.rewriter.TagRewriter.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.entityRewriter, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.itemRewriter, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.tagRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 76
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.register, com.viaversion.viaversion.api.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.packets.WorldPackets.register, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4$1.<init>, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.registerClientbound и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.entityRewriter, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.itemRewriter, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.TAGS, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.STATISTICS, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.SOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 224
        // Строковые константы: "minecraft:candles", "minecraft:ignored_by_piglin_ba...", "minecraft:piglin_food" и еще 48
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.loadFromMappingData, com.viaversion.viaversion.rewriter.TagRewriter.addEmptyTags, com.viaversion.viaversion.api.type.types.minecraft.ParticleType.filler, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller.reader и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.tagRewriter, com.viaversion.viaversion.api.minecraft.RegistryType.ITEM, com.viaversion.viaversion.api.minecraft.RegistryType.BLOCK, com.viaversion.viaversion.api.minecraft.RegistryType.ENTITY, com.viaversion.viaversion.api.type.types.version.Types1_17.PARTICLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.addEntityTracker, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.storage.InventoryAcknowledgements.<init>, com.viaversion.viaversion.api.connection.UserConnection.put
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.rewriter.TagRewriter access$000(com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.tagRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.Protocol1_17To1_16_4.NEW_GAME_EVENT_TAGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
