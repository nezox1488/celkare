package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/packets/InventoryPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class InventoryPackets extends com.viaversion.viaversion.rewriter.ItemRewriter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String NBT_TAG_NAME;

    // ========== МЕТОДЫ ==========

    public InventoryPackets(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerPackets() {
        // Байткод инструкций: 73
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets$1.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.registerClientbound, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets$2.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets$3.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets$4.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets.protocol, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.SET_SLOT, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.WINDOW_ITEMS, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.WINDOW_PROPERTY, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.PLUGIN_MESSAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 801
        // Строковые константы: "Damage", "map", "BlockEntityTag" и еще 49
        // Числовые константы: 65535, 25100288, 25100288, 25100288
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.data, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets.isDamageable, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets.NBT_TAG_NAME, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.BlockIdData.numberIdToString, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.BlockIdData.blockIdMapping, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getNewPluginChannelId(java.lang.String arg0) {
        // Байткод инструкций: 123
        // Строковые константы: "MC|TrList", "MC|Brand", "MC|BOpen" и еще 14
        // Вызовы методов: java.lang.String.hashCode, java.lang.String.equals, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.getChannelMappings, com.google.common.collect.BiMap.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.validateNewChannel и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 771
        // Строковые константы: "EntityTag", "id", "EntityTag" и еще 55
        // Числовые константы: 25100288, 65536, 65535
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.NumberTag.asInt, java.lang.Integer.valueOf, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.remove и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets.NBT_TAG_NAME, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.BlockIdData.fallbackReverseMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getOldPluginChannelId(java.lang.String arg0) {
        // Байткод инструкций: 131
        // Строковые константы: "minecraft:trader_list", "minecraft:book_open", "minecraft:debug/paths" и еще 13
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.validateNewChannel, java.lang.String.hashCode, java.lang.String.equals, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.getChannelMappings, com.google.common.collect.BiMap.inverse и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isDamageable(int arg0) {
        // Байткод инструкций: 60
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
