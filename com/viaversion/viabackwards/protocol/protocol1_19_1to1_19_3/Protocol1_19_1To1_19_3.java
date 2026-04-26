package com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_19_1to1_19_3/Protocol1_19_1To1_19_3.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_19_1To1_19_3 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.data.BackwardsMappings MAPPINGS;
    private static final com.viaversion.viaversion.api.type.types.ByteArrayType$OptionalByteArrayType OPTIONAL_SIGNATURE_BYTES_TYPE;
    private static final com.viaversion.viaversion.api.type.types.ByteArrayType SIGNATURE_BYTES_TYPE;
    private final com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3 entityRewriter;
    private final com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.BlockItemPackets1_19_3 itemRewriter;
    private final com.viaversion.viabackwards.api.rewriters.TranslatableRewriter translatableRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_19_1To1_19_3() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.<init>, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.BlockItemPackets1_19_3.<init>, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.entityRewriter, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.itemRewriter, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 187
        // Строковые константы: "minecraft:non_flammable_wood", "minecraft:overworld_natural_lo..."
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.executeAsyncAfterLoaded, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerComponentPacket, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerBossBar, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerDisconnect, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerTabList и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.translatableRewriter, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.SYSTEM_CHAT, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.ACTIONBAR, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.TITLE_TEXT, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.TITLE_SUBTITLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.storage.ChatSessionStorage.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.storage.ChatTypeStorage1_19_3.<init>, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.addEntityTracker
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_19_3Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.rewriters.TranslatableRewriter getTranslatableRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$registerPackets$0() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.data.BackwardsMappings.load, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.packets.EntityPackets1_19_3.onMappingDataLoaded
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.MAPPINGS, com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.type.types.ByteArrayType$OptionalByteArrayType access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.OPTIONAL_SIGNATURE_BYTES_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.type.types.ByteArrayType access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.SIGNATURE_BYTES_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viabackwards.api.rewriters.TranslatableRewriter access$200(com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19_1to1_19_3.Protocol1_19_1To1_19_3.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
