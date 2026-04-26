package com.viaversion.viabackwards.protocol.protocol1_14_4to1_15;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_14_4to1_15/Protocol1_14_4To1_15.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_14_4To1_15 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viabackwards.api.data.BackwardsMappings MAPPINGS;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter entityRewriter;
    private final com.viaversion.viabackwards.api.rewriters.TranslatableRewriter translatableRewriter;
    private com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.BlockItemPackets1_15 blockItemPackets;

    // ========== МЕТОДЫ ==========

    public Protocol1_14_4To1_15() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.EntityPackets1_15.<init>, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.entityRewriter, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 88
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.executeAsyncAfterLoaded, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerBossBar, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerComponentPacket, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerCombatEvent и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.MAPPINGS, com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.translatableRewriter, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.BOSSBAR, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.CHAT_MESSAGE, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.COMBAT_EVENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.data.ImmediateRespawn.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_15Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.packets.BlockItemPackets1_15 getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.blockItemPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.rewriters.TranslatableRewriter getTranslatableRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.getItemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_14_4to1_15.Protocol1_14_4To1_15.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
