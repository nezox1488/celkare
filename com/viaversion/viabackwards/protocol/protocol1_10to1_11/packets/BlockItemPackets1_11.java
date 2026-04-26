package com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_10to1_11/packets/BlockItemPackets1_11.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockItemPackets1_11 extends com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter {

    // ========== ПОЛЯ ==========
    private com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter enchantmentRewriter;

    // ========== МЕТОДЫ ==========

    public BlockItemPackets1_11(com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 116
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11$1.<init>, com.viaversion.viabackwards.protocol.protocol1_10to1_11.Protocol1_10To1_11.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11$2.<init>, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.registerEntityEquipment, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11$3.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.protocol, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SET_SLOT, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.WINDOW_ITEMS, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.ENTITY_EQUIPMENT, com.viaversion.viaversion.api.type.Type.ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 41
        // Строковые константы: "§cCurse of Vanishing", "§cCurse of Binding"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.computeIfAbsent, com.viaversion.viabackwards.api.data.MappedLegacyBlockItem.setBlockEntityHandler, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.<init>, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.registerEnchantment, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.setHideLevelForEnchants
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.replacementData, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.nbtTagName, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "ench", "StoredEnchantments"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.handleItemToClient, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toClientItem, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.rewriteEnchantmentsToClient
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 58
        // Строковые константы: "|ench", "|StoredEnchantments"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.handleItemToServer, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toServerItem, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.nbtTagName, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isLlama(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "EntityHorse"
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.WindowTracker.getInventory, java.lang.String.equals, com.viaversion.viaversion.api.connection.UserConnection.getEntityTracker, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.WindowTracker.getEntityId
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.LIAMA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Optional getChestedHorse(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "EntityHorse"
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.WindowTracker.getInventory, java.lang.String.equals, com.viaversion.viaversion.api.connection.UserConnection.getEntityTracker, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.WindowTracker.getEntityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getNewSlotId(com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage arg0, int arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage.isChested, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage.getLiamaStrength и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getOldSlotId(com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage arg0, int arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage.isChested, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage.getLiamaStrength и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.viaversion.viaversion.api.minecraft.item.Item getNewItem(com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage arg0, int arg1, com.viaversion.viaversion.api.minecraft.item.Item arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "§4SLOT DISABLED"
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage.isChested, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage.getLiamaStrength, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.getNamedTag, com.viaversion.viaversion.api.minecraft.item.DataItem.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag lambda$registerRewrites$2(int arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toClientSpawner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viabackwards.api.data.MappedLegacyBlockItem lambda$registerRewrites$1(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viabackwards.api.data.MappedLegacyBlockItem.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$registerPackets$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.type, java.lang.Object.equals, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.handleItemToClient
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$000(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11 arg0, com.viaversion.viaversion.api.connection.UserConnection arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.isLlama
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Optional access$100(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11 arg0, com.viaversion.viaversion.api.connection.UserConnection arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.getChestedHorse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11 arg0, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.getNewSlotId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.viaversion.viaversion.api.minecraft.item.Item access$300(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11 arg0, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage arg1, int arg2, com.viaversion.viaversion.api.minecraft.item.Item arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.getNewItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$400(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11 arg0, com.viaversion.viabackwards.protocol.protocol1_10to1_11.storage.ChestedHorseStorage arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.getOldSlotId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$500(com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11 arg0, com.viaversion.viaversion.api.minecraft.chunks.Chunk arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_10to1_11.packets.BlockItemPackets1_11.handleChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
