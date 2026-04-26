package com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_11_1to1_12/packets/BlockItemPackets1_12.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockItemPackets1_12 extends com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter {

    // ========== МЕТОДЫ ==========

    public BlockItemPackets1_12(com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 97
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12$1.<init>, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.Protocol1_11_1To1_12.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.registerSetSlot, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.registerWindowItems, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.registerEntityEquipment и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.protocol, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.MAP_DATA, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.SET_SLOT, com.viaversion.viaversion.api.type.Type.ITEM, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.WINDOW_ITEMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Via|LongArrayTags"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.handleItemToClient, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.handleNbtToClient, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean handleNbtToClient(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Via|LongArrayTags"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.handleItemToServer, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.remove, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.handleNbtToServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void handleNbtToServer(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag fromLongArrayTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.length, com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.getValue, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag fromIntArrayTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.length, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.getValue, com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$registerPackets$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.type, java.lang.Object.equals, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.handleItemToClient
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12 arg0, com.viaversion.viaversion.api.minecraft.chunks.Chunk arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.packets.BlockItemPackets1_12.handleChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
