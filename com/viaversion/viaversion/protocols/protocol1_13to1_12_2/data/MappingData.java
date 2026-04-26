package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/data/MappingData.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MappingData extends com.viaversion.viaversion.api.data.MappingDataBase {

    // ========== ПОЛЯ ==========
    private final java.util.Map blockTags;
    private final java.util.Map itemTags;
    private final java.util.Map fluidTags;
    private final com.google.common.collect.BiMap oldEnchantmentsIds;
    private final java.util.Map translateMapping;
    private final java.util.Map mojangTranslation;
    private final com.google.common.collect.BiMap channelMappings;

    // ========== МЕТОДЫ ==========

    public MappingData() {
        // Байткод инструкций: 36
        // Строковые константы: "1.12", "1.13"
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.<init>, java.util.HashMap.<init>, com.google.common.collect.HashBiMap.create
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.blockTags, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.itemTags, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.fluidTags, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.oldEnchantmentsIds, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.translateMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void loadExtras(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2) {
        // Байткод инструкций: 300
        // Строковые константы: "block_tags", "item_tags", "fluid_tags" и еще 12
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.loadTags, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.loadEnchantments, com.viaversion.viaversion.api.data.IntArrayMappings.builder, com.viaversion.viaversion.api.data.Mappings$Builder.customEntrySize и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.blockTags, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.itemTags, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.fluidTags, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.oldEnchantmentsIds, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.enchantmentMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.api.data.Mappings loadFromObject(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, java.lang.String arg3) {
        // Байткод инструкций: 25
        // Строковые константы: "blocks", "blocks", "blockstates"
        // Вызовы методов: java.lang.String.equals, com.viaversion.viaversion.api.data.IntArrayMappings.builder, com.viaversion.viaversion.api.data.Mappings$Builder.customEntrySize, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viaversion.api.data.Mappings$Builder.unmapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String validateNewChannel(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "minecraft:", "minecraft"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.isValid1_13Channel, java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isValid1_13Channel(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "([0-9a-z_.-]+:)?[0-9a-z_/.-]+"
        // Вызовы методов: java.lang.String.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void loadTags(java.util.Map arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadEnchantments(java.util.Map arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getBlockTags() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.blockTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getItemTags() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.itemTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getFluidTags() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.fluidTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.BiMap getOldEnchantmentsIds() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.oldEnchantmentsIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getTranslateMapping() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.translateMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getMojangTranslation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.mojangTranslation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.BiMap getChannelMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.channelMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
