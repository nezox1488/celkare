package com.viaversion.viabackwards.api.data;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/data/BackwardsMappings.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BackwardsMappings extends com.viaversion.viaversion.api.data.MappingDataBase {

    // ========== ПОЛЯ ==========
    private final java.lang.Class vvProtocolClass;
    private com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap backwardsItemMappings;
    private java.util.Map backwardsSoundMappings;
    private java.util.Map entityNames;

    // ========== МЕТОДЫ ==========

    public BackwardsMappings(java.lang.String arg0, java.lang.String arg1, java.lang.Class arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viabackwards.api.data.BackwardsMappings.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BackwardsMappings(java.lang.String arg0, java.lang.String arg1, java.lang.Class arg2, boolean arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.<init>, java.lang.Class.isAssignableFrom, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.vvProtocolClass, com.viaversion.viabackwards.api.data.BackwardsMappings.loadItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void loadExtras(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "items", "items", "items" и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viabackwards.api.data.BackwardsMappings.shouldWarnOnMissing, com.viaversion.viabackwards.api.data.VBMappingDataLoader.loadItemMappings, com.viaversion.viabackwards.api.data.VBMappingDataLoader.objectToNamespacedMap, com.viaversion.viabackwards.api.data.VBMappingDataLoader.objectToMap и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.backwardsItemMappings, com.viaversion.viabackwards.api.data.BackwardsMappings.backwardsSoundMappings, com.viaversion.viabackwards.api.data.BackwardsMappings.entityNames, com.viaversion.viabackwards.api.data.BackwardsMappings.vvProtocolClass, com.viaversion.viabackwards.api.data.BackwardsMappings.itemMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.api.data.Mappings loadFromArray(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, java.lang.String arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.has, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viabackwards.api.data.VBMappings.vbBuilder, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonArray, com.viaversion.viaversion.api.data.Mappings$Builder.unmapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.data.Mappings loadFromObject(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, java.lang.String arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.has, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viabackwards.api.data.VBMappings.vbBuilder, com.viaversion.viaversion.api.data.Mappings$Builder.unmapped, com.viaversion.viaversion.api.data.Mappings$Builder.mapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.gson.JsonObject loadDiffFile() {
        // Байткод инструкций: 18
        // Строковые константы: "mapping-", "to", ".json"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viabackwards.api.data.VBMappingDataLoader.loadFromDataDir
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.newVersion, com.viaversion.viabackwards.api.data.BackwardsMappings.oldVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void loadVBExtras(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean shouldWarnOnMissing(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "blocks", "statistics", "entities"
        // Вызовы методов: java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.logging.Logger getLogger() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNewItemId(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.util.Int2IntBiMap.get
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.itemMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNewBlockId(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.data.Mappings.getNewId
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.blockMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOldItemId(int arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "item"
        // Вызовы методов: com.viaversion.viaversion.util.Int2IntBiMap.inverse, com.viaversion.viaversion.util.Int2IntBiMap.get, com.viaversion.viabackwards.api.data.BackwardsMappings.checkValidity
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.itemMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viabackwards.api.data.MappedItem getMappedItem(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.backwardsItemMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMappedNamedSound(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "minecraft:"
        // Вызовы методов: java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.Map.get
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.backwardsSoundMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String mappedEntityName(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "No entity mappings found when ..."
        // Вызовы методов: com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.entityNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap getBackwardsItemMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.backwardsItemMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getBackwardsSoundMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.api.data.BackwardsMappings.backwardsSoundMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
