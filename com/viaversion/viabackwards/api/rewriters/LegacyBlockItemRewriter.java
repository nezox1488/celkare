package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/LegacyBlockItemRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class LegacyBlockItemRewriter extends com.viaversion.viabackwards.api.rewriters.ItemRewriterBase {

    // ========== ПОЛЯ ==========
    private static final java.util.Map LEGACY_MAPPINGS;
    protected final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap replacementData;

    // ========== МЕТОДЫ ==========

    protected LegacyBlockItemRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "To", "_", "."
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.String.split, java.lang.String.replace
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.LEGACY_MAPPINGS, com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.replacementData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 122
        // Строковые константы: "display", "display", "Name" и еще 5
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.handleItemToClient, com.viaversion.viaversion.api.minecraft.item.Item.data, com.viaversion.viabackwards.api.data.MappedLegacyBlockItem.getId и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.replacementData, com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int handleBlockID(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.handleBlock, com.viaversion.viabackwards.utils.Block.getId, com.viaversion.viabackwards.utils.Block.getData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viabackwards.utils.Block handleBlock(int arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viabackwards.api.data.MappedLegacyBlockItem.isBlock, com.viaversion.viabackwards.api.data.MappedLegacyBlockItem.getBlock, com.viaversion.viabackwards.utils.Block.getData, com.viaversion.viabackwards.utils.Block.withData
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.replacementData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void handleChunk(com.viaversion.viaversion.api.minecraft.chunks.Chunk arg0) {
        // Байткод инструкций: 328
        // Строковые константы: "x", "y", "z" и еще 3
        // Вызовы методов: java.util.HashMap.<init>, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getBlockEntities, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.replacementData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag getNamedTag(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "display", "§r", "display" и еще 1
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacyBlockItemRewriter.jsonNameFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
