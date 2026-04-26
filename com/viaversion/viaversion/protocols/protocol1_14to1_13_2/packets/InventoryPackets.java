package com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_14to1_13_2/packets/InventoryPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class InventoryPackets extends com.viaversion.viaversion.rewriter.ItemRewriter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String NBT_TAG_NAME;
    private static final java.util.Set REMOVED_RECIPE_TYPES;
    private static final com.viaversion.viaversion.rewriter.ComponentRewriter COMPONENT_REWRITER;

    // ========== МЕТОДЫ ==========

    public InventoryPackets(com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerPackets() {
        // Байткод инструкций: 77
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.registerSetCooldown, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.registerAdvancements, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets$2.<init>, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.registerClientbound, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.registerWindowItems и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.COOLDOWN, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.ADVANCEMENTS, com.viaversion.viaversion.api.type.Type.FLAT_VAR_INT_ITEM, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.protocol, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.OPEN_WINDOW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "display", "Lore", "|Lore"
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData.getNewItemId, com.viaversion.viaversion.api.minecraft.item.Item.setIdentifier, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.MAPPINGS, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.NBT_TAG_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "display", "Lore", "|Lore" и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.MappingData.getOldItemId, com.viaversion.viaversion.api.minecraft.item.Item.setIdentifier, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.MAPPINGS, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.NBT_TAG_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.rewriter.ComponentRewriter access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.COMPONENT_REWRITER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.InventoryPackets.REMOVED_RECIPE_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
