package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/MapCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class MapCodec extends com.mojang.serialization.CompressorHolder implements com.mojang.serialization.MapDecoder, com.mojang.serialization.MapEncoder {

    // ========== МЕТОДЫ ==========

    public MapCodec() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.serialization.CompressorHolder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.mojang.serialization.codecs.RecordCodecBuilder forGetter(java.util.function.Function arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.codecs.RecordCodecBuilder.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec method7(com.mojang.serialization.MapEncoder arg0, com.mojang.serialization.MapDecoder arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.MapCodec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec method7(com.mojang.serialization.MapEncoder arg0, com.mojang.serialization.MapDecoder arg1, java.util.function.Supplier arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.MapCodec$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec fieldOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.MapCodec.codec, com.mojang.serialization.Codec.fieldOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapCodec$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec codec() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.MapCodec$MapCodecCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec stable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.MapCodec.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec deprecated(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Lifecycle.deprecated, com.mojang.serialization.MapCodec.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec xmap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.MapCodec.comap, com.mojang.serialization.MapCodec.map, com.mojang.serialization.MapCodec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec flatXmap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.MapCodec.flatComap, com.mojang.serialization.MapCodec.flatMap, com.mojang.serialization.Codec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec dependent(com.mojang.serialization.MapCodec arg0, java.util.function.Function arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.MapCodec$Dependent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.stream.Stream keys(com.mojang.serialization.DynamicOps arg0);

    public com.mojang.serialization.MapCodec mapResult(com.mojang.serialization.MapCodec$ResultFunction arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapCodec$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec orElse(java.util.function.Consumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.DataFixUtils.consumerToFunction, com.mojang.serialization.MapCodec.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec orElse(java.util.function.UnaryOperator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.MapCodec$4.<init>, com.mojang.serialization.MapCodec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec orElseGet(java.util.function.Consumer arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.DataFixUtils.consumerToFunction, com.mojang.serialization.MapCodec.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec orElseGet(java.util.function.UnaryOperator arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.MapCodec$5.<init>, com.mojang.serialization.MapCodec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec orElse(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.MapCodec$6.<init>, com.mojang.serialization.MapCodec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec orElseGet(java.util.function.Supplier arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.MapCodec$7.<init>, com.mojang.serialization.MapCodec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapCodec setPartial(java.util.function.Supplier arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.MapCodec$8.<init>, com.mojang.serialization.MapCodec.mapResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec unit(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.MapCodec.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec unit(java.util.function.Supplier arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Encoder.empty, com.mojang.serialization.Decoder.unit, com.mojang.serialization.MapCodec.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapDecoder withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.MapCodec.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapEncoder withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.MapCodec.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$unit$3(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String lambda$flatXmap$2() {
        // Байткод инструкций: 10
        // Строковые константы: "[flatXmapped]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String lambda$xmap$1() {
        // Байткод инструкций: 10
        // Строковые константы: "[xmapped]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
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
