package com.viaversion.viabackwards.protocol.protocol1_16_4to1_17;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_16_4to1_17/Protocol1_16_4To1_17.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_16_4To1_17 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viabackwards.api.data.BackwardsMappings MAPPINGS;
    private static final int[] EMPTY_ARRAY;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter entityRewriter;
    private final com.viaversion.viabackwards.api.rewriters.TranslatableRewriter translatableRewriter;
    private com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.BlockItemPackets1_17 blockItemPackets;

    // ========== МЕТОДЫ ==========

    public Protocol1_16_4To1_17() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.packets.EntityPackets1_17.<init>, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.entityRewriter, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 147
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.executeAsyncAfterLoaded, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerComponentPacket, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerBossBar, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerDisconnect и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.MAPPINGS, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.translatableRewriter, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.CHAT_MESSAGE, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.BOSSBAR, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.DISCONNECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.addEntityTracker, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.storage.PingRequests.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.storage.PlayerLastCursorItem.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_17Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.rewriters.TranslatableRewriter getTranslatableRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void mergePacket(com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 arg0, com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ClientboundPackets1_16_2 arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17$8.<init>, com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.registerClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.blockItemPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_16_4to1_17.Protocol1_16_4To1_17.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
