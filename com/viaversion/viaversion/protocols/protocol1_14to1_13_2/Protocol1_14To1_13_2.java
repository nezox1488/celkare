package com.viaversion.viaversion.protocols.protocol1_14to1_13_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_14to1_13_2/Protocol1_14To1_13_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_14To1_13_2 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData MAPPINGS;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter metadataRewriter;
    private final com.viaversion.viaversion.api.rewriter.ItemRewriter itemRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_14To1_13_2() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.metadata.MetadataRewriter1_14To1_13_2.<init>, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 57
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.register, com.viaversion.viaversion.api.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.EntityPackets.register, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets.register, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.PlayerPackets.register и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.itemRewriter, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.SOUND, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.STATISTICS, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.CHAT_MESSAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 52
        // Строковые константы: "block", "dust", "falling_dust" и еще 5
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.getMappingData, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData.getBlockStateMappings, com.viaversion.viaversion.api.data.Mappings.getNewId, com.viaversion.viaversion.api.type.types.minecraft.ParticleType.filler, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller.reader и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets.air, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets.voidAir, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets.caveAir, com.viaversion.viaversion.api.type.types.version.Types1_13_2.PARTICLE, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker, com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.metadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
