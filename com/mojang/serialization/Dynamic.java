package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/Dynamic.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Dynamic extends com.mojang.serialization.DynamicLike {

    // ========== ПОЛЯ ==========
    private final java.lang.Object value;

    // ========== МЕТОДЫ ==========

    public Dynamic(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.empty, com.mojang.serialization.Dynamic.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Dynamic(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.serialization.DynamicLike.<init>, com.mojang.serialization.DynamicOps.empty
        // Доступ к полям: com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic map(java.util.function.Function arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic castTyped(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Dynamic type doesn't match"
        // Вызовы методов: java.util.Objects.equals, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cast(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Dynamic.castTyped, com.mojang.serialization.Dynamic.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.OptionalDynamic merge(com.mojang.serialization.Dynamic arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.mojang.serialization.Dynamic.cast, com.mojang.serialization.DynamicOps.mergeToList, com.mojang.serialization.DataResult.map, com.mojang.serialization.OptionalDynamic.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.OptionalDynamic merge(com.mojang.serialization.Dynamic arg0, com.mojang.serialization.Dynamic arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.mojang.serialization.Dynamic.cast, com.mojang.serialization.DynamicOps.mergeToMap, com.mojang.serialization.DataResult.map, com.mojang.serialization.OptionalDynamic.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getMapValues() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMapValues, com.mojang.serialization.DataResult.map
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic updateMapValues(java.util.function.Function arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.serialization.Dynamic.getMapValues, com.mojang.serialization.DataResult.map, com.mojang.serialization.DataResult.result, com.mojang.datafixers.DataFixUtils.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult asNumber() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getNumberValue
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult asString() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getStringValue
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult asStreamOpt() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicOps.getStream, com.mojang.serialization.DataResult.map
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult asMapOpt() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMapValues, com.mojang.serialization.DataResult.map
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult asByteBufferOpt() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getByteBuffer
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult asIntStreamOpt() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getIntStream
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult asLongStreamOpt() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.getLongStream
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.OptionalDynamic get(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMap, com.mojang.serialization.DataResult.flatMap, com.mojang.serialization.OptionalDynamic.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getGeneric(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicOps.getGeneric
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic remove(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Dynamic.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic set(java.lang.String arg0, com.mojang.serialization.Dynamic arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic update(java.lang.String arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic updateGeneric(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getElement(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicOps.createString, com.mojang.serialization.Dynamic.getElementGeneric
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult getElementGeneric(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicOps.getGeneric
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "%s[%s]"
        // Вызовы методов: java.lang.String.format
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic convert(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.Dynamic.convert, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object into(java.util.function.Function arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.Decoder arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.Decoder.decode, com.mojang.serialization.DataResult.map
        // Доступ к полям: com.mojang.serialization.Dynamic.ops, com.mojang.serialization.Dynamic.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object convert(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Objects.equals, com.mojang.serialization.DynamicOps.convertTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$decode$16(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Function.identity, com.mojang.datafixers.util.Pair.mapFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$updateGeneric$15(java.lang.Object arg0, java.util.function.Function arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicOps.updateGeneric
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$update$14(java.lang.String arg0, java.util.function.Function arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicOps.update
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$null$13(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.serialization.Dynamic.<init>, java.util.function.Function.apply, com.mojang.serialization.Dynamic.cast
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$set$12(java.lang.String arg0, com.mojang.serialization.Dynamic arg1, java.lang.Object arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.Dynamic.cast, com.mojang.serialization.DynamicOps.set
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$remove$11(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicOps.remove
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$get$10(java.lang.String arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "key missing: ", " in "
        // Вызовы методов: com.mojang.serialization.MapLike.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // Доступ к полям: com.mojang.serialization.Dynamic.value, com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.stream.Stream lambda$asMapOpt$9(java.util.stream.Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Pair lambda$null$8(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.Dynamic.<init>, com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.util.Pair.of
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.stream.Stream lambda$asStreamOpt$7(java.util.stream.Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.Dynamic lambda$null$6(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map lambda$updateMapValues$5(java.util.function.Function arg0, java.util.Map arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.stream, java.util.stream.Stream.map, com.mojang.datafixers.util.Pair.toMap, java.util.stream.Stream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Pair lambda$null$4(java.util.function.Function arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.mojang.datafixers.util.Pair.of, java.util.function.Function.apply, com.mojang.datafixers.util.Pair.getFirst
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map lambda$getMapValues$3(java.util.stream.Stream arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, java.util.stream.Stream.forEach, com.google.common.collect.ImmutableMap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$null$2(com.google.common.collect.ImmutableMap$Builder arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.Dynamic.<init>, com.mojang.datafixers.util.Pair.getSecond, com.google.common.collect.ImmutableMap$Builder.put
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.mojang.serialization.Dynamic lambda$merge$1(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.Dynamic lambda$merge$0(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.Dynamic.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
