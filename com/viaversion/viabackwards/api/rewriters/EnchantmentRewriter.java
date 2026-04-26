package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/EnchantmentRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EnchantmentRewriter {

    // ========== ПОЛЯ ==========
    private final java.util.Map enchantmentMappings;
    private final com.viaversion.viabackwards.api.rewriters.ItemRewriter itemRewriter;
    private final boolean jsonFormat;

    // ========== МЕТОДЫ ==========

    public EnchantmentRewriter(com.viaversion.viabackwards.api.rewriters.ItemRewriter arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.enchantmentMappings, com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.itemRewriter, com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.jsonFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EnchantmentRewriter(com.viaversion.viabackwards.api.rewriters.ItemRewriter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerEnchantment(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.enchantmentMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Enchantments", "StoredEnchantments"
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.rewriteEnchantmentsToClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "|Enchantments", "|StoredEnchantments"
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, java.lang.StringBuilder.<init>, com.viaversion.viabackwards.api.rewriters.ItemRewriter.getNbtTagName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rewriteEnchantmentsToClient(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 184
        // Строковые константы: "StoredEnchantments", "Enchantments", "id" и еще 9
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, java.util.ArrayList.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.enchantmentMappings, com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.itemRewriter, com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.jsonFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rewriteEnchantmentsToServer(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "StoredEnchantments", "Enchantments"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.ItemRewriter.restoreListTag
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EnchantmentRewriter.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getRomanNumber(int arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "I", "II", "III" и еще 7
        // Вызовы методов: java.lang.Integer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
