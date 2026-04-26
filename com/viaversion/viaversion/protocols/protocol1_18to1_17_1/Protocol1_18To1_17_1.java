package com.viaversion.viaversion.protocols.protocol1_18to1_17_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_18to1_17_1/Protocol1_18To1_17_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_18To1_17_1 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.data.MappingData MAPPINGS;
    private final com.viaversion.viaversion.rewriter.EntityRewriter entityRewriter;
    private final com.viaversion.viaversion.rewriter.ItemRewriter itemRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_18To1_17_1() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.packets.EntityPackets.<init>, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.packets.InventoryPackets.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.entityRewriter, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 119
        // Строковые константы: "minecraft:lava_pool_stone_cann...", "minecraft:big_dripleaf_placeab...", "minecraft:wolves_spawnable_on" и еще 14
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.register, com.viaversion.viaversion.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.packets.WorldPackets.register, com.viaversion.viaversion.rewriter.SoundRewriter.<init>, com.viaversion.viaversion.rewriter.SoundRewriter.registerSound и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.entityRewriter, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.itemRewriter, com.viaversion.viaversion.protocols.protocol1_17_1to1_17.ClientboundPackets1_17_1.SOUND, com.viaversion.viaversion.protocols.protocol1_17_1to1_17.ClientboundPackets1_17_1.ENTITY_SOUND, com.viaversion.viaversion.protocols.protocol1_17_1to1_17.ClientboundPackets1_17_1.TAGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 26
        // Строковые константы: "block", "block_marker", "dust" и еще 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.ParticleType.filler, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller.reader
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_18.PARTICLE, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.BLOCK, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.DUST, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.DUST_TRANSITION, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.VAR_INT_ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_18to1_17_1.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.addEntityTracker, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.<init>, com.viaversion.viaversion.api.connection.UserConnection.put
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.getItemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.getEntityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.Protocol1_18To1_17_1.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
