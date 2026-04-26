package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/Codec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Codec implements com.mojang.serialization.Encoder, com.mojang.serialization.Decoder {

    // ========== ПОЛЯ ==========
    public static final com.mojang.serialization.codecs.PrimitiveCodec BOOL;
    public static final com.mojang.serialization.codecs.PrimitiveCodec BYTE;
    public static final com.mojang.serialization.codecs.PrimitiveCodec SHORT;
    public static final com.mojang.serialization.codecs.PrimitiveCodec INT;
    public static final com.mojang.serialization.codecs.PrimitiveCodec LONG;
    public static final com.mojang.serialization.codecs.PrimitiveCodec FLOAT;
    public static final com.mojang.serialization.codecs.PrimitiveCodec DOUBLE;
    public static final com.mojang.serialization.codecs.PrimitiveCodec STRING;
    public static final com.mojang.serialization.codecs.PrimitiveCodec BYTE_BUFFER;
    public static final com.mojang.serialization.codecs.PrimitiveCodec INT_STREAM;
    public static final com.mojang.serialization.codecs.PrimitiveCodec LONG_STREAM;
    public static final com.mojang.serialization.Codec PASSTHROUGH;
    public static final com.mojang.serialization.MapCodec EMPTY;

    // ========== МЕТОДЫ ==========

    public com.mojang.serialization.Codec withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Codec$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec stable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.Codec.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec deprecated(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Lifecycle.deprecated, com.mojang.serialization.Codec.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec method7(com.mojang.serialization.Encoder arg0, com.mojang.serialization.Decoder arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Codec[", " ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.Codec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec method7(com.mojang.serialization.Encoder arg0, com.mojang.serialization.Decoder arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Codec$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec method7(com.mojang.serialization.MapEncoder arg0, com.mojang.serialization.MapDecoder arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Codec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec method7(com.mojang.serialization.MapEncoder arg0, com.mojang.serialization.MapDecoder arg1, java.util.function.Supplier arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Codec$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec pair(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.PairCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec either(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.EitherCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec mapPair(com.mojang.serialization.MapCodec arg0, com.mojang.serialization.MapCodec arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.PairMapCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec mapEither(com.mojang.serialization.MapCodec arg0, com.mojang.serialization.MapCodec arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.EitherMapCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec list(com.mojang.serialization.Codec arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.codecs.ListCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec compoundList(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.CompoundListCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.codecs.SimpleMapCodec simpleMap(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1, com.mojang.serialization.Keyable arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.SimpleMapCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.codecs.UnboundedMapCodec unboundedMap(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.UnboundedMapCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec optionalField(java.lang.String arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.OptionalFieldCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec listOf() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.serialization.Codec.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec xmap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "[xmapped]"
        // Вызовы методов: com.mojang.serialization.Codec.comap, com.mojang.serialization.Codec.map, java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec comapFlatMap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "[comapFlatMapped]"
        // Вызовы методов: com.mojang.serialization.Codec.comap, com.mojang.serialization.Codec.flatMap, java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec flatComapMap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "[flatComapMapped]"
        // Вызовы методов: com.mojang.serialization.Codec.flatComap, com.mojang.serialization.Codec.map, java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec flatXmap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "[flatXmapped]"
        // Вызовы методов: com.mojang.serialization.Codec.flatComap, com.mojang.serialization.Codec.flatMap, java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec fieldOf(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.Encoder.fieldOf, com.mojang.serialization.Decoder.fieldOf, com.mojang.serialization.MapCodec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec optionalFieldOf(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Codec.optionalField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec optionalFieldOf(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.Codec.optionalField, com.mojang.serialization.MapCodec.xmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec optionalFieldOf(java.lang.String arg0, java.lang.Object arg1, com.mojang.serialization.Lifecycle arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Lifecycle.experimental, com.mojang.serialization.Codec.optionalFieldOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec optionalFieldOf(java.lang.String arg0, com.mojang.serialization.Lifecycle arg1, java.lang.Object arg2, com.mojang.serialization.Lifecycle arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.serialization.Codec.optionalField, com.mojang.serialization.MapCodec.stable, com.mojang.serialization.MapCodec.flatXmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec mapResult(com.mojang.serialization.Codec$ResultFunction arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Codec$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec orElse(java.util.function.Consumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.DataFixUtils.consumerToFunction, com.mojang.serialization.Codec.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec orElse(java.util.function.UnaryOperator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.Codec$5.<init>, com.mojang.serialization.Codec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec orElseGet(java.util.function.Consumer arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.DataFixUtils.consumerToFunction, com.mojang.serialization.Codec.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec orElseGet(java.util.function.UnaryOperator arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.Codec$6.<init>, com.mojang.serialization.Codec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec orElse(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.Codec$7.<init>, com.mojang.serialization.Codec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec orElseGet(java.util.function.Supplier arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.Codec$8.<init>, com.mojang.serialization.Codec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec promotePartial(java.util.function.Consumer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Decoder.promotePartial, com.mojang.serialization.Codec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec unit(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Codec.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec unit(java.util.function.Supplier arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.MapCodec.unit, com.mojang.serialization.MapCodec.codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec dispatch(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Строковые константы: "type"
        // Вызовы методов: com.mojang.serialization.Codec.dispatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec dispatch(java.lang.String arg0, java.util.function.Function arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Function.andThen, com.mojang.serialization.Codec.partialDispatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec dispatchStable(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "type"
        // Вызовы методов: com.mojang.serialization.Codec.partialDispatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec partialDispatch(java.lang.String arg0, java.util.function.Function arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.codecs.KeyDispatchCodec.<init>, com.mojang.serialization.codecs.KeyDispatchCodec.codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec dispatchMap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Строковые константы: "type"
        // Вызовы методов: com.mojang.serialization.Codec.dispatchMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec dispatchMap(java.lang.String arg0, java.util.function.Function arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.function.Function.andThen, com.mojang.serialization.codecs.KeyDispatchCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.function.Function checkRange(java.lang.Number arg0, java.lang.Number arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec intRange(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.valueOf, com.mojang.serialization.Codec.checkRange, com.mojang.serialization.codecs.PrimitiveCodec.flatXmap
        // Доступ к полям: com.mojang.serialization.Codec.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec floatRange(float arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Float.valueOf, com.mojang.serialization.Codec.checkRange, com.mojang.serialization.codecs.PrimitiveCodec.flatXmap
        // Доступ к полям: com.mojang.serialization.Codec.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec doubleRange(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Double.valueOf, com.mojang.serialization.Codec.checkRange, com.mojang.serialization.codecs.PrimitiveCodec.flatXmap
        // Доступ к полям: com.mojang.serialization.Codec.DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Encoder withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Codec.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapEncoder fieldOf(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Codec.fieldOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Codec.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder promotePartial(java.util.function.Consumer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Codec.promotePartial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapDecoder fieldOf(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Codec.fieldOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$checkRange$10(java.lang.Number arg0, java.lang.Number arg1, java.lang.Number arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "Value ", " outside of range [", ":" и еще 1
        // Вызовы методов: java.lang.Comparable.compareTo, com.mojang.serialization.DataResult.success, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$dispatchStable$9(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$dispatchStable$8(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$unit$7(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$optionalFieldOf$6(java.lang.Object arg0, com.mojang.serialization.Lifecycle arg1, com.mojang.serialization.Lifecycle arg2, java.lang.Object arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Objects.equals, java.util.Optional.empty, com.mojang.serialization.DataResult.success, java.util.Optional.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$optionalFieldOf$5(com.mojang.serialization.Lifecycle arg0, java.lang.Object arg1, com.mojang.serialization.Lifecycle arg2, java.util.Optional arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Optional.map, com.mojang.serialization.DataResult.success, java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$4(com.mojang.serialization.Lifecycle arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$optionalFieldOf$3(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Objects.equals, java.util.Optional.empty, java.util.Optional.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$optionalFieldOf$2(java.lang.Object arg0, java.util.Optional arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Optional.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String lambda$fieldOf$1(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Field[", ": ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$of$0(com.mojang.serialization.MapEncoder arg0, com.mojang.serialization.MapDecoder arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "MapCodec[", " ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
