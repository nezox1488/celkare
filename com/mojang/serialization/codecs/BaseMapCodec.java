package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/BaseMapCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BaseMapCodec {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.Codec keyCodec();

    public abstract com.mojang.serialization.Codec elementCodec();

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, com.google.common.collect.ImmutableList.builder, com.mojang.serialization.MapLike.entries, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.success
        // Доступ к полям: com.mojang.datafixers.util.Unit.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder encode(java.util.Map arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.serialization.codecs.BaseMapCodec.keyCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$decode$6(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Строковые константы: " missed input: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map lambda$decode$5(java.util.Map arg0, com.mojang.datafixers.util.Unit arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$decode$4(com.mojang.serialization.DataResult arg0, com.mojang.serialization.DataResult arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.apply2stable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Unit lambda$null$3(com.mojang.datafixers.util.Unit arg0, com.mojang.datafixers.util.Unit arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$decode$2(com.mojang.serialization.DynamicOps arg0, com.google.common.collect.ImmutableList$Builder arg1, com.google.common.collect.ImmutableMap$Builder arg2, com.mojang.serialization.DataResult arg3, com.mojang.datafixers.util.Pair arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: com.mojang.serialization.codecs.BaseMapCodec.keyCodec, com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.Codec.parse, com.mojang.serialization.codecs.BaseMapCodec.elementCodec, com.mojang.datafixers.util.Pair.getSecond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Unit lambda$null$1(com.google.common.collect.ImmutableMap$Builder arg0, com.mojang.datafixers.util.Unit arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.util.Pair.getSecond, com.google.common.collect.ImmutableMap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$null$0(com.google.common.collect.ImmutableList$Builder arg0, com.mojang.datafixers.util.Pair arg1, com.mojang.serialization.DataResult$PartialResult arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableList$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
