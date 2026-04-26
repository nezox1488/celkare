package com.viaversion.viaversion.protocols.protocol1_12to1_11_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_12to1_11_1/Protocol1_12To1_11_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_12To1_11_1 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.rewriter.EntityRewriter metadataRewriter;
    private final com.viaversion.viaversion.api.rewriter.ItemRewriter itemRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_12To1_11_1() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.metadata.MetadataRewriter1_12To1_11_1.<init>, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.packets.InventoryPackets.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 82
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.register, com.viaversion.viaversion.api.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1$1.<init>, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.registerClientbound, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1$2.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.metadataRewriter, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.itemRewriter, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SPAWN_ENTITY, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SPAWN_MOB, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.CHAT_MESSAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getNewSoundId(int arg0) {
        // Байткод инструкций: 49
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void register(com.viaversion.viaversion.api.platform.providers.ViaProviders arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.providers.InventoryQuickMoveProvider.<init>, com.viaversion.viaversion.api.platform.providers.ViaProviders.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker, com.viaversion.viaversion.api.connection.UserConnection.has, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_12Types$EntityType.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.metadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.getEntityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.rewriter.EntityRewriter access$000(com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.Protocol1_12To1_11_1.metadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
