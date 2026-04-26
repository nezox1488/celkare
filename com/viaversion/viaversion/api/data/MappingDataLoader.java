package com.viaversion.viaversion.api.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/data/MappingDataLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MappingDataLoader {

    // ========== ПОЛЯ ==========
    private static final java.util.Map MAPPINGS_CACHE;
    private static boolean cacheJsonMappings;

    // ========== МЕТОДЫ ==========

    public MappingDataLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isCacheJsonMappings() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataLoader.cacheJsonMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void enableMappingsCache() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataLoader.cacheJsonMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Map getMappingsCache() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataLoader.MAPPINGS_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.JsonObject loadFromDataDir(java.lang.String arg0) {
        // Байткод инструкций: 103
        // Строковые константы: " is badly formatted!"
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getDataFolder, java.io.File.<init>, java.io.File.exists, com.viaversion.viaversion.api.data.MappingDataLoader.loadData и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.JsonObject loadData(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.loadData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.JsonObject loadData(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.Map.get, com.viaversion.viaversion.api.data.MappingDataLoader.getResource, java.io.InputStreamReader.<init>, com.viaversion.viaversion.util.GsonUtil.getGson, com.viaversion.viaversion.libs.gson.Gson.fromJson и другие...
        // Доступ к полям: com.viaversion.viaversion.api.data.MappingDataLoader.cacheJsonMappings, com.viaversion.viaversion.api.data.MappingDataLoader.MAPPINGS_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void mapIdentifiers(com.viaversion.viaversion.util.Int2IntBiMap arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, com.viaversion.viaversion.libs.gson.JsonObject arg3, boolean arg4) {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.indexedObjectToMap, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mapIdentifiers(int[] arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.mapIdentifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mapIdentifiers(int[] arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, com.viaversion.viaversion.libs.gson.JsonObject arg3, boolean arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.indexedObjectToMap, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mapIdentifiers(int[] arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, com.viaversion.viaversion.libs.gson.JsonObject arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.mapIdentifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int mapIdentifierEntry(java.util.Map$Entry arg0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2, boolean arg3) {
        // Байткод инструкций: 59
        // Строковые константы: "No key for ", " :( "
        // Вызовы методов: java.util.Map$Entry.getValue, com.viaversion.viaversion.libs.gson.JsonElement.getAsString, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.getInt, java.util.Map$Entry.getKey, com.viaversion.viaversion.libs.gson.JsonObject.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void mapIdentifiers(int[] arg0, com.viaversion.viaversion.libs.gson.JsonArray arg1, com.viaversion.viaversion.libs.gson.JsonArray arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.mapIdentifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mapIdentifiers(int[] arg0, com.viaversion.viaversion.libs.gson.JsonArray arg1, com.viaversion.viaversion.libs.gson.JsonArray arg2, com.viaversion.viaversion.libs.gson.JsonObject arg3, boolean arg4) {
        // Байткод инструкций: 81
        // Строковые константы: "No key for ", " :( "
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.arrayToMap, com.viaversion.viaversion.libs.gson.JsonArray.size, com.viaversion.viaversion.libs.gson.JsonArray.get, com.viaversion.viaversion.libs.gson.JsonElement.getAsString, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.getInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap indexedObjectToMap(com.viaversion.viaversion.libs.gson.JsonObject arg0) {
        // Байткод инструкций: 37
        // Числовые константы: 0.99
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.defaultReturnValue, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap arrayToMap(com.viaversion.viaversion.libs.gson.JsonArray arg0) {
        // Байткод инструкций: 30
        // Числовые константы: 0.99
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonArray.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.defaultReturnValue, com.viaversion.viaversion.libs.gson.JsonArray.get, com.viaversion.viaversion.libs.gson.JsonElement.getAsString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream getResource(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "assets/viaversion/data/"
        // Вызовы методов: java.lang.Class.getClassLoader, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ClassLoader.getResourceAsStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
