package com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_16to1_15_2/packets/InventoryPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class InventoryPackets extends com.viaversion.viaversion.rewriter.ItemRewriter {

    // ========== МЕТОДЫ ==========

    public InventoryPackets(com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerPackets() {
        // Байткод инструкций: 97
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.InventoryPackets$1.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.registerClientbound, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.InventoryPackets$2.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.InventoryPackets$3.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.InventoryPackets.registerSetCooldown и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.InventoryPackets.protocol, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.OPEN_WINDOW, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.CLOSE_WINDOW, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.WINDOW_PROPERTY, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.COOLDOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 103
        // Строковые константы: "SkullOwner", "Id", "Id" и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.getValue, java.util.UUID.fromString и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.InventoryPackets.protocol, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 58
        // Строковые константы: "SkullOwner", "Id", "Id"
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.data.MappingData.getOldItemId, com.viaversion.viaversion.api.minecraft.item.Item.setIdentifier, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void oldToNewAttributes(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "AttributeModifiers", "AttributeName", "Name" и еще 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void newToOldAttributes(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "AttributeModifiers", "AttributeName", "Name" и еще 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void rewriteAttributeName(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 50
        // Строковые константы: "minecraft:", "minecraft:"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, java.lang.String.startsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerPackets$0(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Short.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.send
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.SET_SLOT, com.viaversion.viaversion.api.type.Type.UNSIGNED_BYTE, com.viaversion.viaversion.api.type.Type.SHORT, com.viaversion.viaversion.api.type.Type.FLAT_VAR_INT_ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
