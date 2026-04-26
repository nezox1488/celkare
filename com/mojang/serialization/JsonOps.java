package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/JsonOps.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class JsonOps implements com.mojang.serialization.DynamicOps {

    // ========== ПОЛЯ ==========
    public static final com.mojang.serialization.JsonOps INSTANCE;
    public static final com.mojang.serialization.JsonOps COMPRESSED;
    private final boolean compressed;

    // ========== МЕТОДЫ ==========

    protected JsonOps(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.JsonOps.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.gson.JsonElement empty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertTo(com.mojang.serialization.DynamicOps arg0, com.google.gson.JsonElement arg1) {
        // Байткод инструкций: 122
        // Вызовы методов: com.mojang.serialization.JsonOps.convertMap, com.mojang.serialization.JsonOps.convertList, com.mojang.serialization.DynamicOps.empty, com.google.gson.JsonElement.getAsJsonPrimitive, com.google.gson.JsonPrimitive.isString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getNumberValue(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "Not a number: ", " ", "Not a number: "
        // Вызовы методов: com.google.gson.JsonElement.getAsJsonPrimitive, com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonElement.getAsNumber, com.mojang.serialization.DataResult.success, com.google.gson.JsonPrimitive.isBoolean и другие...
        // Доступ к полям: com.mojang.serialization.JsonOps.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement createNumeric(java.lang.Number arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.JsonPrimitive.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getBooleanValue(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "Not a boolean: "
        // Вызовы методов: com.google.gson.JsonElement.getAsJsonPrimitive, com.google.gson.JsonPrimitive.isBoolean, com.google.gson.JsonElement.getAsBoolean, java.lang.Boolean.valueOf, com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement createBoolean(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.valueOf, com.google.gson.JsonPrimitive.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getStringValue(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Not a string: "
        // Вызовы методов: com.google.gson.JsonElement.getAsJsonPrimitive, com.google.gson.JsonPrimitive.isString, com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonElement.getAsString, com.mojang.serialization.DataResult.success
        // Доступ к полям: com.mojang.serialization.JsonOps.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement createString(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.JsonPrimitive.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToList(com.google.gson.JsonElement arg0, com.google.gson.JsonElement arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "mergeToList called with not a ..."
        // Вызовы методов: com.mojang.serialization.JsonOps.empty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToList(com.google.gson.JsonElement arg0, java.util.List arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "mergeToList called with not a ..."
        // Вызовы методов: com.mojang.serialization.JsonOps.empty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToMap(com.google.gson.JsonElement arg0, com.google.gson.JsonElement arg1, com.google.gson.JsonElement arg2) {
        // Байткод инструкций: 65
        // Строковые константы: "mergeToMap called with not a m...", "key is not a string: "
        // Вызовы методов: com.mojang.serialization.JsonOps.empty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error и другие...
        // Доступ к полям: com.mojang.serialization.JsonOps.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToMap(com.google.gson.JsonElement arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "mergeToMap called with not a m...", "some keys are not strings: "
        // Вызовы методов: com.mojang.serialization.JsonOps.empty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getMapValues(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Not a JSON object: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error, com.google.gson.JsonElement.getAsJsonObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getMapEntries(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Not a JSON object: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error, com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getMap(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Not a JSON object: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error, com.google.gson.JsonElement.getAsJsonObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement createMap(java.util.stream.Stream arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.JsonObject.<init>, java.util.stream.Stream.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getStream(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Not a json array: "
        // Вызовы методов: com.google.gson.JsonElement.getAsJsonArray, com.google.gson.JsonArray.spliterator, java.util.stream.StreamSupport.stream, java.util.stream.Stream.map, com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getList(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Not a json array: "
        // Вызовы методов: com.mojang.serialization.DataResult.success, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement createList(java.util.stream.Stream arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.JsonArray.<init>, java.lang.Object.getClass, java.util.stream.Stream.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.JsonElement remove(com.google.gson.JsonElement arg0, java.lang.String arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.gson.JsonObject.<init>, com.google.gson.JsonElement.getAsJsonObject, com.google.gson.JsonObject.entrySet, java.util.Set.stream, java.util.stream.Stream.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "JSON"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder listBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps$ArrayBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean compressMaps() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.JsonOps.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.mojang.serialization.RecordBuilder mapBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps$JsonRecordBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.JsonOps.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createList(java.util.stream.Stream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.JsonOps.createList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getList(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps.getList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getStream(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps.getStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps.getMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createMap(java.util.stream.Stream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.JsonOps.createMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getMapEntries(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps.getMapEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getMapValues(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps.getMapValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToMap(java.lang.Object arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.JsonOps.mergeToMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToMap(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.JsonOps.mergeToMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToList(java.lang.Object arg0, java.util.List arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.JsonOps.mergeToList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToList(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.JsonOps.mergeToList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createString(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.JsonOps.createString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getStringValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps.getStringValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createBoolean(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.JsonOps.createBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getBooleanValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps.getBooleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createNumeric(java.lang.Number arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.JsonOps.createNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getNumberValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps.getNumberValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertTo(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.JsonOps.convertTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object empty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.serialization.JsonOps.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$remove$9(com.google.gson.JsonObject arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.gson.JsonObject.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$remove$8(java.lang.String arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Objects.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$getList$7(com.google.gson.JsonElement arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.gson.JsonElement.getAsJsonArray, com.google.gson.JsonArray.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.google.gson.JsonElement lambda$getStream$6(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$createMap$5(com.google.gson.JsonObject arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.google.gson.JsonElement.getAsString, com.mojang.datafixers.util.Pair.getSecond, com.google.gson.JsonObject.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getMapEntries$4(com.google.gson.JsonElement arg0, java.util.function.BiConsumer arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.gson.JsonElement.getAsJsonObject, com.google.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.mojang.datafixers.util.Pair lambda$getMapValues$3(java.util.Map$Entry arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Map$Entry.getKey, com.google.gson.JsonPrimitive.<init>, java.util.Map$Entry.getValue, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$mergeToMap$2(java.util.List arg0, com.google.gson.JsonObject arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.google.gson.JsonElement.getAsJsonPrimitive, com.google.gson.JsonPrimitive.isString, java.util.List.add, com.google.gson.JsonElement.getAsString
        // Доступ к полям: com.mojang.serialization.JsonOps.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$mergeToMap$1(com.google.gson.JsonObject arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.gson.JsonObject.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$mergeToMap$0(com.google.gson.JsonObject arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.gson.JsonObject.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
