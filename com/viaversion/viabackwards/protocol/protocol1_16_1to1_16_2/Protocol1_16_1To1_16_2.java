package com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_16_1to1_16_2/Protocol1_16_1To1_16_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_16_1To1_16_2 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viabackwards.api.data.BackwardsMappings MAPPINGS;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter entityRewriter;
    private final com.viaversion.viabackwards.api.rewriters.TranslatableRewriter translatableRewriter;
    private com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.BlockItemPackets1_16_2 blockItemPackets;

    // ========== МЕТОДЫ ==========

    public Protocol1_16_1To1_16_2() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.EntityPackets1_16_2.<init>, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.entityRewriter, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 97
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.executeAsyncAfterLoaded, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerBossBar, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerCombatEvent, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerDisconnect и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.MAPPINGS, com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.translatableRewriter, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.BOSSBAR, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.COMBAT_EVENT, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2.DISCONNECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.storage.BiomeStorage.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_16_2Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.rewriters.TranslatableRewriter getTranslatableRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.packets.BlockItemPackets1_16_2 getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.blockItemPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.getItemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viabackwards.api.rewriters.TranslatableRewriter access$000(com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_1to1_16_2.Protocol1_16_1To1_16_2.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
