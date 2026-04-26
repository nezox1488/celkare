package com.viaversion.viabackwards.protocol.protocol1_18_2to1_19;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_18_2to1_19/Protocol1_18_2To1_19.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_18_2To1_19 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.data.BackwardsMappings MAPPINGS;
    private static final java.util.UUID ZERO_UUID;
    private static final byte[] EMPTY_BYTES;
    private final com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19 entityRewriter;
    private final com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.BlockItemPackets1_19 blockItemPackets;
    private final com.viaversion.viabackwards.api.rewriters.TranslatableRewriter translatableRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_18_2To1_19() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.<init>, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.BlockItemPackets1_19.<init>, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.entityRewriter, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.blockItemPackets, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 201
        // Строковые константы: "minecraft:banner_pattern", "minecraft:instrument", "minecraft:cat_variant" и еще 7
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.executeAsyncAfterLoaded, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerComponentPacket, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerBossBar, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerDisconnect, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerTabList и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.translatableRewriter, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.ACTIONBAR, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.TITLE_TEXT, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.TITLE_SUBTITLE, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.BOSSBAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.addEntityTracker
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.rewriters.TranslatableRewriter getTranslatableRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.blockItemPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$registerPackets$0() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.data.BackwardsMappings.load, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.packets.EntityPackets1_19.onMappingDataLoaded
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.MAPPINGS, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viabackwards.api.rewriters.TranslatableRewriter access$000(com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.UUID access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.ZERO_UUID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.EMPTY_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
