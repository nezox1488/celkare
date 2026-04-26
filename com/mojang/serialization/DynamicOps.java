package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/DynamicOps.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface DynamicOps {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object empty();

    public java.lang.Object emptyMap() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.of, com.mojang.serialization.DynamicOps.createMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object emptyList() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.stream.Stream.empty, com.mojang.serialization.DynamicOps.createList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object convertTo(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1);

    public abstract com.mojang.serialization.DataResult getNumberValue(java.lang.Object arg0);

    public java.lang.Number getNumberValue(java.lang.Object arg0, java.lang.Number arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicOps.getNumberValue, com.mojang.serialization.DataResult.result, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object createNumeric(java.lang.Number arg0);

    public java.lang.Object createByte(byte arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Byte.valueOf, com.mojang.serialization.DynamicOps.createNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createShort(short arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Short.valueOf, com.mojang.serialization.DynamicOps.createNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf, com.mojang.serialization.DynamicOps.createNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createLong(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Long.valueOf, com.mojang.serialization.DynamicOps.createNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createFloat(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Float.valueOf, com.mojang.serialization.DynamicOps.createNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createDouble(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.valueOf, com.mojang.serialization.DynamicOps.createNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getBooleanValue(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getNumberValue, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createBoolean(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.DynamicOps.createByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.serialization.DataResult getStringValue(java.lang.Object arg0);

    public abstract java.lang.Object createString(java.lang.String arg0);

    public abstract com.mojang.serialization.DataResult mergeToList(java.lang.Object arg0, java.lang.Object arg1);

    public com.mojang.serialization.DataResult mergeToList(java.lang.Object arg0, java.util.List arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.mojang.serialization.DataResult.success, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.serialization.DataResult mergeToMap(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2);

    public com.mojang.serialization.DataResult mergeToMap(java.lang.Object arg0, java.util.Map arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.MapLike.forMap, com.mojang.serialization.DynamicOps.mergeToMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToMap(java.lang.Object arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.serialization.DataResult.success, org.apache.commons.lang3.mutable.MutableObject.<init>, com.mojang.serialization.MapLike.entries, java.util.stream.Stream.forEach, org.apache.commons.lang3.mutable.MutableObject.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mergeToPrimitive(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "Do not know how to append a pr...", " to "
        // Вызовы методов: com.mojang.serialization.DynamicOps.empty, java.util.Objects.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.serialization.DataResult getMapValues(java.lang.Object arg0);

    public com.mojang.serialization.DataResult getMapEntries(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMapValues, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object createMap(java.util.stream.Stream arg0);

    public com.mojang.serialization.DataResult getMap(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMapValues, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createMap(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.stream, java.util.stream.Stream.map, com.mojang.serialization.DynamicOps.createMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.serialization.DataResult getStream(java.lang.Object arg0);

    public com.mojang.serialization.DataResult getList(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getStream, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object createList(java.util.stream.Stream arg0);

    public com.mojang.serialization.DataResult getByteBuffer(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicOps.getStream, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createByteList(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.capacity, java.util.stream.IntStream.range, java.util.stream.IntStream.mapToObj, com.mojang.serialization.DynamicOps.createList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getIntStream(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicOps.getStream, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createIntList(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.stream.IntStream.mapToObj, com.mojang.serialization.DynamicOps.createList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getLongStream(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicOps.getStream, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createLongList(java.util.stream.LongStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.stream.LongStream.mapToObj, com.mojang.serialization.DynamicOps.createList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object remove(java.lang.Object arg0, java.lang.String arg1);

    public boolean compressMaps() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.mojang.serialization.DataResult get(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicOps.createString, com.mojang.serialization.DynamicOps.getGeneric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getGeneric(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMap, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object set(java.lang.Object arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.DynamicOps.createString, com.mojang.serialization.DynamicOps.mergeToMap, com.mojang.serialization.DataResult.result, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object update(java.lang.Object arg0, java.lang.String arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.serialization.DynamicOps.get, com.mojang.serialization.DataResult.map, com.mojang.serialization.DataResult.result, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object updateGeneric(java.lang.Object arg0, java.lang.Object arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.serialization.DynamicOps.getGeneric, com.mojang.serialization.DataResult.flatMap, com.mojang.serialization.DataResult.result, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder listBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.ListBuilder$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder mapBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.RecordBuilder$MapBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Function withEncoder(com.mojang.serialization.Encoder arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Function withDecoder(com.mojang.serialization.Decoder arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Function withParser(com.mojang.serialization.Decoder arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertList(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.serialization.DynamicOps.getStream, com.mojang.serialization.DataResult.result, java.util.stream.Stream.empty, java.util.Optional.orElse, java.util.stream.Stream.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertMap(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMapValues, com.mojang.serialization.DataResult.result, java.util.stream.Stream.empty, java.util.Optional.orElse, java.util.stream.Stream.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Pair lambda$convertMap$27(com.mojang.serialization.DynamicOps arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.DynamicOps.convertTo, com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$convertList$26(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DynamicOps.convertTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$withParser$25(com.mojang.serialization.Decoder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Decoder.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$withDecoder$24(com.mojang.serialization.Decoder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Decoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$withEncoder$23(com.mojang.serialization.Encoder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Encoder.encodeStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$updateGeneric$22(java.lang.Object arg0, java.lang.Object arg1, java.util.function.Function arg2, java.lang.Object arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.DynamicOps.mergeToMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$update$21(java.lang.Object arg0, java.lang.String arg1, java.util.function.Function arg2, java.lang.Object arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.DynamicOps.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$getGeneric$20(java.lang.Object arg0, java.lang.Object arg1, com.mojang.serialization.MapLike arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.serialization.MapLike.get, java.util.Optional.ofNullable, java.util.Optional.map, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$19(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "No element ", " in the map "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$getLongStream$18(java.lang.Object arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Some elements are not longs: "
        // Вызовы методов: java.util.stream.Collectors.toList, java.util.stream.Stream.collect, java.util.List.stream, java.util.stream.Stream.allMatch, java.util.stream.Stream.mapToLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long lambda$null$17(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicOps.getNumberValue, com.mojang.serialization.DataResult.result, java.util.Optional.get, java.lang.Number.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private boolean lambda$null$16(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getNumberValue, com.mojang.serialization.DataResult.result, java.util.Optional.isPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.mojang.serialization.DataResult lambda$getIntStream$15(java.lang.Object arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Some elements are not ints: "
        // Вызовы методов: java.util.stream.Collectors.toList, java.util.stream.Stream.collect, java.util.List.stream, java.util.stream.Stream.allMatch, java.util.stream.Stream.mapToInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int lambda$null$14(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicOps.getNumberValue, com.mojang.serialization.DataResult.result, java.util.Optional.get, java.lang.Number.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean lambda$null$13(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getNumberValue, com.mojang.serialization.DataResult.result, java.util.Optional.isPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Object lambda$createByteList$12(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.get, com.mojang.serialization.DynamicOps.createByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$getByteBuffer$11(java.lang.Object arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Some elements are not bytes: "
        // Вызовы методов: java.util.stream.Collectors.toList, java.util.stream.Stream.collect, java.util.List.stream, java.util.stream.Stream.allMatch, java.util.List.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean lambda$null$10(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getNumberValue, com.mojang.serialization.DataResult.result, java.util.Optional.isPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.util.function.Consumer lambda$getList$9(java.util.stream.Stream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$createMap$8(java.util.Map$Entry arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$getMap$7(java.util.stream.Stream arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Error while building map: "
        // Вызовы методов: com.mojang.datafixers.util.Pair.toMap, java.util.stream.Stream.collect, com.mojang.serialization.MapLike.forMap, com.mojang.serialization.DataResult.success, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.function.Consumer lambda$getMapEntries$6(java.util.stream.Stream arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$null$5(java.util.stream.Stream arg0, java.util.function.BiConsumer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$null$4(java.util.function.BiConsumer arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.util.Pair.getSecond, java.util.function.BiConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$mergeToMap$3(org.apache.commons.lang3.mutable.MutableObject arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.mutable.MutableObject.getValue, com.mojang.serialization.DataResult.flatMap, org.apache.commons.lang3.mutable.MutableObject.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.mojang.serialization.DataResult lambda$null$2(com.mojang.datafixers.util.Pair arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.util.Pair.getSecond, com.mojang.serialization.DynamicOps.mergeToMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$mergeToList$1(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DynamicOps.mergeToList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$getBooleanValue$0(java.lang.Number arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Number.byteValue, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
