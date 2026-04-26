package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/MapCodec$Dependent.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MapCodec$Dependent extends com.mojang.serialization.MapCodec {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.MapCodec initialInstance;
    private final java.util.function.Function splitter;
    private final com.mojang.serialization.MapCodec codec;
    private final java.util.function.BiFunction combiner;

    // ========== МЕТОДЫ ==========

    public MapCodec$Dependent(com.mojang.serialization.MapCodec arg0, com.mojang.serialization.MapCodec arg1, java.util.function.Function arg2, java.util.function.BiFunction arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.serialization.MapCodec.<init>
        // Доступ к полям: com.mojang.serialization.MapCodec$Dependent.initialInstance, com.mojang.serialization.MapCodec$Dependent.splitter, com.mojang.serialization.MapCodec$Dependent.codec, com.mojang.serialization.MapCodec$Dependent.combiner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream keys(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.MapCodec.keys, java.util.stream.Stream.concat
        // Доступ к полям: com.mojang.serialization.MapCodec$Dependent.codec, com.mojang.serialization.MapCodec$Dependent.initialInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.MapCodec.decode, com.mojang.serialization.DataResult.flatMap
        // Доступ к полям: com.mojang.serialization.MapCodec$Dependent.codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.mojang.serialization.MapCodec.encode, java.util.function.Function.apply, com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.Lifecycle.experimental
        // Доступ к полям: com.mojang.serialization.MapCodec$Dependent.codec, com.mojang.serialization.MapCodec$Dependent.splitter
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

    private com.mojang.serialization.DataResult lambda$decode$1(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1, java.lang.Object arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.function.Function.apply, com.mojang.datafixers.util.Pair.getSecond, com.mojang.serialization.MapCodec.decode, com.mojang.serialization.DataResult.map, com.mojang.serialization.Lifecycle.experimental
        // Доступ к полям: com.mojang.serialization.MapCodec$Dependent.splitter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$null$0(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.BiFunction.apply
        // Доступ к полям: com.mojang.serialization.MapCodec$Dependent.combiner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
