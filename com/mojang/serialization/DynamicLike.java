package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/DynamicLike.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class DynamicLike {

    // ========== ПОЛЯ ==========
    protected final com.mojang.serialization.DynamicOps ops;

    // ========== МЕТОДЫ ==========

    public DynamicLike(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DynamicOps getOps() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.serialization.DataResult asNumber();

    public abstract com.mojang.serialization.DataResult asString();

    public abstract com.mojang.serialization.DataResult asStreamOpt();

    public abstract com.mojang.serialization.DataResult asMapOpt();

    public abstract com.mojang.serialization.DataResult asByteBufferOpt();

    public abstract com.mojang.serialization.DataResult asIntStreamOpt();

    public abstract com.mojang.serialization.DataResult asLongStreamOpt();

    public abstract com.mojang.serialization.OptionalDynamic get(java.lang.String arg0);

    public abstract com.mojang.serialization.DataResult getGeneric(java.lang.Object arg0);

    public abstract com.mojang.serialization.DataResult getElement(java.lang.String arg0);

    public abstract com.mojang.serialization.DataResult getElementGeneric(java.lang.Object arg0);

    public abstract com.mojang.serialization.DataResult decode(com.mojang.serialization.Decoder arg0);

    public com.mojang.serialization.DataResult asListOpt(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicLike.asStreamOpt, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult asMapOpt(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.asMapOpt, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult read(com.mojang.serialization.Decoder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DynamicLike.decode, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult readList(com.mojang.serialization.Decoder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicLike.asStreamOpt, com.mojang.serialization.DataResult.map, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult readList(java.util.function.Function arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicLike.asStreamOpt, com.mojang.serialization.DataResult.map, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult readMap(com.mojang.serialization.Decoder arg0, com.mojang.serialization.Decoder arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicLike.asMapOpt, com.mojang.serialization.DataResult.map, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult readMap(com.mojang.serialization.Decoder arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicLike.asMapOpt, com.mojang.serialization.DataResult.map, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult readMap(com.mojang.serialization.DataResult arg0, com.mojang.datafixers.util.Function3 arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.asMapOpt, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Number asNumber(java.lang.Number arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.asNumber, com.mojang.serialization.DataResult.result, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int asInt(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.valueOf, com.mojang.serialization.DynamicLike.asNumber, java.lang.Number.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long asLong(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Long.valueOf, com.mojang.serialization.DynamicLike.asNumber, java.lang.Number.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float asFloat(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Float.valueOf, com.mojang.serialization.DynamicLike.asNumber, java.lang.Number.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double asDouble(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.valueOf, com.mojang.serialization.DynamicLike.asNumber, java.lang.Number.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public byte asByte(byte arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Byte.valueOf, com.mojang.serialization.DynamicLike.asNumber, java.lang.Number.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short asShort(short arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Short.valueOf, com.mojang.serialization.DynamicLike.asNumber, java.lang.Number.shortValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean asBoolean(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.valueOf, com.mojang.serialization.DynamicLike.asNumber, java.lang.Number.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String asString(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.asString, com.mojang.serialization.DataResult.result, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream asStream() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.asStreamOpt, com.mojang.serialization.DataResult.result, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer asByteBuffer() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.asByteBufferOpt, com.mojang.serialization.DataResult.result, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.IntStream asIntStream() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.asIntStreamOpt, com.mojang.serialization.DataResult.result, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.LongStream asLongStream() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.asLongStreamOpt, com.mojang.serialization.DataResult.result, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List asList(java.util.function.Function arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicLike.asListOpt, com.mojang.serialization.DataResult.result, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asMap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicLike.asMapOpt, com.mojang.serialization.DataResult.result, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getElement(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.getElement, com.mojang.serialization.DataResult.result, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getElementGeneric(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicLike.getElementGeneric, com.mojang.serialization.DataResult.result, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic emptyList() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicOps.emptyList, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic emptyMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DynamicOps.emptyMap, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createNumeric(java.lang.Number arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createNumeric, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createByte(byte arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createByte, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createShort(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createShort, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createInt(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createInt, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createLong(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createLong, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createFloat(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createFloat, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createDouble(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createDouble, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createBoolean(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createBoolean, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createString(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createString, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createList(java.util.stream.Stream arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.stream.Stream.map, com.mojang.serialization.DynamicOps.createList, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createMap(java.util.Map arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createByteList(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createByteList, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createIntList(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createIntList, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Dynamic createLongList(java.util.stream.LongStream arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.createLongList, com.mojang.serialization.Dynamic.<init>
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$createList$24(com.mojang.serialization.Dynamic arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Dynamic.cast
        // Доступ к полям: com.mojang.serialization.DynamicLike.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer lambda$asByteBuffer$23() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ByteBuffer.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$readMap$22(com.mojang.serialization.DataResult arg0, com.mojang.datafixers.util.Function3 arg1, java.util.stream.Stream arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.lang3.mutable.MutableObject.<init>, java.util.stream.Stream.forEach, org.apache.commons.lang3.mutable.MutableObject.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$null$21(org.apache.commons.lang3.mutable.MutableObject arg0, com.mojang.datafixers.util.Function3 arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.mutable.MutableObject.getValue, com.mojang.serialization.DataResult.flatMap, org.apache.commons.lang3.mutable.MutableObject.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.mojang.serialization.DataResult lambda$null$20(com.mojang.datafixers.util.Function3 arg0, com.mojang.datafixers.util.Pair arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.util.Function3.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$readMap$19(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.instance, com.mojang.datafixers.kinds.ListBox.flip, com.mojang.serialization.DataResult.unbox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List lambda$readMap$18(com.mojang.serialization.Decoder arg0, java.util.function.Function arg1, java.util.stream.Stream arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.stream.Stream.map, java.util.stream.Collectors.toList, java.util.stream.Stream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$17(com.mojang.serialization.Decoder arg0, java.util.function.Function arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.Dynamic.read, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$16(com.mojang.datafixers.util.Pair arg0, java.util.function.Function arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.util.Pair.getSecond, java.util.function.Function.apply, com.mojang.serialization.Dynamic.read, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$null$15(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$readMap$14(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.instance, com.mojang.datafixers.kinds.ListBox.flip, com.mojang.serialization.DataResult.unbox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List lambda$readMap$13(com.mojang.serialization.Decoder arg0, com.mojang.serialization.Decoder arg1, java.util.stream.Stream arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.stream.Stream.map, java.util.stream.Collectors.toList, java.util.stream.Stream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$12(com.mojang.serialization.Decoder arg0, com.mojang.serialization.Decoder arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.Dynamic.read, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$11(com.mojang.datafixers.util.Pair arg0, com.mojang.serialization.Decoder arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.util.Pair.getSecond, com.mojang.serialization.Dynamic.read, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$null$10(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$readList$9(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.instance, com.mojang.datafixers.kinds.ListBox.flip, com.mojang.serialization.DataResult.unbox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List lambda$readList$8(java.util.function.Function arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.stream.Stream.map, java.util.stream.Collectors.toList, java.util.stream.Stream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$7(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$6(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$readList$5(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.instance, com.mojang.datafixers.kinds.ListBox.flip, com.mojang.serialization.DataResult.unbox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List lambda$readList$4(com.mojang.serialization.Decoder arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.Stream.map, java.util.stream.Collectors.toList, java.util.stream.Stream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$3(com.mojang.serialization.Decoder arg0, com.mojang.serialization.Dynamic arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Dynamic.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map lambda$asMapOpt$2(java.util.function.Function arg0, java.util.function.Function arg1, java.util.stream.Stream arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, java.util.stream.Stream.forEach, com.google.common.collect.ImmutableMap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$null$1(com.google.common.collect.ImmutableMap$Builder arg0, java.util.function.Function arg1, java.util.function.Function arg2, com.mojang.datafixers.util.Pair arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, java.util.function.Function.apply, com.mojang.datafixers.util.Pair.getSecond, com.google.common.collect.ImmutableMap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.List lambda$asListOpt$0(java.util.function.Function arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.stream.Stream.map, java.util.stream.Collectors.toList, java.util.stream.Stream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
