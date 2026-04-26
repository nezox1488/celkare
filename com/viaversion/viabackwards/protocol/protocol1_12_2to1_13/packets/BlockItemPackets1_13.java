package com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_12_2to1_13/packets/BlockItemPackets1_13.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockItemPackets1_13 extends com.viaversion.viabackwards.api.rewriters.ItemRewriter {

    // ========== ПОЛЯ ==========
    private final java.util.Map enchantmentMappings;
    private final java.lang.String extraNbtTag;

    // ========== МЕТОДЫ ==========

    public BlockItemPackets1_13(com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.Protocol1_12_2To1_13 arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "VB|", "|2"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.ItemRewriter.<init>, java.util.HashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.enchantmentMappings, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.extraNbtTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isDamageable(int arg0) {
        // Байткод инструкций: 60
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void registerPackets() {
        // Байткод инструкций: 136
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13$1.<init>, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.Protocol1_12_2To1_13.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13$2.<init>, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13$3.<init>, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13$4.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.COOLDOWN, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.BLOCK_ACTION, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.BLOCK_ENTITY_DATA, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.UNLOAD_CHUNK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 25
        // Строковые константы: "minecraft:loyalty", "§7Loyalty", "minecraft:impaling" и еще 5
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.enchantmentMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 206
        // Строковые константы: "Failed to get 1.12 item for ", "Damage", "map" и еще 5
        // Числовые константы: 15007744, 65536, 65535
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.remove, com.viaversion.viaversion.libs.opennbt.tag.builtin.NumberTag.asInt, java.lang.Integer.valueOf и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.extraNbtTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int itemIdToRaw(int arg0, com.viaversion.viaversion.api.minecraft.item.Item arg1, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg2) {
        // Байткод инструкций: 53
        // Строковые константы: "EntityTag", "id", "EntityTag"
        // Числовые константы: 25100288
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.SpawnEggRewriter.getEntityId, java.util.Optional.isPresent, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.api.minecraft.item.Item.setTag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void rewriteCanPlaceToClient(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.lang.String arg1) {
        // Байткод инструкций: 110
        // Строковые константы: "|", "minecraft:", ""
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.extraNbtTag, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.BlockIdData.fallbackReverseMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rewriteEnchantmentsToClient(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 476
        // Строковые константы: "StoredEnchantments", "Enchantments", "id" и еще 23
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.<init>, java.util.ArrayList.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.clone, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.enchantmentMappings, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS, java.util.Locale.ENGLISH, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.extraNbtTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 338
        // Строковые константы: "Damage", "map", "display" и еще 9
        // Числовые константы: 65535, 25100288, 25100288
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.data, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.isDamageable, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init> и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.extraNbtTag, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void rewriteCanPlaceToServer(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.lang.String arg1) {
        // Байткод инструкций: 134
        // Строковые константы: "|", "minecraft:", ""
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.remove и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.extraNbtTag, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.BlockIdData.numberIdToString, java.util.Locale.ROOT, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.BlockIdData.blockIdMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rewriteEnchantmentsToServer(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 281
        // Строковые константы: "StoredEnchantments", "Enchantments", "ench" и еще 19
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.extraNbtTag, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invertShieldAndBannerId(com.viaversion.viaversion.api.minecraft.item.Item arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 80
        // Строковые константы: "BlockEntityTag", "Base", "Patterns" и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntTag.asInt, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntTag.setValue, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void flowerPotSpecialTreatment(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, com.viaversion.viaversion.api.minecraft.Position arg2) throws java.lang.Exception {
        // Байткод инструкций: 74
        // Строковые константы: "minecraft:flower_pot"
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.block_entity_handlers.FlowerPotHandler.isFlowah, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProviders, com.viaversion.viaversion.api.platform.providers.ViaProviders.get, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.providers.BackwardsBlockEntityProvider.transform и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.POSITION, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.Protocol1_12_2To1_13.MAPPINGS, com.viaversion.viaversion.api.type.Type.UNSIGNED_BYTE, com.viaversion.viaversion.api.type.Type.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$100(com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$200(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, com.viaversion.viaversion.api.minecraft.Position arg2) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.flowerPotSpecialTreatment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$300(com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$400(com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$500(com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$600(com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$700(com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.packets.BlockItemPackets1_13.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
