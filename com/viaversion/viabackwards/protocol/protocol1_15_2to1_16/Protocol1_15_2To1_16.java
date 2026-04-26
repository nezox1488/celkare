package com.viaversion.viabackwards.protocol.protocol1_15_2to1_16;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_15_2to1_16/Protocol1_15_2To1_16.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_15_2To1_16 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.data.BackwardsMappings MAPPINGS;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter entityRewriter;
    private final com.viaversion.viabackwards.api.rewriters.TranslatableRewriter translatableRewriter;
    private com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16 blockItemPackets;

    // ========== МЕТОДЫ ==========

    public Protocol1_15_2To1_16() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.EntityPackets1_16.<init>, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.chat.TranslatableRewriter1_16.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.entityRewriter, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 135
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.executeAsyncAfterLoaded, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerBossBar, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerCombatEvent, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerDisconnect и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.MAPPINGS, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.translatableRewriter, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.BOSSBAR, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.COMBAT_EVENT, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.DISCONNECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.storage.PlayerSneakStorage.<init>, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.data.WorldNameTracker.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.rewriters.TranslatableRewriter getTranslatableRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16 getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.blockItemPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.getItemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viabackwards.api.rewriters.TranslatableRewriter access$000(com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
