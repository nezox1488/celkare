package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/LegacyEnchantmentRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LegacyEnchantmentRewriter {

    // ========== ПОЛЯ ==========
    private final java.util.Map enchantmentMappings;
    private final java.lang.String nbtTagName;
    private java.util.Set hideLevelForEnchants;

    // ========== МЕТОДЫ ==========

    public LegacyEnchantmentRewriter(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.enchantmentMappings, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerEnchantment(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Short.valueOf, java.util.Map.put
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.enchantmentMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rewriteEnchantmentsToClient(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 262
        // Строковые константы: "StoredEnchantments", "ench", "id" и еще 13
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.<init>, java.util.ArrayList.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.clone, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.enchantmentMappings, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.hideLevelForEnchants, com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rewriteEnchantmentsToServer(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 187
        // Строковые константы: "StoredEnchantments", "ench", "|" и еще 10
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.remove, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHideLevelForEnchants(int[] arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.HashSet.<init>, java.lang.Short.valueOf, java.util.Set.add
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyEnchantmentRewriter.hideLevelForEnchants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
