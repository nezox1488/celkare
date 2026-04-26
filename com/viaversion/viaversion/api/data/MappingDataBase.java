package com.viaversion.viaversion.api.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/data/MappingDataBase.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MappingDataBase implements com.viaversion.viaversion.api.data.MappingData {

    // ========== ПОЛЯ ==========
    protected final java.lang.String oldVersion;
    protected final java.lang.String newVersion;
    protected final boolean hasDiffFile;
    protected com.viaversion.viaversion.util.Int2IntBiMap itemMappings;
    protected com.viaversion.viaversion.api.data.FullMappings argumentTypeMappings;
    protected com.viaversion.viaversion.api.data.FullMappings entityMappings;
    protected com.viaversion.viaversion.api.data.ParticleMappings particleMappings;
    protected com.viaversion.viaversion.api.data.Mappings blockMappings;
    protected com.viaversion.viaversion.api.data.Mappings blockStateMappings;
    protected com.viaversion.viaversion.api.data.Mappings blockEntityMappings;
    protected com.viaversion.viaversion.api.data.Mappings soundMappings;
    protected com.viaversion.viaversion.api.data.Mappings statisticsMappings;
    protected com.viaversion.viaversion.api.data.Mappings enchantmentMappings;
    protected com.viaversion.viaversion.api.data.Mappings paintingMappings;
    protected java.util.Map tags;
    protected boolean loadItems;

    // ========== МЕТОДЫ ==========

    public MappingDataBase(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MappingDataBase(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.loadItems, com.viaversion.viaversion.api.data.MappingDataBase.oldVersion, com.viaversion.viaversion.api.data.MappingDataBase.newVersion, com.viaversion.viaversion.api.data.MappingDataBase.hasDiffFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void load() {
        // Байткод инструкций: 237
        // Строковые константы: "Loading ", " -> ", " mappings..." и еще 24
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.getLogger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.logging.Logger.info и другие...
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.oldVersion, com.viaversion.viaversion.api.data.MappingDataBase.newVersion, com.viaversion.viaversion.api.data.MappingDataBase.hasDiffFile, com.viaversion.viaversion.api.data.MappingDataBase.blockMappings, com.viaversion.viaversion.api.data.MappingDataBase.blockStateMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.api.data.FullMappings loadFullMappings(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, java.lang.String arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.loadFromArray, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonArray, com.viaversion.viaversion.api.data.FullMappingsBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void loadTags(com.viaversion.viaversion.api.minecraft.RegistryType arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap arg2) {
        // Байткод инструкций: 110
        // Строковые константы: "minecraft:", "", " Tags contains invalid type id..." и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.RegistryType.resourceLocation, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viaversion.libs.gson.JsonObject.size, java.util.ArrayList.<init>, com.viaversion.viaversion.libs.gson.JsonObject.entrySet и другие...
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNewBlockStateId(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "blockstate"
        // Вызовы методов: com.viaversion.viaversion.api.data.Mappings.getNewId, com.viaversion.viaversion.api.data.MappingDataBase.checkValidity
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.blockStateMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNewBlockId(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "block"
        // Вызовы методов: com.viaversion.viaversion.api.data.Mappings.getNewId, com.viaversion.viaversion.api.data.MappingDataBase.checkValidity
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.blockMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNewItemId(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "item"
        // Вызовы методов: com.viaversion.viaversion.util.Int2IntBiMap.get, com.viaversion.viaversion.api.data.MappingDataBase.checkValidity
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.itemMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOldItemId(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.util.Int2IntBiMap.inverse, com.viaversion.viaversion.util.Int2IntBiMap.get
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.itemMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNewParticleId(int arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "particles"
        // Вызовы методов: com.viaversion.viaversion.api.data.ParticleMappings.mappings, com.viaversion.viaversion.api.data.Mappings.getNewId, com.viaversion.viaversion.api.data.MappingDataBase.checkValidity
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.particleMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getTags(com.viaversion.viaversion.api.minecraft.RegistryType arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.util.Int2IntBiMap getItemMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.itemMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.ParticleMappings getParticleMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.particleMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.Mappings getBlockMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.blockMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.Mappings getBlockEntityMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.blockEntityMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.Mappings getBlockStateMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.blockStateMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.Mappings getSoundMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.soundMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.Mappings getStatisticsMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.statisticsMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.Mappings getEnchantmentMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.enchantmentMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.FullMappings getEntityMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.entityMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.FullMappings getArgumentTypeMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.argumentTypeMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.Mappings getPaintingMappings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.paintingMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.data.Mappings loadFromArray(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, java.lang.String arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.has, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viaversion.api.data.IntArrayMappings.builder, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonArray, com.viaversion.viaversion.api.data.Mappings$Builder.unmapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.data.Mappings loadFromObject(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, java.lang.String arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.has, com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonObject, com.viaversion.viaversion.api.data.IntArrayMappings.builder, com.viaversion.viaversion.api.data.Mappings$Builder.unmapped, com.viaversion.viaversion.api.data.Mappings$Builder.mapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.gson.JsonObject loadDiffFile() {
        // Байткод инструкций: 18
        // Строковые константы: "mappingdiff-", "to", ".json"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.api.data.MappingDataLoader.loadData
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.oldVersion, com.viaversion.viaversion.api.data.MappingDataBase.newVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.logging.Logger getLogger() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int checkValidity(int arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 38
        // Строковые константы: "Missing %s %s for %s %s %d"
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.getLogger, java.lang.Integer.valueOf, java.lang.String.format, java.util.logging.Logger.warning
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataBase.newVersion, com.viaversion.viaversion.api.data.MappingDataBase.oldVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void loadExtras(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
