package com.viaversion.viaversion.protocols.protocol1_11to1_10;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_11to1_10/Protocol1_11To1_10.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_11To1_10 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.protocol.remapper.ValueTransformer toOldByte;
    private final com.viaversion.viaversion.rewriter.EntityRewriter entityRewriter;
    private final com.viaversion.viaversion.api.rewriter.ItemRewriter itemRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_11To1_10() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_11to1_10.metadata.MetadataRewriter1_11To1_10.<init>, com.viaversion.viaversion.protocols.protocol1_11to1_10.packets.InventoryPackets.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.entityRewriter, com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 115
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.register, com.viaversion.viaversion.api.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10$2.<init>, com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.registerClientbound, com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10$3.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.entityRewriter, com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.itemRewriter, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SPAWN_ENTITY, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SPAWN_MOB, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getNewSoundId(int arg0) {
        // Байткод инструкций: 63
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.protocols.protocol1_11to1_10.storage.EntityTracker1_11.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker, com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.getEntityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.rewriter.EntityRewriter access$000(com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.remapper.ValueTransformer access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.Protocol1_11To1_10.toOldByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
