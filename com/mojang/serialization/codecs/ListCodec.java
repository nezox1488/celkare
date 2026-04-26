package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/ListCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ListCodec implements com.mojang.serialization.Codec {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.Codec elementCodec;

    // ========== МЕТОДЫ ==========

    public ListCodec(com.mojang.serialization.Codec arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.codecs.ListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DataResult encode(java.util.List arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.mojang.serialization.DynamicOps.listBuilder, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.serialization.Codec.encodeStart
        // Доступ к полям: com.mojang.serialization.codecs.ListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DynamicOps.getList, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.setLifecycle, com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.ListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.ListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "ListCodec["
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.ListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.ListCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$decode$4(com.mojang.serialization.DynamicOps arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.google.common.collect.ImmutableList.builder, java.util.stream.Stream.builder, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.success, org.apache.commons.lang3.mutable.MutableObject.<init>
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

    private void lambda$null$2(com.mojang.serialization.DynamicOps arg0, java.util.stream.Stream$Builder arg1, org.apache.commons.lang3.mutable.MutableObject arg2, com.google.common.collect.ImmutableList$Builder arg3, java.lang.Object arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: com.mojang.serialization.Codec.decode, com.mojang.serialization.DataResult.error, java.util.Optional.ifPresent, org.apache.commons.lang3.mutable.MutableObject.getValue, com.mojang.serialization.DataResult.apply2stable
        // Доступ к полям: com.mojang.serialization.codecs.ListCodec.elementCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.mojang.datafixers.util.Unit lambda$null$1(com.google.common.collect.ImmutableList$Builder arg0, com.mojang.datafixers.util.Unit arg1, com.mojang.datafixers.util.Pair arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.google.common.collect.ImmutableList$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$null$0(java.util.stream.Stream$Builder arg0, java.lang.Object arg1, com.mojang.serialization.DataResult$PartialResult arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
