package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/KeyDispatchCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class KeyDispatchCodec extends com.mojang.serialization.MapCodec {

    // ========== ПОЛЯ ==========
    private final java.lang.String typeKey;
    private final com.mojang.serialization.Codec keyCodec;
    private final java.lang.String valueKey = "value";
    private final java.util.function.Function type;
    private final java.util.function.Function decoder;
    private final java.util.function.Function encoder;
    private final boolean assumeMap;

    // ========== МЕТОДЫ ==========

    public static com.mojang.serialization.codecs.KeyDispatchCodec unsafe(java.lang.String arg0, com.mojang.serialization.Codec arg1, java.util.function.Function arg2, java.util.function.Function arg3, java.util.function.Function arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.codecs.KeyDispatchCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected KeyDispatchCodec(java.lang.String arg0, com.mojang.serialization.Codec arg1, java.util.function.Function arg2, java.util.function.Function arg3, java.util.function.Function arg4, boolean arg5) {
        // Байткод инструкций: 24
        // Строковые константы: "value"
        // Вызовы методов: com.mojang.serialization.MapCodec.<init>
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.valueKey, com.mojang.serialization.codecs.KeyDispatchCodec.typeKey, com.mojang.serialization.codecs.KeyDispatchCodec.keyCodec, com.mojang.serialization.codecs.KeyDispatchCodec.type, com.mojang.serialization.codecs.KeyDispatchCodec.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KeyDispatchCodec(java.lang.String arg0, com.mojang.serialization.Codec arg1, java.util.function.Function arg2, java.util.function.Function arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.codecs.KeyDispatchCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "Input does not contain a key [", "]: "
        // Вызовы методов: com.mojang.serialization.MapLike.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.typeKey, com.mojang.serialization.codecs.KeyDispatchCodec.keyCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2) {
        // Байткод инструкций: 127
        // Строковые константы: "value", "value"
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.RecordBuilder.withErrorsFrom, com.mojang.serialization.DataResult.result, java.util.Optional.isPresent, java.util.Optional.get и другие...
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.encoder, com.mojang.serialization.codecs.KeyDispatchCodec.typeKey, com.mojang.serialization.codecs.KeyDispatchCodec.type, com.mojang.serialization.codecs.KeyDispatchCodec.assumeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream keys(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "value"
        // Вызовы методов: java.util.stream.Stream.of, java.lang.Object.getClass, java.util.stream.Stream.map
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.typeKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult getCodec(java.util.function.Function arg0, java.util.function.Function arg1, java.lang.Object arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.DataResult.flatMap, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "KeyDispatchCodec[", " ", " " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.keyCodec, com.mojang.serialization.codecs.KeyDispatchCodec.type, com.mojang.serialization.codecs.KeyDispatchCodec.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.Encoder lambda$getCodec$11(com.mojang.serialization.Encoder arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$getCodec$10(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.function.Function.apply, java.util.function.Function.identity, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$encode$9(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Codec.encodeStart
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.keyCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.RecordBuilder lambda$encode$8(com.mojang.serialization.RecordBuilder arg0, com.mojang.serialization.DataResult arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.RecordBuilder.withErrorsFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.RecordBuilder lambda$encode$7(com.mojang.serialization.RecordBuilder arg0, java.lang.Object arg1, java.lang.Object arg2, com.mojang.serialization.DynamicOps arg3, com.mojang.serialization.MapLike arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.DataResult.flatMap, com.mojang.serialization.RecordBuilder.add, com.mojang.serialization.MapLike.entries, java.util.stream.Stream.forEach
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$null$6(java.lang.Object arg0, com.mojang.serialization.RecordBuilder arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, java.lang.Object.equals, com.mojang.datafixers.util.Pair.getSecond, com.mojang.serialization.RecordBuilder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.mojang.serialization.DataResult lambda$null$5(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Codec.encodeStart
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.keyCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$encode$4(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Codec.encodeStart
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.keyCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$encode$3(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Codec.encodeStart
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.keyCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$decode$2(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, java.util.function.Function.apply, com.mojang.serialization.DataResult.flatMap
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$null$1(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1, com.mojang.serialization.Decoder arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "value", "Input does not have a "value" ...", "value"
        // Вызовы методов: com.mojang.serialization.DynamicOps.compressMaps, com.mojang.serialization.DynamicOps.createString, com.mojang.serialization.MapLike.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.mojang.serialization.codecs.KeyDispatchCodec.assumeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$new$0(java.util.function.Function arg0, java.util.function.Function arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.codecs.KeyDispatchCodec.getCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
