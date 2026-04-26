package com.viaversion.viaversion.protocols.protocol1_9to1_8;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/ItemRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ItemRewriter {

    // ========== ПОЛЯ ==========
    private static final java.util.Map ENTTIY_NAME_TO_ID;
    private static final java.util.Map ENTTIY_ID_TO_NAME;
    private static final java.util.Map POTION_NAME_TO_ID;
    private static final java.util.Map POTION_ID_TO_NAME;
    private static final com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap POTION_INDEX;

    // ========== МЕТОДЫ ==========

    public ItemRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 225
        // Строковые константы: "EntityTag", "EntityTag", "id" и еще 12
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.data, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.ENTTIY_NAME_TO_ID, com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.POTION_NAME_TO_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void rewriteBookToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "pages", " ", "" и еще 2
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.size, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String fixBookSpaceChars(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: " ", "§r"
        // Вызовы методов: java.lang.String.startsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void toClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 188
        // Строковые константы: "id", "EntityTag", "minecraft:" и еще 4
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.data, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, java.lang.Integer.valueOf и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.ENTTIY_ID_TO_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String potionNameFromDamage(short arg0) {
        // Байткод инструкций: 174
        // Строковые константы: "water", "regeneration", "swiftness" и еще 17
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.POTION_ID_TO_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getNewEffectID(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.get, com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.potionNameFromDamage, java.util.Map.get, java.lang.Integer.intValue
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.POTION_INDEX, com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.POTION_NAME_TO_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void registerEntity(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.ENTTIY_ID_TO_NAME, com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.ENTTIY_NAME_TO_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void registerPotion(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.put, java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.POTION_INDEX, com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.POTION_ID_TO_NAME, com.viaversion.viaversion.protocols.protocol1_9to1_8.ItemRewriter.POTION_NAME_TO_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
