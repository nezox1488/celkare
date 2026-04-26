package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/PairCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class PairCodec implements com.mojang.serialization.Codec {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.Codec first;
    private final com.mojang.serialization.Codec second;

    // ========== МЕТОДЫ ==========

    public PairCodec(com.mojang.serialization.Codec arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.codecs.PairCodec.first, com.mojang.serialization.codecs.PairCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.Codec.decode, com.mojang.serialization.DataResult.flatMap
        // Доступ к полям: com.mojang.serialization.codecs.PairCodec.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(com.mojang.datafixers.util.Pair arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.util.Pair.getSecond, com.mojang.serialization.Codec.encode, com.mojang.serialization.DataResult.flatMap
        // Доступ к полям: com.mojang.serialization.codecs.PairCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.codecs.PairCodec.first, com.mojang.serialization.codecs.PairCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.codecs.PairCodec.first, com.mojang.serialization.codecs.PairCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "PairCodec[", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.codecs.PairCodec.first, com.mojang.serialization.codecs.PairCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.PairCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$encode$2(com.mojang.datafixers.util.Pair arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.Codec.encode
        // Доступ к полям: com.mojang.serialization.codecs.PairCodec.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$decode$1(com.mojang.serialization.DynamicOps arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.util.Pair.getSecond, com.mojang.serialization.Codec.decode, com.mojang.serialization.DataResult.map
        // Доступ к полям: com.mojang.serialization.codecs.PairCodec.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$null$0(com.mojang.datafixers.util.Pair arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.util.Pair.of, com.mojang.datafixers.util.Pair.getSecond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
