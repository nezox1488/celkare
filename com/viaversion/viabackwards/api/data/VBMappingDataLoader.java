package com.viaversion.viabackwards.api.data;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/data/VBMappingDataLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class VBMappingDataLoader {

    // ========== МЕТОДЫ ==========

    public VBMappingDataLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.gson.JsonObject loadFromDataDir(java.lang.String arg0) {
        // Байткод инструкций: 75
        // Строковые константы: " is badly formatted!", "Falling back to resource's fil..."
        // Вызовы методов: com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getDataFolder, java.io.File.<init>, java.io.File.exists, com.viaversion.viabackwards.api.data.VBMappingDataLoader.loadData и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream getResource(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "assets/viabackwards/data/"
        // Вызовы методов: java.lang.Class.getClassLoader, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ClassLoader.getResourceAsStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.JsonObject loadData(java.lang.String arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: com.viaversion.viabackwards.api.data.VBMappingDataLoader.getResource, java.io.InputStream.close, com.viaversion.viaversion.util.GsonUtil.getGson, java.io.InputStreamReader.<init>, com.viaversion.viaversion.libs.gson.Gson.fromJson и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void mapIdentifiers(int[] arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, com.viaversion.viaversion.libs.gson.JsonObject arg3, boolean arg4) {
        // Байткод инструкций: 127
        // Строковые константы: "[", "No key for ", " :( "
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.indexedObjectToMap, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Map objectToNamespacedMap(com.viaversion.viaversion.libs.gson.JsonObject arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "minecraft:", "minecraft:"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.size, java.util.HashMap.<init>, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map objectToMap(com.viaversion.viaversion.libs.gson.JsonObject arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.size, java.util.HashMap.<init>, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap loadItemMappings(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, boolean arg3) {
        // Байткод инструкций: 157
        // Строковые константы: "id", "No key for ", " :( " и еще 5
        // Числовые константы: 0.99
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>, com.viaversion.viaversion.api.data.MappingDataLoader.indexedObjectToMap, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
