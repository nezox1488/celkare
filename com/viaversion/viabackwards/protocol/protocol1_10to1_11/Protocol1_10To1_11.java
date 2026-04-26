package com.viaversion.viabackwards.protocol.protocol1_10to1_11;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_10to1_11/Protocol1_10To1_11.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_10To1_11 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viabackwards.api.data.BackwardsMappings MAPPINGS;
    private final com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11 entityPackets;
    private com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11 blockItemPackets;

    // ========== МЕТОДЫ ==========

    public Protocol1_10To1_11() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.entityPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.<init>, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.register, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11.register, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.PlayerPackets1_11.<init>, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.PlayerPackets1_11.register
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.blockItemPackets, com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.entityPackets, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.NAMED_SOUND, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.EntityPackets1_11 getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.entityPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11 getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.blockItemPackets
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
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.getItemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.getEntityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
