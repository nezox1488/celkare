package com.viaversion.viabackwards.protocol.protocol1_11_1to1_12;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_11_1to1_12/Protocol1_11_1To1_12.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_11_1To1_12 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viabackwards.api.data.BackwardsMappings MAPPINGS;
    private final com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.EntityPackets1_12 entityPackets;
    private final com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12 blockItemPackets;

    // ========== МЕТОДЫ ==========

    public Protocol1_11_1To1_12() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.EntityPackets1_12.<init>, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.entityPackets, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.blockItemPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.register, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.EntityPackets1_12.register, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.SoundPackets1_12.<init>, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.SoundPackets1_12.register, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.ChatPackets1_12.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.blockItemPackets, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.entityPackets, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.TITLE, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.ADVANCEMENTS, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.UNLOCK_RECIPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_12Types$EntityType.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.EntityPackets1_12 getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.entityPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12 getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.blockItemPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasMappingDataToLoad() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.getItemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.getEntityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
