package com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_15_2to1_16/packets/BlockItemPackets1_16.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class BlockItemPackets1_16 extends com.viaversion.viabackwards.api.rewriters.ItemRewriter {

    // ========== ПОЛЯ ==========
    private com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter enchantmentRewriter;

    // ========== МЕТОДЫ ==========

    public BlockItemPackets1_16(com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16 arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.ItemRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 135
        // Вызовы методов: com.viaversion.viaversion.rewriter.BlockRewriter.<init>, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.data.RecipeRewriter1_14.<init>, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16$1.<init>, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16.registerSetCooldown и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16.protocol, com.viaversion.viaversion.api.type.Type.POSITION1_14, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.DECLARE_RECIPES, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.COOLDOWN, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.WINDOW_ITEMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleBlockEntity(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 110
        // Строковые константы: "id", "minecraft:conduit", "Target" и еще 6
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, java.lang.String.equals, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.remove, com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.getValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerRewrites() {
        // Байткод инструкций: 12
        // Строковые константы: "minecraft:soul_speed", "§7Soul Speed"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.<init>, com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.registerEnchantment
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 58
        // Строковые константы: "SkullOwner", "Id", "Id"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.ItemRewriter.handleItemToClient, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.getValue и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "SkullOwner", "Id", "Id"
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viabackwards.api.rewriters.ItemRewriter.handleItemToServer, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.getValue и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16.enchantmentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.packets.BlockItemPackets1_16.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
