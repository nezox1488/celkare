package com.viaversion.viabackwards.protocol.protocol1_9_4to1_10;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_9_4to1_10/Protocol1_9_4To1_10.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_9_4To1_10 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viabackwards.api.data.BackwardsMappings MAPPINGS;
    private static final com.viaversion.viaversion.api.protocol.remapper.ValueTransformer TO_OLD_PITCH;
    private final com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.packets.EntityPackets1_10 entityPackets;
    private final com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.packets.BlockItemPackets1_10 blockItemPackets;

    // ========== МЕТОДЫ ==========

    public Protocol1_9_4To1_10() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.packets.EntityPackets1_10.<init>, com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.packets.BlockItemPackets1_10.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.entityPackets, com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.blockItemPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.packets.EntityPackets1_10.register, com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.packets.BlockItemPackets1_10.register, com.viaversion.viabackwards.api.rewriters.SoundRewriter.<init>, com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10$2.<init>, com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.entityPackets, com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.blockItemPackets, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.NAMED_SOUND, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SOUND, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ServerboundPackets1_9_3.RESOURCE_PACK_STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.data.BackwardsMappings getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.packets.EntityPackets1_10 getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.entityPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.packets.BlockItemPackets1_10 getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.blockItemPackets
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
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.getItemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.getEntityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.ValueTransformer access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_9_4to1_10.Protocol1_9_4To1_10.TO_OLD_PITCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
