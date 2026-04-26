package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/ItemRewriterBase.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ItemRewriterBase extends com.viaversion.viaversion.rewriter.ItemRewriter {

    // ========== ПОЛЯ ==========
    protected final java.lang.String nbtTagName;
    protected final boolean jsonNameFormat;

    // ========== МЕТОДЫ ==========

    protected ItemRewriterBase(com.viaversion.viabackwards.api.BackwardsProtocol arg0, boolean arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "VB|"
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getSimpleName
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.jsonNameFormat, com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.rewriter.ItemRewriter.handleItemToServer, com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.restoreDisplayTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean hasBackupTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "|o"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.contains
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void saveStringTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag arg1, java.lang.String arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "|o"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.contains, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void saveListTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag arg1, java.lang.String arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "|o"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.contains, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void restoreDisplayTag(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "display", "|customName", "Name" и еще 2
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void restoreStringTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "|o"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.remove, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void restoreListTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "|o"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.remove, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.getValue
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getNbtTagName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
