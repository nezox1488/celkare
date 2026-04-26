package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/CompoundListCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CompoundListCodec implements com.mojang.serialization.Codec {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.Codec keyCodec;
    private final com.mojang.serialization.Codec elementCodec;

    // ========== МЕТОДЫ ==========

    public CompoundListCodec(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.codecs.CompoundListCodec.keyCodec, com.mojang.serialization.codecs.CompoundListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DynamicOps.getMapEntries, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(java.util.List arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.mojang.serialization.DynamicOps.mapBuilder, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.datafixers.util.Pair.getFirst
        // Доступ к полям: com.mojang.serialization.codecs.CompoundListCodec.keyCodec, com.mojang.serialization.codecs.CompoundListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.CompoundListCodec.keyCodec, com.mojang.serialization.codecs.CompoundListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.CompoundListCodec.keyCodec, com.mojang.serialization.codecs.CompoundListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "CompoundListCodec[", " -> "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.CompoundListCodec.keyCodec, com.mojang.serialization.codecs.CompoundListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.CompoundListCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$decode$4(com.mojang.serialization.DynamicOps arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.google.common.collect.ImmutableList.builder, com.google.common.collect.ImmutableMap.builder, com.mojang.serialization.Lifecycle.experimental, com.mojang.serialization.DataResult.success, org.apache.commons.lang3.mutable.MutableObject.<init>
        // Доступ к полям: com.mojang.datafixers.util.Unit.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$null$3(com.mojang.datafixers.util.Pair arg0, com.mojang.datafixers.util.Unit arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$null$2(com.mojang.serialization.DynamicOps arg0, com.google.common.collect.ImmutableMap$Builder arg1, org.apache.commons.lang3.mutable.MutableObject arg2, com.google.common.collect.ImmutableList$Builder arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 34
        // Вызовы методов: com.mojang.serialization.Codec.parse, com.mojang.serialization.DataResult.apply2stable, com.mojang.serialization.DataResult.error, java.util.Optional.ifPresent, org.apache.commons.lang3.mutable.MutableObject.getValue
        // Доступ к полям: com.mojang.serialization.codecs.CompoundListCodec.keyCodec, com.mojang.serialization.codecs.CompoundListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.mojang.datafixers.util.Unit lambda$null$1(com.google.common.collect.ImmutableList$Builder arg0, com.mojang.datafixers.util.Unit arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableList$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$null$0(com.google.common.collect.ImmutableMap$Builder arg0, java.lang.Object arg1, java.lang.Object arg2, com.mojang.serialization.DataResult$PartialResult arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
