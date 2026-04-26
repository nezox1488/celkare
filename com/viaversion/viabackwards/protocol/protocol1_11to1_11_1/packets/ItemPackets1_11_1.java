package com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_11to1_11_1/packets/ItemPackets1_11_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ItemPackets1_11_1 extends com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter {

    // ========== ПОЛЯ ==========
    private com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter enchantmentRewriter;

    // ========== МЕТОДЫ ==========

    public ItemPackets1_11_1(com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.Protocol1_11To1_11_1 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.registerSetSlot, com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.registerWindowItems, com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.registerEntityEquipment, com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1$1.<init>, com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.Protocol1_11To1_11_1.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.SET_SLOT, com.viaversion.viaversion.api.type.Type.ITEM, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.WINDOW_ITEMS, com.viaversion.viaversion.api.type.Type.ITEM_ARRAY, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.ClientboundPackets1_9_3.ENTITY_EQUIPMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 13
        // Строковые константы: "§7Sweeping Edge"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.<init>, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.registerEnchantment
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.nbtTagName, com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "ench", "StoredEnchantments"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.handleItemToClient, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.rewriteEnchantmentsToClient
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "|ench", "|StoredEnchantments"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.handleItemToServer, com.viaversion.viaversion.api.minecraft.item.Item.tag, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.nbtTagName, com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$registerPackets$0(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.type, java.lang.Object.equals, com.viaversion.viaversion.api.minecraft.metadata.Metadata.getValue, com.viaversion.viabackwards.protocol.protocol1_11to1_11_1.packets.ItemPackets1_11_1.handleItemToClient
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
